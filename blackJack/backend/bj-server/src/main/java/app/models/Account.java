package app.models;

import jakarta.persistence.*;

@Entity
public class Account {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String displayName;
    private String email;
    private String hashedPassword;
    private String role;

    @ManyToOne
    private Lobby lobby;

    public Account() {

    }

    public Account(Long id, String email, String hashedPassword, String role){
        this.id = id;
        this.email = email;
        String[] parts = email.split("@");
        this.displayName = parts[0];
        this.hashedPassword = hashedPassword;
        this.role = role;
    }


    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobby) {
        this.lobby = lobby;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
