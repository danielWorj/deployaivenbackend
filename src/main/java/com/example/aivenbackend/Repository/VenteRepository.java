package com.example.aivenbackend.Repository;


import com.example.aivenbackend.Entity.Client;
import com.example.aivenbackend.Entity.Vente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VenteRepository extends JpaRepository<Vente,Integer> {
    List<Vente> findByClient(Client client);

}
