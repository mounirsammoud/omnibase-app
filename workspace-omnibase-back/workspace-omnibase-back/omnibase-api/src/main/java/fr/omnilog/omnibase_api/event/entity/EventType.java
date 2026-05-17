package fr.omnilog.omnibase_api.event.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EventType {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="id", nullable=false)
    private Long id;
    private String name;
}
