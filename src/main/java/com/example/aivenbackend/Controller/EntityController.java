package com.example.aivenbackend.Controller;

import com.example.aivenbackend.Entity.Client;
import com.example.aivenbackend.Entity.Product;
import com.example.aivenbackend.Entity.Vente;
import com.example.aivenbackend.Repository.ClientRepository;
import com.example.aivenbackend.Repository.ProductRepository;
import com.example.aivenbackend.Repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/product")
@CrossOrigin("*")
@Controller
public class EntityController {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private VenteRepository venteRepository;
    @GetMapping("/save/product-client")
    ResponseEntity<String> saveData(){

        Product product1 = new Product("Ordi 1 ", "Ordi HP",120000);
        this.productRepository.save(product1);
        Product product2 = new Product("Ordi 2", "Ordi DELL", 150000);
        this.productRepository.save(product2);
        Product product3 = new Product("Ordi 3", "Ordi AZUS", 180000);
        this.productRepository.save(product3);
        Product product4 = new Product("Ordi 4", "Ordi LENOVO", 200000);
        this.productRepository.save(product4);

        Client client1 = new Client("Dan");
        this.clientRepository.save(client1);
        Client client2 = new Client("Libert");
        this.clientRepository.save(client2);
        Client client3 = new Client("Land");
        this.clientRepository.save(client3);
        Client client4 = new Client("Orel");
        this.clientRepository.save(client4);

        Vente vente1 = new Vente(this.clientRepository.findById(1).orElse(null),this.productRepository.findById(3).orElse(null),30);
        this.venteRepository.save(vente1);
        Vente vente2 = new Vente(this.clientRepository.findById(1).orElse(null),this.productRepository.findById(4).orElse(null), 10);
        this.venteRepository.save(vente2);
        Vente vente3 = new Vente(this.clientRepository.findById(3).orElse(null),this.productRepository.findById(2).orElse(null), 5);
        this.venteRepository.save(vente3);
        Vente vente4 = new Vente(this.clientRepository.findById(2).orElse(null),this.productRepository.findById(1).orElse(null),10);
        this.venteRepository.save(vente4);
        Vente vente5 = new Vente(this.clientRepository.findById(4).orElse(null),this.productRepository.findById(4).orElse(null),12);
        this.venteRepository.save(vente5);

        return  ResponseEntity.ok("Good save All Data ");
    }

    @GetMapping("/save/vente")
    ResponseEntity<String> saveDataVente(){

        Vente vente1 = new Vente(this.clientRepository.findById(1).orElse(null),this.productRepository.findById(6).orElse(null),30);
        this.venteRepository.save(vente1);
        Vente vente2 = new Vente(this.clientRepository.findById(1).orElse(null),this.productRepository.findById(8).orElse(null), 10);
        this.venteRepository.save(vente2);
        Vente vente3 = new Vente(this.clientRepository.findById(3).orElse(null),this.productRepository.findById(10).orElse(null), 5);
        this.venteRepository.save(vente3);
        Vente vente4 = new Vente(this.clientRepository.findById(2).orElse(null),this.productRepository.findById(6).orElse(null),10);
        this.venteRepository.save(vente4);
        Vente vente5 = new Vente(this.clientRepository.findById(4).orElse(null),this.productRepository.findById(8).orElse(null),12);
        this.venteRepository.save(vente5);


        return  ResponseEntity.ok("Good vente save ");
    }

    @GetMapping("/data-product")
    ResponseEntity<List<Product>> findAllData(){
        return  ResponseEntity.ok(this.productRepository.findAll());
    }
    @GetMapping("/data-client")
    ResponseEntity<List<Client>> findAllDataClient(){
        return  ResponseEntity.ok(this.clientRepository.findAll());
    }
    @GetMapping("/data-vente")
    ResponseEntity<List<Vente>> findAllDataVente(){
        return  ResponseEntity.ok(this.venteRepository.findAll());
    }
    @GetMapping("/data-vente/byclient/{id}")
    ResponseEntity<List<Vente>> findAllDataVente(@PathVariable Integer id){
        return  ResponseEntity.ok(this.venteRepository.findByClient(
                this.clientRepository.findById(id).orElse(null)
        ));
    }

    @GetMapping("/data-vente/montant-total/byclient/{id}")
    ResponseEntity<String> findMontantTotal(@PathVariable Integer id){

        List<Vente> ventes = this.venteRepository.findByClient(
                this.clientRepository.findById(id).orElse(null)
        );

        Integer montant = 0;
        for (Vente vente : ventes){
            System.out.println(vente);
            if (vente.getProduct().getPrix()!=null){
                montant = vente.getQuantite() * vente.getProduct().getPrix();
            }
        }

        String montantTotalString = "Le montant total est :" + montant + "XAF";

        return  ResponseEntity.ok(montantTotalString);


    }
}
