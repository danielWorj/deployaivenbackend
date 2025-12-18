package com.example.aivenbackend.Repository;

import com.example.aivenbackend.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client,Integer> {
}
