package app.models;


import app.repositories.ProfileRepository;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import org.springframework.data.annotation.Id;

@Entity
public class Profile {

    @Id
    private Long id;

    @Column
    private String name;
    @Column
    private String age;
    @Column
    private String country;
    @Column
    private String email;
    @Column
    private int matchesWon;
    @Column
    private double credits;
    @Column
    private int totalGamesPlayed;

    public Profile(Long id, String name, String age, String country, String email, int matchesWon, double credits, int totalGamesPlayed) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.email = email;
        this.matchesWon = matchesWon;
        this.credits = credits;
        this.totalGamesPlayed = totalGamesPlayed;
    }

    public Profile() {

    }

    public static Profile findByEmail(ProfileRepository profileRepository, String email) {
        return profileRepository.findByEmail(email);
    }

    // Getters and setters for all fields


    @jakarta.persistence.Id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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


}