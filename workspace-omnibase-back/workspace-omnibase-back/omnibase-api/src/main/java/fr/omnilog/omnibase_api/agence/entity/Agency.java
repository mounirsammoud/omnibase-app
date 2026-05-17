package fr.omnilog.omnibase_api.agence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String portable;
    private String address;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private Integer createdBy;
    private Integer updatedBy;
}
