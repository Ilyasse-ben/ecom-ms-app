package net.ilyasse.clientservice.Reposiory;

import net.ilyasse.clientservice.entites.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
// cette annotation peux démare une rest full ou api sont le créer
@RepositoryRestResource
public interface ClientRepository extends JpaRepository<Client,Long> {
}
