package net.ilyasse.clientservice;

import net.ilyasse.clientservice.Reposiory.ClientRepository;
import net.ilyasse.clientservice.entites.Client;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ClientRepository clientRepository){
        return args -> {
            clientRepository.save(new Client(null,"ilyasse","ilyasse@gmail.com"));
            clientRepository.save(new Client(null,"ilyasse2","ilyasse@gmail.com"));
            clientRepository.save(Client.builder().name("mohammed").email("moi@gmail.com").build());
        };
    }

}
