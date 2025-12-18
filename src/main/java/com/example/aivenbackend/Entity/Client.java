package com.example.aivenbackend.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom ;

    public Client(Integer id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public Client(String nom) {
        this.nom = nom;
    }

    public Client() {
    }
}
