package app.models;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Account {
    @JsonView({ViewClasses.Summary.class})
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String displayName;
    private String email;
    private String hashedPassword;
    private String role;

    @ManyToOne
    private Lobby lobby;
    @ManyToMany
    @JoinTable(
            name = "account_friends",
            joinColumns = @JoinColumn(name = "account_id"),
            inverseJoinColumns = @JoinColumn(name = "friend_id")
    )
    @JsonView({ViewClasses.Summary.class})
    private Set<Account> friends;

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

    public Set<Account> getFriends() {
        return friends;
    }

    public void setFriends(Set<Account> friends) {
        this.friends = friends;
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
