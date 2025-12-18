package com.example.aivenbackend.Repository;

import com.example.aivenbackend.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.parser.Entity;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
