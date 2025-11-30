package org.codecraft.api;

import io.quarkus.security.Authenticated;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.codecraft.model.*;
import org.codecraft.service.AccountService;
import org.jboss.resteasy.reactive.RestResponse;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {

    @Inject
    AccountService accountService;

//    @Inject
//    JsonWebToken accessToken;

    @POST
    @PermitAll
    @Path("/user-account")
    public RestResponse<ApiResponse<CreateAccountResponse>> createNewUser(
            @Valid CreateAccountRequest createAccountRequest) {
        return accountService.createAccount(createAccountRequest).restResponse();
    }

    @POST
    @Authenticated
    @Path("/user-account/me/register")
    public RestResponse<ApiResponse<Void>> registerUserAccount(@Valid RegisterUserAccountRequest registerUserAccountRequest) {
        return accountService.registerAccount(registerUserAccountRequest).restResponse();
    }

    @GET
    @PermitAll
    @Path("/account-status")
    public RestResponse<ApiResponse<AccountStatusModel>> getAccountStatus(@Valid GetAccountStatusRequest getAccountStatusRequest) {
        return accountService.getAccountStatus(getAccountStatusRequest).restResponse();
    }
}
