package org.codecraft.repository;

import io.quarkus.arc.profile.IfBuildProfile;
import io.quarkus.logging.Log;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import org.codecraft.entity.Permission;
import org.codecraft.entity.Role;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@IfBuildProfile("dev")
@Singleton
public class DatabaseSeeder {

    static String CREATE = "create";
    static String LIST = "list";
    static String UPDATE = "update";
    static String VIEW = "view";
    static String DELETE = "delete";

    static Map<String, List<String>> permissions = new HashMap<>();
    static Map<String, Map<String, List<String>>> roles = new HashMap<>();

    static {
        permissions.put("user-address", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        permissions.put("type-address", List.of(LIST));
        permissions.put("type-vehicle", List.of(LIST));
        permissions.put("type-file", List.of(LIST));
        permissions.put("user-vehicle", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        permissions.put("user-file", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        permissions.put("store", List.of(CREATE, UPDATE, LIST));
        permissions.put("store-schedule", List.of(CREATE, LIST, UPDATE, VIEW));
        permissions.put("menu", List.of(CREATE, LIST, UPDATE));
        permissions.put("item", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        permissions.put("option-group", List.of(CREATE, LIST, UPDATE));
        permissions.put("option-value", List.of(CREATE, LIST, UPDATE, DELETE));
        permissions.put("item-option-group", List.of(CREATE, UPDATE, VIEW, DELETE));
        permissions.put("type-delivery", List.of(LIST));
        permissions.put("payment-method", List.of(LIST));
        permissions.put("order", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        permissions.put("assigned-order", List.of(CREATE, UPDATE, VIEW, DELETE));
    }

    static {
        Map<String, List<String>> customerPermissions = new HashMap<>();
        customerPermissions.put("user-address", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        customerPermissions.put("type-address", List.of(LIST));
        customerPermissions.put("store", List.of(LIST));
        customerPermissions.put("store-schedule", List.of(CREATE, LIST, UPDATE, VIEW));
        customerPermissions.put("menu", List.of(LIST));
        customerPermissions.put("item", List.of(LIST, VIEW));
        customerPermissions.put("option-group", List.of(LIST));
        customerPermissions.put("option-value", List.of(LIST));
        customerPermissions.put("item-option-group", List.of(VIEW));
        customerPermissions.put("type-delivery", List.of(LIST));
        customerPermissions.put("payment-method", List.of(LIST));
        customerPermissions.put("order", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        roles.put("customer", customerPermissions);

        Map<String, List<String>> driverPermissions = new HashMap<>();
        driverPermissions.put("user-address", List.of(VIEW));
        driverPermissions.put("type-address", List.of(LIST));
        driverPermissions.put("type-vehicle", List.of(LIST));
        driverPermissions.put("type-file", List.of(LIST));
        driverPermissions.put("user-vehicle", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        driverPermissions.put("user-file", List.of(CREATE, LIST, UPDATE, VIEW, DELETE));
        driverPermissions.put("store", List.of(LIST));
        driverPermissions.put("store-schedule", List.of(LIST, VIEW));
        driverPermissions.put("type-delivery", List.of(LIST));
        driverPermissions.put("payment-method", List.of(LIST));
        driverPermissions.put("order", List.of(VIEW));
        driverPermissions.put("assigned-order", List.of(CREATE, UPDATE, VIEW, DELETE));
        roles.put("driver", driverPermissions);
    }

    @Inject
    PermissionRepository permissionRepository;

    @Inject
    RoleRepository roleRepository;

    @Transactional
    public void onStartup(@Observes StartupEvent ev) {

        // agregar los permisos si no existen
        permissions.forEach((resourceType, names) -> names
                .forEach(name -> permissionRepository
                        .findByResourceTypeAndName(resourceType, name)
                        .ifPresentOrElse(p -> {
                            Log.infof("%s %s already exists", p.resourceType, p.name);
                        }, () -> {
                            var p = new Permission();
                            p.resourceType = resourceType;
                            p.name = name;
                            permissionRepository.persist(p);
                            Log.infof("%s %s created", resourceType, name);
                        })));

        // agregar roles si no existen
        // y actualizar los permisos
        roles.forEach((roleValue, permissionMap) -> {
            var role = roleRepository.findByValue(roleValue).orElseGet(() -> {
                var r = new Role();
                r.value = roleValue;
                return r;
            });

            role.permissions = permissionMap.entrySet()
                    .stream()
                    .flatMap((entry) -> entry
                            .getValue()
                            .stream()
                            .map(name -> permissionRepository.findByResourceTypeAndName(entry.getKey(), name))
                            .filter(Optional::isPresent))
                    .map(Optional::get).toList();

            roleRepository.persist(role);
            Log.infof("Updated role %s", roleValue);
        });
    }
}
