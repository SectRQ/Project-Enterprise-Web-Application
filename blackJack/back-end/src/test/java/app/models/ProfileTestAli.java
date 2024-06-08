package app.models;

import static org.assertj.core.api.Fail.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;

import app.AliPackages.Profile;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import org.junit.jupiter.api.Test;

public class ProfileTestAli {

    @Test
    public void testConstructor() {
        Long id = 1L;
        String name = "John Doe";
        String age = "30";
        String country = "USA";
        String email = "john.doe@example.com";
        int matchesWon = 10;
        double credits = 50.0;
        int totalGamesPlayed = 20;

        Profile profile = new Profile(id, name, age, country, email, matchesWon, credits, totalGamesPlayed);

        assertEquals(id, profile.getId());
        assertEquals(name, profile.getName());
        assertEquals(age, profile.getAge());
        assertEquals(country, profile.getCountry());
        assertEquals(email, profile.getEmail());
        assertEquals(matchesWon, profile.getMatchesWon());
        assertEquals(credits, profile.getCredits());
        assertEquals(totalGamesPlayed, profile.getTotalGamesPlayed());
    }

    @Test
    public void testGettersAndSetters() {
        Profile profile = new Profile();
        Long id = 1L;
        String name = "John Doe";
        String age = "30";
        String country = "USA";
        String email = "john.doe@example.com";
        int matchesWon = 10;
        double credits = 50.0;
        int totalGamesPlayed = 20;

        profile.setId(id);
        profile.setName(name);
        profile.setAge(age);
        profile.setCountry(country);
        profile.setEmail(email);
        profile.setMatchesWon(matchesWon);
        profile.setCredits(credits);
        profile.setTotalGamesPlayed(totalGamesPlayed);

        assertEquals(id, profile.getId());
        assertEquals(name, profile.getName());
        assertEquals(age, profile.getAge());
        assertEquals(country, profile.getCountry());
        assertEquals(email, profile.getEmail());
        assertEquals(matchesWon, profile.getMatchesWon());
        assertEquals(credits, profile.getCredits());
        assertEquals(totalGamesPlayed, profile.getTotalGamesPlayed());
    }

    @Test
    public void testAnnotationsAndImports() {
        try {
            Entity entityAnnotation = Profile.class.getAnnotation(Entity.class);
            Column idColumnAnnotation = Profile.class.getDeclaredField("id").getAnnotation(Column.class);
            Column nameColumnAnnotation = Profile.class.getDeclaredField("name").getAnnotation(Column.class);

            assertEquals("app.models", entityAnnotation.name());
            assertEquals("id", idColumnAnnotation.name());
            assertEquals("name", nameColumnAnnotation.name());
        } catch (NoSuchFieldException e) {
            fail("Field not found: " + e.getMessage());
        }
    }

}

