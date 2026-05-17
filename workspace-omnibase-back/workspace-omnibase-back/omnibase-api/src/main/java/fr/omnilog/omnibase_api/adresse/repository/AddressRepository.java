package fr.omnilog.omnibase_api.adresse.repository;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {
    Optional<Address> findById(Long id);

    List<Address> findAllByClientId(Long id);
}
