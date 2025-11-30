package org.codecraft.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario_cuenta", indexes = {
        @Index(columnList = "auth_id")
})
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cuenta_id")
    public Long id;

    @Column(name = "auth_id")
    public String authId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "estado_valor")
    public AccountStatus status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rol_id")
    public Role role;

    @Column(name = "primer_nombre", length = 50)
    public String firstName;

    @Column(name = "segundo_nombre", length = 50)
    public String middleName;

    @Column(name = "apellido_paterno", length = 50)
    public String paternalLastName;

    @Column(name = "apellido_materno", length = 50)
    public String maternalLastName;

    @Column(name = "fecha_nacimiento")
    public LocalDate dateOfBirth;

    @Column(name = "telefono_celular")
    public String phoneNumber;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    public LocalDateTime dateCreated;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion", nullable = false)
    public LocalDateTime dateUpdated;
}
