package fr.fms.SpringDistopiaMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import fr.fms.SpringDistopiaMvc.entities.User;
import fr.fms.SpringDistopiaMvc.entities.Screening;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private User user;

    @NotNull
    private Screening screening;

    @NotNull
    private int number_of_seats;




}
