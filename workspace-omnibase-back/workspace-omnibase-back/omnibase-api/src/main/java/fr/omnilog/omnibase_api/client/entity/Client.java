package fr.omnilog.omnibase_api.client.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String phone;
    private String logo;
    private Long nombreConsultants;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate updatedAt;
    @Column(columnDefinition = "boolean default false")
    private boolean deleted;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt;
}
