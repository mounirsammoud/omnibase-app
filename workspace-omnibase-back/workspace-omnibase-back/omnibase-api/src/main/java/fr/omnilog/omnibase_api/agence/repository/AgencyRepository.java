package fr.omnilog.omnibase_api.agence.repository;

import fr.omnilog.omnibase_api.agence.entity.Agency;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgencyRepository extends JpaRepository<Agency, Long> {
    Agency findByName(String name);

    Agency findByNameAndAddress(String name, String address);
}
