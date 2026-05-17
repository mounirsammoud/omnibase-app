package fr.omnilog.omnibase_api.adresse.entity;

import fr.omnilog.omnibase_api.client.entity.Client;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String street;
    private String city;
    private String zipCode;
    @ManyToOne
    private Client client;

}
