package app.models;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Embeddable
public class ProfileBatuhan{

    @Id
    private Long id;
//    private String name;
    private String age;

    private String profilePicture;

    private String country;

//    private String email;
    private int matchesWon;
    private double credits;
    private int totalGamesPlayed;


    public ProfileBatuhan(Long id,  String age, String country,String profilePicture , int matchesWon, double credits, int totalGamesPlayed) {
        this.id = id;
//        this.name = name;
        this.age = age;
        this.country = country;
        this.profilePicture = profilePicture;
//        this.email = email;
        this.matchesWon = matchesWon;
        this.credits = credits;
        this.totalGamesPlayed = totalGamesPlayed;
    }

    public ProfileBatuhan() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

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

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }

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