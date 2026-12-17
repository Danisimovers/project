package sfedu.danil.models.mappedManytoOne;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "catch_many_to_one")
public class CatchManyToOne {

    @Id
    @GeneratedValue
    private UUID id;


    private String fishType;
    private double weight;
    private double points;
    private String userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "competition_id", nullable = false)
    private CompetitionOneToMany competition;

    public CatchManyToOne(String fishType, double weight, double points, String userId, CompetitionOneToMany competition) {
        this.fishType = fishType;
        this.weight = weight;
        this.points = points;
        this.userId = userId;
        this.competition = competition;
    }

    @Override
    public String toString() {
        return "CatchManyToOne{" +
                "id='" + id + '\'' +
                ", fishType='" + fishType + '\'' +
                ", weight=" + weight +
                ", points=" + points +
                ", userId='" + userId + '\'' +
                '}';
    }
}
