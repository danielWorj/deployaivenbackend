package com.example.aivenbackend.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    private String intitule ;
    @Lob
    private String description ;
    private Integer prix ;


    public Product(String intitule, String description, Integer prix) {
        this.intitule = intitule;
        this.description = description;
        this.prix = prix;
    }

    public Product() {
    }
}
