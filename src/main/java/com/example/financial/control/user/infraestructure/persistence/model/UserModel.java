package com.example.financial.control.user.infraestructure.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="usuario")
@Getter
@Setter
@ToString
public class UserModel {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID, generator="UUID_USER")
    @EqualsAndHashCode.Include
    private UUID id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    @JsonIgnore
    private String password;
}
