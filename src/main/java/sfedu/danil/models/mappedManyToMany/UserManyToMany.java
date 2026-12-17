package sfedu.danil.models.mappedManyToMany;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sfedu.danil.models.Role;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users_many_to_many")
public class UserManyToMany {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String email;
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String rating;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "user_competition",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "competition_id")
    )
    private Set<CompetitionManyToMany> competitions = new HashSet<>();

    public UserManyToMany() {}

    public UserManyToMany(String name, String email, String phoneNumber, Role role, String rating) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.rating = rating;
    }
}
