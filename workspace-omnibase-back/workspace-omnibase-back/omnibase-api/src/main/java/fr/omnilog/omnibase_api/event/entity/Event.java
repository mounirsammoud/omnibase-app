package fr.omnilog.omnibase_api.event.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
public class Event {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="id", nullable=false)
    private Long id;

    private String name;

    private String origin;

    private String address;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateEvent;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate updatedAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt;

    private Integer createdBy;

    private Integer updatedBy;

    private Integer numberOfParticipant;

    private Boolean isDeleted;

    @ManyToOne
    @JoinColumn(name = "event_type_id", referencedColumnName = "id")
    private EventType eventType;

}
