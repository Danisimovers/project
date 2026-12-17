package sfedu.danil.models.mappedOneToOne;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sfedu.danil.models.Role;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users_one_to_one")
public class UserOneToOne {

    @Id
    @GeneratedValue
    private UUID id;


    private String name;
    private String email;
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String rating;
    private String competitionId;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "address_id")
    private AddressOneToOne address;

    public UserOneToOne(String name, String email, String phoneNumber, Role role, String rating, String competitionId, AddressOneToOne address) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.rating = rating;
        this.competitionId = competitionId;
        this.address = address;
    }

    public UserOneToOne() {
    }

}
