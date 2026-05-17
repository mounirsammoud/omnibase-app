package fr.omnilog.omnibase_api.formation.entity;

import fr.omnilog.omnibase_api.user.entity.User;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "formation")
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String organisme;

    private String lieu;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateDebut;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private TypeFormation typeFormation;

    @Enumerated(EnumType.STRING)
    private StatutFormation statut;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate updatedAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt;

    @Column(columnDefinition = "boolean default false")
    private Boolean isDeleted = false;

    @ManyToMany
    @JoinTable(
        name = "formation_participant",
        joinColumns = @JoinColumn(name = "formation_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> participants = new ArrayList<>();
}
