package app.rest;

import app.models.Profile;
import app.repositories.ProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ProfileControllerTest {

    @Autowired
    private ProfileController profileController;

    @Autowired
    private ProfileRepository profileRepository;

    @Test
    void contextLoads() {
        assertThat(profileController).isNotNull();
        assertThat(profileRepository).isNotNull();
    }

    @Test
    void testGetProfile() {
        Long existingProfileId = 1L;
        Optional<Profile> profile = profileRepository.findById(existingProfileId);
        assertThat(profile).isNotNull();
    }


}