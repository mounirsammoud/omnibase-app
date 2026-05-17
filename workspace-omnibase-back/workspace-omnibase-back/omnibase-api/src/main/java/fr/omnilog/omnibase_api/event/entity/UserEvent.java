package fr.omnilog.omnibase_api.event.entity;

import fr.omnilog.omnibase_api.user.entity.User;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Data
@Entity
public class UserEvent {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="id", nullable=false)
    private Long id;

    private String description;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt    ;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate       updatedAt    ;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt    ;

    private Integer    createdBy    ;

    private Integer    updatedBy    ;

    private Boolean    isDeleted    ;

    //----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    //----------------------------------------------------------------------

    @ManyToOne
    @JoinColumn(name="_user_id", referencedColumnName="id")
    private User user;

    @ManyToOne
    @JoinColumn(name="event_id", referencedColumnName="id")
    private Event event;
}
