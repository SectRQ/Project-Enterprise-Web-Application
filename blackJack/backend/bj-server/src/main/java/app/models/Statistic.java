package app.models;

import jakarta.persistence.Entity;
import org.springframework.data.annotation.Id;

@Entity
public class Statistic {

    private int id;
    private String name;
    private int wins;
    private int gamesPlayed;

}
