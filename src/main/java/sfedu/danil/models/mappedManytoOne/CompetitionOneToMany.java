package sfedu.danil.models.mappedManytoOne;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "competition_one_to_many")
public class CompetitionOneToMany {

    @Id
    @GeneratedValue
    private UUID id;


    private String title;

    @OneToMany(mappedBy = "competition", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<CatchManyToOne> catches = new ArrayList<>();

    public CompetitionOneToMany(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "CompetitionManyToOne{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
