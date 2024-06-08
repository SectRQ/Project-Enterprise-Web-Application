package app.AliPackages;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class EditProfile{

    @Id
    private Long id;

    private String image;
    private String name;
    private int age;
    private String country;
    private String email;

    public EditProfile(Long id, String image, String name, int age, String country, String email) {
        this.id = id;
        this.image = image;
        this.name = name;
        this.age = age;
        this.country = country;
        this.email = email;
    }

    public EditProfile() {

    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String displayName) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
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

    public void setId(Long id) {
        this.id = id;
    }


    public Long getId() {
        return id;
    }
}