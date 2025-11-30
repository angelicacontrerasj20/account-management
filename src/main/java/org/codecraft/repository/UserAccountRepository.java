package org.codecraft.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.codecraft.entity.UserAccount;

import java.util.Optional;

@ApplicationScoped
public class UserAccountRepository implements PanacheRepository<UserAccount> {

    public Optional<UserAccount> findByAuthId(String authId) {
        return find("authId", authId).firstResultOptional();
    }
}
