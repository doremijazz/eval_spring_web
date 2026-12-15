package fr.fms.SpringDistopiaMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class City {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min=5, max=50, message = "Le nom de la ville doit contenir entre 5 et 50 caractéres")
    private String name;

    @NotBlank @Size(min = 5, max = 5, message = "Saisir une code postal a 5 chiffres")
    private String postal_code;
}
