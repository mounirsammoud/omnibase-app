package fr.omnilog.omnibase_api.user.entity;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.utils.EGender;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Entity
@Data
@Table(name = "_user")
public class User {
    //    implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String firstName;
    private String lastName;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate birthday;
    private EGender gender;
    private String email;
    private String phone;
    private String portable;
    @OneToOne
    private Address address;
    @ManyToOne
    @JoinColumn(name = "function")
    private Function function;
    @ManyToOne
    private Role role;
    private String avatar;
    private String cv;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate updatedAt;
    @Column(columnDefinition = "boolean default false")
    private boolean deleted;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate deletedAt;
    private String password;
    @ManyToOne
    private Agency agency;
    @ManyToOne
    private User manager;
  //  @ManyToOne
  //  private Client client;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate endDate;
}
