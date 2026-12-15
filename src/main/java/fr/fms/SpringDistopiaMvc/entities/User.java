package fr.fms.SpringDistopiaMvc.entities;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

import org.hibernate.validator.constraints.UniqueElements;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * User
 */

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size (min = 3, max = 30, message = "Le nom d'utilisateur doit contenir entre 3 et 30 caractères") @Column(unique = true)
    private String username;
    @NotBlank @Size (min = 6, max = 50, message = "Le mot de passe doit contenir entre 6 et 50 caractères")  
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
}
