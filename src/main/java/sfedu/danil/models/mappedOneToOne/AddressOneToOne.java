package sfedu.danil.models.mappedOneToOne;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "addresses_one_to_one")
public class AddressOneToOne {

    @Id
    @GeneratedValue
    private UUID id;


    private String street;
    private String postalCode;
    private String city;

    @OneToOne(mappedBy = "address")
    private UserOneToOne user;

    public AddressOneToOne(String street, String postalCode, String city) {
        this.street = street;
        this.postalCode = postalCode;
        this.city = city;
    }

    public AddressOneToOne() {

    }

    @Override
    public String toString() {
        return "Address{id='" + id + "', street='" + street + "', postalCode='" + postalCode + "', city='" + city + "'}";
    }
}
