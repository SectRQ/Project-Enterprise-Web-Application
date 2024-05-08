package app.rest;

import app.models.Profile;
import app.models.ProfileBatuhan;
import app.repositories.ProfileBatuhanRepository;
import app.repositories.ProfileRepository;
import app.rest.exceptions.PreConditionNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profileBatuhan")
public class ProfileBatuhanController {

    @Autowired
    private ProfileBatuhanRepository profileRepository;
    @GetMapping(path = "/{id}", produces = "application/json")
    public ResponseEntity<ProfileBatuhan> getProfileById(@PathVariable long id) {
        ProfileBatuhan profile = profileRepository.findById(id);
        if (profile == null) {
            throw new PreConditionNotFoundException("Profile with id " + id + " not found");
        }
        return ResponseEntity.ok().body(profile);
    }

}
