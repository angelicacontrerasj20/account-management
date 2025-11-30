package org.codecraft.repository;


import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.codecraft.entity.Permission;

import java.util.Optional;

@ApplicationScoped
public class PermissionRepository implements PanacheRepository<Permission> {

    public Optional<Permission> findByResourceTypeAndName(String resourceType, String name) {
        return find("resourceType = ?1 AND name = ?2", resourceType, name).firstResultOptional();
    }
}
