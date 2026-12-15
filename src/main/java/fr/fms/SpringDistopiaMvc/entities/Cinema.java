package fr.fms.SpringDistopiaMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Cinema
 */
@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class Cinema {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min=1, max=50, message = "Le nom doit contenir entre 1 et 50" )
    private String name;

    @OneToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
}
