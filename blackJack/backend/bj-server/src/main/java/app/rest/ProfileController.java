package app.rest;

import app.models.Profile;
import app.repositories.ProfileRepository;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private ProfileRepository profileRepository;

    @GetMapping("/")
    public String profileWelcome(){
        return "Welcome to Profile backend.";
    }


    @GetMapping(path = "/{id}", produces = "application/json")
    public ResponseEntity<Profile> getProfileById(@PathVariable long id) {
        Profile profile = profileRepository.findById(id).orElse(null);
        if (profile == null) {
            throw new PreConditionNotFoundException("Profile with id " + id + " not found");
        }
        return ResponseEntity.ok().body(profile);
    }

    @GetMapping(path = "/all", produces = "application/json")
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    @PostMapping(path = "/create", consumes = "application/json", produces = "application/json")
    public Profile createProfile(@RequestBody Profile profile) {
        if (profile != null) {
            return profileRepository.save(profile);
        } else {
            throw new PreConditionFailedException("Profile object is null or empty");
        }
    }

    @PutMapping(path = "/update", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Profile> updateProfile(@RequestBody Profile updatedProfile) {
        if (updatedProfile != null && updatedProfile.getId() != null) {
            Profile existingProfile = profileRepository.findById(updatedProfile.getId()).orElse(null);
            if (existingProfile == null) {
                throw new PreConditionNotFoundException("Profile with id " + updatedProfile.getId() + " not found");
            }
            Profile savedProfile = profileRepository.save(updatedProfile);
            return ResponseEntity.ok().body(savedProfile);
        } else {
            throw new PreConditionFailedException("Updated profile object is null or empty");
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable long id) {
        Profile profileToDelete = profileRepository.findById(id).orElse(null);
        if (profileToDelete == null) {
            throw new PreConditionNotFoundException("Profile with id " + id + " not found");
        }
        profileRepository.deleteById(id); // Hier wordt de delete-methode uitgevoerd

        return ResponseEntity.noContent().build();
    }

    @PostMapping ("/addTest")
    public int addTests(){
        profileRepository.save(new Profile(1L,"vds","12","Nederland","noffddw@fes.com",6,64,34));
        profileRepository.save(new Profile(2L,"vdsfddfff","1vfd2","Nedersdsdland","nddcofw@fes.com",6,64,34));
        profileRepository.save(new Profile(3L,"vdsDSA","12","Nederlandw123","nofw@fefefefs.com",6,64,34));
        profileRepository.save(new Profile(4L,"kkkk","15","Nederlandw00","n55@ft.com",7,67,355));
        return 0;
    }




}
