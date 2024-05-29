package app.models;

import app.rest.converter.CardSetConverter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

@NamedQueries({
        @NamedQuery(name = "find_right_email", query = "SELECT a FROM Account a WHERE a.email = ?1"),
        @NamedQuery(name = "find_right_code", query = "SELECT b FROM Account b WHERE b.activationCode = ?1"),

})
@Entity
public class Account {
    @JsonView({ViewClasses.Summary.class})
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String activationCode;
    private String displayName;
    private String email;
    private String hashedPassword;
    private String role;
    private static Random randomizer = new Random();

    @Column
    private LocalDate accountCreationDate;

    @Column
    private String country;

    @Column(columnDefinition = "LONGTEXT")
    private String profilePicture;

    @Column
    private int matchesWon = 0;

    @Column
    private double credits = 100000; // Credits user starts with

    @Column
    private int totalGamesPlayed;



    @PrePersist
    protected void onCreate() {
        this.accountCreationDate = LocalDate.now();
    }


    @ManyToOne
    @JsonBackReference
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

    // constructor for the sign-up
    public Account(String email, String hashedPassword, String displayName) {
        this.id = 0L;
        this.email = email;
        this.hashedPassword = hashedPassword;
        this.displayName = displayName;
        this.activationCode = generateActivationCode();
    }

    // generate unique line of numbers and letters
    public String generateActivationCode() {
        return UUID.randomUUID().toString();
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

    public String getActivationCode() {
        return activationCode;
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

    public void setActivationCode(String activationCode) {
        this.activationCode = activationCode;
    }
    public LocalDate getAccountCreationDate() {
        return accountCreationDate;
    }

    public void setAccountCreationDate(LocalDate accountCreationDate) {
        this.accountCreationDate = accountCreationDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public int getMatchesWon() {
        return matchesWon;
    }

    public void setMatchesWon(int matchesWon) {
        this.matchesWon = matchesWon;
    }

    public double getCredits() {
        return credits;
    }

    public void setCredits(double credits) {
        this.credits = credits;
    }



    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public void setTotalGamesPlayed(int totalGamesPlayed) {
        this.totalGamesPlayed = totalGamesPlayed;
    }
    @ManyToOne
    @JsonBackReference
    private Lobby lobby;

    @ManyToMany
    @JoinTable(
            name = "account_friends",
            joinColumns = @JoinColumn(name = "account_id"),
            inverseJoinColumns = @JoinColumn(name = "friend_id")
    )
    @JsonView({ViewClasses.Summary.class})
    private Set<Account> friends;

    @Column(length = 10000) // Adjust the length as needed
    @Convert(converter = CardSetConverter.class)
    private List<Card> PlayerHand;
    public Account(){

    }

    // constructor for the sign-up
    public Account(String email, String hashedPassword, String displayName) {
        this.id = 0L;
        this.email = email;
        this.hashedPassword = hashedPassword;
        this.displayName = displayName;

        // activation code and expiration for new accounts
        this.active = false; // new accs are inactive at first
        this.activationCode = generateActivationCode();
        this.expiration = getExpiration();


    }

    // constructor for the login
    public Account(Long id, String email, String hashedPassword, String role){
        this.id = id;
        this.email = email;
        this.hashedPassword = hashedPassword;
        this.role = role;
    }




    // generate unique line of numbers and letters
    public String generateActivationCode() {
        return UUID.randomUUID().toString();
    }


    public void setExpiration() {
        this.expiration = LocalDateTime.now().plusMinutes(30);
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

    public boolean isActive() {
        return active;
    }

    public String getActivationCode() {
        return activationCode;
    }

    public LocalDateTime getExpiration() {
        return expiration;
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

    public boolean isHasWon() {
        return hasWon;
    }

    public void setHasWon(boolean hasWon) {
        this.hasWon = hasWon;
    }


    public List<Card> getPlayerHand() {
        return PlayerHand;
    }

    public void setPlayerHand(List<Card> playerHand) {
        PlayerHand = playerHand;
    }
}
