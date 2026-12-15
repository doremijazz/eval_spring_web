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

/**
 * Address
 */
@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 20, max = 200, message ="Saisie le numéro de la rue et le nom de la rue vous avez entre 20 et 200 caractéres")
    private String street;

    @ManyToOne @JoinColumn(name = "city_id")
    private City city;
}
