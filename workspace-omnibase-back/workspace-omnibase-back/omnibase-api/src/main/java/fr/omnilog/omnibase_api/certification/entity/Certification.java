package fr.omnilog.omnibase_api.certification.entity;

import fr.omnilog.omnibase_api.formation.entity.Formation;
import fr.omnilog.omnibase_api.user.entity.User;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "certification")
public class Certification {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String organisme;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateObtention;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateExpiration;

    @Enumerated(EnumType.STRING)
    private StatutCertification statut;

    @ManyToOne
    @JoinColumn(name = "consultant_id")
    private User consultant;

    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;

    private String fichier;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate updatedAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt;

    @Column(columnDefinition = "boolean default false")
    private Boolean isDeleted = false;
}
