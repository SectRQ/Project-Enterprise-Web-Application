package app.models;

import app.repositories.Identifiable;
import jakarta.persistence.*;

@Entity
public class Statistic {

    @Id
    private long id;


    public Statistic() {
    }

    public long getId() {
        return id;
    }

    public long setId(long id) {
        this.id = id;
        return id;
    }


}
