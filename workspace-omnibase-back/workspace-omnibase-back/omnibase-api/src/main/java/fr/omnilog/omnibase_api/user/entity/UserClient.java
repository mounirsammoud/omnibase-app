package fr.omnilog.omnibase_api.user.entity;

import fr.omnilog.omnibase_api.client.entity.Client;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
public class UserClient {
    @Id
    private String id;
    @ManyToOne
    private Client client;
    @ManyToOne
    private User user;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
}
