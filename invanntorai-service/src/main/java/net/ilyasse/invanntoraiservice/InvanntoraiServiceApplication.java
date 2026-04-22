package net.ilyasse.invanntoraiservice;

import net.ilyasse.invanntoraiservice.entites.Produit;
import net.ilyasse.invanntoraiservice.repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InvanntoraiServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InvanntoraiServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProduitRepository produitRepository){
        return args ->{
            produitRepository.save(new Produit(null,"computer",6000,5));
            produitRepository.save(new Produit(null,"serveur",26000,5));
            produitRepository.save(Produit.builder().name("phone").qantity(4).price(2500).build());

        };
    }

}
