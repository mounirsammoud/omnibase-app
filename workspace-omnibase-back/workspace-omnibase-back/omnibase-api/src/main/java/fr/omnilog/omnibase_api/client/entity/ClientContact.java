package fr.omnilog.omnibase_api.client.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class ClientContact {
    @Id
    private String id;
    @ManyToOne
    private Client client;
    @ManyToOne
    private Contact contact;
}
