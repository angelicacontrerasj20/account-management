package org.codecraft.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "estado")
public class AccountStatus {

    @Column(name = "descripcion", length = 50)
    public String description;

    @Id
    @Column(name = "valor", length = 1)
    public String value;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    public LocalDateTime dateCreated;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion", nullable = false)
    public LocalDateTime dateUpdated;
}
