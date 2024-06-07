package app.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProfileBatuhanTest {

    ProfileBatuhan profile1, profile2;

    @BeforeEach
    void setup() {
        this.profile1 = new ProfileBatuhan(1L, "John", 28, "USA", "profilePicture1", "john@example.com", 12, 60.0, 22);
        this.profile2 = new ProfileBatuhan(2L, "Emma", 26, "Canada", "profilePicture2", "emma@example.com", 14, 80.0, 24);
    }

    @Test
    void testProfileDetails() {
        assertEquals(1L, profile1.getId());
        assertEquals("John", profile1.getName());
        assertEquals("USA", profile1.getCountry());
        assertEquals(28, profile1.getAge());

        assertEquals("john@example.com", profile1.getEmail());
        assertEquals("profilePicture1", profile1.getProfilePicture());

        assertEquals(12, profile1.getMatchesWon());
        assertEquals(22, profile1.getTotalGamesPlayed());
        assertEquals(60.0, profile1.getCredits());

        assertNotEquals(profile1.getName(), profile2.getName());
        assertNotEquals(profile1.getAge(), profile2.getAge());
        assertNotEquals(profile1.getCountry(), profile2.getCountry());
        assertNotEquals(profile1.getProfilePicture(), profile2.getProfilePicture());
        assertNotEquals(profile1.getEmail(), profile2.getEmail());
        assertNotEquals(profile1.getMatchesWon(), profile2.getMatchesWon());
        assertNotEquals(profile1.getCredits(), profile2.getCredits());
        assertNotEquals(profile1.getTotalGamesPlayed(), profile2.getTotalGamesPlayed());
    }
//    @Test
//    void testSetMethods() {
//        // Test setId
//        profile1.setId(3L);
//        assertEquals(3L, profile1.getId());
//
//        // Test setName
//        profile1.setName("Batusko");
//        assertEquals("Batusko", profile1.getName());
//
//        // Test setAge
//        profile1.setAge(32);
//        assertEquals(32, profile1.getAge());
//
//        // Test setCountry
//        profile1.setCountry("The Netherlands");
//        assertEquals("The Netherlands", profile1.getCountry());
//
//        // Test setProfilePicture
//        profile1.setProfilePicture("NULL");
//        assertEquals("NULL", profile1.getProfilePicture());
//
//        // Test setEmail
//        profile1.setEmail("batuhanarslan585858@gmail.com");
//        assertEquals("batuhanarslan585858@gmail.com", profile1.getEmail());
//
//        // Test setMatchesWon
//        profile1.setMatchesWon(15);
//        assertEquals(15, profile1.getMatchesWon());
//
//        // Test setCredits
//        profile1.setCredits(70.0);
//        assertEquals(70.0, profile1.getCredits());
//
//        // Test setTotalGamesPlayed
//        profile1.setTotalGamesPlayed(25);
//        assertEquals(25, profile1.getTotalGamesPlayed());
//    }

    @Test
    void testSetModification() {
        // Test setId
        profile1.setId(3L);
        assertEquals(3L, profile1.getId());

        // Test setName
        profile1.setName("Batus");
        assertEquals("Batus", profile1.getName());

        // Test setAge
        profile1.setAge(32);
        assertEquals(32, profile1.getAge());

        // Test setCountry
        profile1.setCountry("The Netherlands");
        assertEquals("The Netherlands", profile1.getCountry());

        // Test setProfilePicture
        profile1.setProfilePicture("NULL");
        assertEquals("NULL", profile1.getProfilePicture());

        // Test setEmail
        profile1.setEmail("Batuhan@example.com");
        assertEquals("Batuhan@example.com", profile1.getEmail());

        // Test setMatchesWon
        profile1.setMatchesWon(15);
        assertEquals(15, profile1.getMatchesWon());

        // Test setCredits
        profile1.setCredits(70.0);
        assertEquals(70.0, profile1.getCredits());

        // Test setTotalGamesPlayed
        profile1.setTotalGamesPlayed(25);
        assertEquals(25, profile1.getTotalGamesPlayed());
    }
    }