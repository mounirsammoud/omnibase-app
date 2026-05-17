package fr.omnilog.omnibase_api.client.entity;

import fr.omnilog.omnibase_api.user.entity.Function;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    @OneToOne
    Function function;
    @ManyToOne
    @JoinColumn(name = "team")
    Team team;
}
