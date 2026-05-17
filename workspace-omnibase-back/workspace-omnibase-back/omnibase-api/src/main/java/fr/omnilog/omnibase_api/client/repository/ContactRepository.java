package fr.omnilog.omnibase_api.client.repository;

import fr.omnilog.omnibase_api.client.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
