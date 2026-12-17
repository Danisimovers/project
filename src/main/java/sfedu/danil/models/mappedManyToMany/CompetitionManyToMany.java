package sfedu.danil.models.mappedManyToMany;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "competitions_many_to_many")
public class CompetitionManyToMany {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;

    private LocalDateTime date;

    @ManyToMany(mappedBy = "competitions")
    private Set<UserManyToMany> users = new HashSet<>();

    public CompetitionManyToMany() {}

    public CompetitionManyToMany(String name, LocalDateTime date) {
        this.name = name;
        this.date = date;
    }

    @Override
    public String toString() {
        return "CompetitionManyToMany{id=" + id +
                ", name='" + name + '\'' +
                ", date=" + date + '}';
    }
}
