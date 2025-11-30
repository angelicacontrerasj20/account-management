package org.codecraft.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "permiso", uniqueConstraints = {
        @UniqueConstraint(name = "uk_tipo_de_recurso_nombre", columnNames = {"tipo_de_recurso", "nombre"})
})
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "permiso_id", nullable = false, updatable = false)
    public Long id;

    @Column(name = "tipo_de_recurso", length = 50)
    public String resourceType;

    @Column(name = "nombre", length = 50)
    public String name;

    @Column(name = "activo")
    public boolean active;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    public LocalDateTime dateCreated;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion", nullable = false)
    public LocalDateTime dateUpdated;
}
