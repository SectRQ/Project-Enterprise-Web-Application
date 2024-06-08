//package app.rest;
//
//import app.AliPackages.EditProfile;
//import app.AliPackages.Profile;
//import app.AliPackages.EditProfileRepository;
//import app.rest.exceptions.PreConditionFailedException;
//import app.rest.exceptions.PreConditionNotFoundException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/edit-profile")
//public class EditProfileController {
//
//    @Autowired
//    private EditProfileRepository editProfileRepository;
//
//
//
//
//    @PutMapping(path = "/update", consumes = "application/json", produces = "application/json")
//    public ResponseEntity<Profile> updateProfile(@RequestBody Profile updatedProfile) {
//        if (updatedProfile != null && updatedProfile.getId() != null) {
//            Profile existingProfile = profileRepository.findById(updatedProfile.getId());
//            if (existingProfile == null) {
//                throw new PreConditionNotFoundException("Profile with id " + updatedProfile.getId() + " not found");
//            }
//            Profile savedProfile = profileRepository.save(updatedProfile);
//            return ResponseEntity.ok().body(savedProfile);
//        } else {
//            throw new PreConditionFailedException("Updated profile object is null or empty");
//        }
//    }
//
//
//
//}
