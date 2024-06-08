package app.models;

import app.rest.converter.CardSetConverter;
import app.security.SecureHasher;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@NamedQueries({
        @NamedQuery(name = "find_right_email", query = "SELECT a FROM Account a WHERE a.email = ?1"),
        @NamedQuery(name = "find_right_code", query = "SELECT b FROM Account b WHERE b.activationCode = ?1"),

})
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id")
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

    private boolean claimedThousand = false;
    private boolean claimedTwoThousand = false;


    @Column
    private int streak = 0;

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
    private int totalGamesPlayed = 0;


    @Column(length = 1000) // Adjust the length as needed
    @Convert(converter = CardSetConverter.class)
    private List<Card> PlayerHand = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.accountCreationDate = LocalDate.now();
    }


    @ManyToOne
    @JsonBackReference
    private Lobby lobby;


    @OneToOne
    private Lobby invitedTo;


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


    public Account(String email, String displayName) {
        this.id = 0L;
        this.email = email;
        this.displayName = displayName;
        this.activationCode = generateActivationCode();
    }

    // generate unique line of numbers and letters
    public String generateActivationCode() {
        return UUID.randomUUID().toString();
    }

    // method for hashing the password with the ID
    public String hashPassword(String password) {
        return SecureHasher.secureHash("Email-" + this.getActivationCode() + ":" + password);
    }

    // verifying the hashed password
    public boolean verifyPassword(String password) {
        return this.hashPassword(password).equals(this.getHashedPassword());
    }

    public void setPassword(String newPassword) {
        this.setHashedPassword(this.hashPassword(newPassword));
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

    public boolean isClaimedThousand() {
        return claimedThousand;
    }

    public void setClaimedThousand(boolean claimedThousand) {
        this.claimedThousand = claimedThousand;
    }

    public boolean isClaimedTwoThousand() {
        return claimedTwoThousand;
    }

    public void setClaimedTwoThousand(boolean claimedTwoThousand) {
        this.claimedTwoThousand = claimedTwoThousand;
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

    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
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


    // generate unique line of numbers and letters

    public List<Card> getPlayerHand() {
        return PlayerHand;
    }

    public void setPlayerHand(List<Card> playerHand) {
        PlayerHand = playerHand;
    }

    public Lobby getInvitedTo() {
        return invitedTo;
    }

    public void setInvitedTo(Lobby invitedTo) {
        this.invitedTo = invitedTo;
    }
}


