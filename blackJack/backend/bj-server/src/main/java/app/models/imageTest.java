package app.models;

import app.repositories.Identifiable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class imageTest implements Identifiable {
    private String profilePicturePath;

    @Id
    private long id;

    public imageTest() {

    }
    public imageTest(long id, String profilePicturePath) {
        this.id = id;
        this.profilePicturePath = profilePicturePath;
    }

    public long getId() {
        return id;
    }

    public long setId(long id) {
        this.id = id;
        return id;
    }

    public String getProfilePicturePath() {
        return profilePicturePath;
    }

    public void setProfilePicturePath(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
    }
}