package fr.omnilog.omnibase_api.client.repository;

import fr.omnilog.omnibase_api.client.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    public List<Client> findAllByDeletedFalseOrderByIdDesc();

}
