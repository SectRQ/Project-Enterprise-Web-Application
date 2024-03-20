package app.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Statistic {

    @Id
    private Long id;
    private String name;
    private int wins;
    private int gamesPlayed;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
