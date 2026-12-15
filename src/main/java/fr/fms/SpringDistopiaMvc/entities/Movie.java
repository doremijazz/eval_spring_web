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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Movie
 */

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class Movie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 5, max = 200, message = "Le titre dois contenir entre 5 et 200 caractéres")
    private String title;

    @NotBlank @Size(min = 20, max = 500, message = "La description doit contenir entre 20 et 500 caractéres")
    private String description;

    @NotNull 
    private int duration;
}
