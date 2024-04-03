package app.models;

import app.repositories.Identifiable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class Statistic implements Identifiable {

    @Id
    private long id; // Changed from Long to long
    @Lob
    private byte[] profilePicture;
    private String name;
    private int wins;
    private int totalCredits;
    @Lob
    private byte[] image;

    public Statistic() {

    }

    public Statistic(long id, byte[] profilePicture, String name, int wins, int totalCredits, byte[] image) {
        this.id = id;
        this.profilePicture = profilePicture;
        this.name = name;
        this.wins = wins;
        this.totalCredits = totalCredits;
        this.image = image;
    }

    public long getId() { // Changed return type from Long to long
        return id;
    }

    public long setId(long id) { // Changed parameter type from Long to long
        this.id = id;
        return id;
    }

    public byte[] getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(byte[] profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getTotalCredits() {
        return totalCredits;
    }

    public void setTotalCredits(int totalCredits) {
        this.totalCredits = totalCredits;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
