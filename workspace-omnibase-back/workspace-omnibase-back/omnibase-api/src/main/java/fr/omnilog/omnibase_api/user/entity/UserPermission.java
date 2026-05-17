package fr.omnilog.omnibase_api.user.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
public class UserPermission {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name="id", nullable=false)
    private Long id;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt    ;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate       updatedAt    ;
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
    @JoinColumn(name="permission_id", referencedColumnName="id")
    Permission permission;
}
