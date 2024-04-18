package app.rest;

import app.models.ProfileBatuhan;
import app.repositories.ProfileBatuhanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profileBatuhan")
public class ProfileBatuhanController {

    @Autowired
    private ProfileBatuhanRepository profileBatuhanRepository;

    @GetMapping("/getAllBatuhan")
    public List<ProfileBatuhan> getAllProfileBatuhan() {
        return profileBatuhanRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileBatuhan> getProfileBatuhanById(@PathVariable Long id) {
        ProfileBatuhan profileBatuhan = profileBatuhanRepository.findById(id);
        if (profileBatuhan != null) {
            return new ResponseEntity<>(profileBatuhan, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ProfileBatuhan> createProfileBatuhan(@RequestBody ProfileBatuhan profileBatuhan) {
        ProfileBatuhan createdProfileBatuhan = profileBatuhanRepository.save(profileBatuhan);
        return new ResponseEntity<>(createdProfileBatuhan, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileBatuhan> updateProfileBatuhan(@PathVariable Long id, @RequestBody ProfileBatuhan profileBatuhan) {
        ProfileBatuhan existingProfileBatuhan = profileBatuhanRepository.findById(id);
        if (existingProfileBatuhan != null) {
            existingProfileBatuhan = profileBatuhanRepository.save(profileBatuhan);
            return new ResponseEntity<>(existingProfileBatuhan, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProfileBatuhan(@PathVariable Long id) {
        ProfileBatuhan existingProfileBatuhan = profileBatuhanRepository.findById(id);
        if (existingProfileBatuhan != null) {
            profileBatuhanRepository.deleteByid(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/joined")
    public List<Object[]> getAllJoined() {
        return profileBatuhanRepository.findAllJoined();
    }
}