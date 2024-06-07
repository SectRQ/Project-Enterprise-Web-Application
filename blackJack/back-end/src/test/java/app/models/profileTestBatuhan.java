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
}