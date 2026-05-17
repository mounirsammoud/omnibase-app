package fr.omnilog.omnibase_api.client.repository;

import fr.omnilog.omnibase_api.client.entity.ClientContact;
import fr.omnilog.omnibase_api.client.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ClientContactRepository extends JpaRepository<ClientContact, String> {

    @Query("""
            select e.contact from ClientContact e where e.client.id = :clientId
            """)
    public List<Contact> findContactByClientId(@Param("clientId") Long clientId);

    @Modifying(flushAutomatically = true)
    @Transactional
    @Query(" DELETE ClientContact e where e.client.id = :clientId and e.contact in :listContact ")
    void deleteContactsByClient(@Param("clientId") Long clientId, @Param("listContact") List<Contact> listContact);

    public List<ClientContact> findAllByClientId(@Param("clientId") Long clientId);
}
