package org.codecraft.service;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;
import org.codecraft.api.ApiResponse;
import org.codecraft.entity.UserAccount;
import org.codecraft.model.*;
import org.codecraft.repository.UserAccountRepository;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.HashMap;
import java.util.List;

@ApplicationScoped
public class AccountService {

    @Inject
    Keycloak keycloak;

    @Inject
    UserAccountRepository userAccountRepository;

    @Inject
    JsonWebToken accessToken;

    @ConfigProperty(name = "quarkus.keycloak.admin-client.realm")
    String realm;

    public RealmResource realmResource() {
        return keycloak.realm(realm);
    }

    public ApiResponse<CreateAccountResponse> createAccount(CreateAccountRequest createAccountRequest) {
        var user = new UserRepresentation();
        user.setFirstName(createAccountRequest.firstName);
        user.setLastName(createAccountRequest.lastName);
        user.setEnabled(true);

        if (createAccountRequest.email != null) {
            user.setEmail(createAccountRequest.email);
        }

        if (createAccountRequest.phoneNumber != null) {
            var attrs = new HashMap<String, List<String>>();
            attrs.put("phoneNumber", List.of(createAccountRequest.phoneNumber));
            user.setAttributes(attrs);
        }

        try (var resp = realmResource().users().create(user)) {
            if (resp.getStatus() == 201) {
                return ApiResponse.status(Status.CREATED, "Account created");
            }
        }

        return ApiResponse.status(Status.INTERNAL_SERVER_ERROR, "Encountered error creating account");
    }

    @Transactional
    public ApiResponse<Void> registerAccount(RegisterUserAccountRequest registerUserAccountRequest) {
        var authId = accessToken.getSubject();
        var userAccount = new UserAccount();

        userAccount.authId = authId;
        userAccount.firstName = registerUserAccountRequest.firstName;
        userAccount.middleName = registerUserAccountRequest.middleName;
        userAccount.paternalLastName = registerUserAccountRequest.paternalLastName;
        userAccount.maternalLastName = registerUserAccountRequest.maternalLastName;
        userAccount.dateOfBirth = registerUserAccountRequest.dateOfBirth;
        userAccount.phoneNumber = registerUserAccountRequest.phoneNumber;

        userAccountRepository.persist(userAccount);

        // assign default role
        var appUserRole = realmResource().roles().get("app.user").toRepresentation();
        realmResource().users().get(authId).roles().realmLevel().add(List.of(appUserRole));

        return ApiResponse.created("User account registration complete.");
    }

    public ApiResponse<AccountStatusModel> getAccountStatus(GetAccountStatusRequest getAccountStatusRequest) {
        var result = getAccountStatusRequest.email != null ?
                realmResource().users().searchByEmail(getAccountStatusRequest.email, true) :
                realmResource().users().searchByAttributes("phoneNumber:" + getAccountStatusRequest.phoneNumber);

        if (result == null || result.isEmpty()) {
            return ApiResponse.notFound("Account not found");
        }

        String authId = result.get(0).getId();

        Log.infof("find by auth_id %s", authId);

        return userAccountRepository.findByAuthId(authId)
                .map(user -> ApiResponse.ok("User Account Status", new AccountStatusModel(user.status.description, user.status.value)))
                .orElse(ApiResponse.ok("User Account Status", new AccountStatusModel("Pendiente", "P")));
    }

}
