package org.codecraft.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "rol", uniqueConstraints = {
        @UniqueConstraint(name = "uk_rol_valor", columnNames = {"valor"})
})
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rol_id")
    public Long id;

    @Column(name = "valor", length = 50)
    public String value;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    public LocalDateTime dateCreated;

    @ManyToMany
    @JoinTable(name = "permiso_rol", joinColumns = @JoinColumn(name = "rol_id"), inverseJoinColumns = @JoinColumn(name = "permiso_id"))
    public List<Permission> permissions;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion", nullable = false)
    public LocalDateTime dateUpdated;
}
