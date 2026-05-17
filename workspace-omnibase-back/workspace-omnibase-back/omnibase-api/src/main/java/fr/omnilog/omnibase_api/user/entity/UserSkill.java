package fr.omnilog.omnibase_api.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
@Entity
@Data
public class UserSkill {
    @Id
    private String id;
    private int rating;
    @ManyToOne
    User user;
    @ManyToOne
    Skill skill;
    @DateTimeFormat(pattern="dd/MM/yyyy")
    private Date createdAt;
    @DateTimeFormat(pattern="dd/MM/yyyy")
    private Date updatedAt;
}
