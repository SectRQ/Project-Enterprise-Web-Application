package app.models;

import app.repositories.Identifiable;
import jakarta.persistence.*;

@Entity
public class Statistic implements Identifiable {
    private String profilePicturePath;

    @Id
    private long id;

    @OneToOne
    @JoinColumn(name = "account_id")
    private Account account;

    private String name;
    private int wins;
    private int totalCredits;

    private String flagImagePath;

    public Statistic() {

    }

    public Statistic(long id, String name, int wins, int totalCredits, String profilePicturePath, String flagImagePath) {
        this.id = id;
        this.name = name;
        this.wins = wins;
        this.totalCredits = totalCredits;
        this.profilePicturePath = profilePicturePath;
        this.flagImagePath = flagImagePath;
    }


    public long getId() {
        return id;
    }

    public long setId(long id) {
        this.id = id;
        return id;
    }


    public String getName() {
        return name;
    }
}
