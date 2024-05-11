package app.rest;

import app.APIConfig;
import app.exceptions.NotAcceptableException;
import app.models.Account;
//import app.notifications.emailService;
import app.repositories.EntityRepository;
import app.security.JWToken;
import app.security.SecureHasher;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Objects;


@RestController
@RequestMapping("authentication")
public class AuthenticationController {

    @Autowired
    APIConfig apiConfig;
//    @Autowired
//    emailService emailService;

    private static String UPLOADED_FOLDER = "/blackJack/backend/imageStore/";

    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @PostMapping(path = "/login")
    public ResponseEntity<Account> authenticateAccount(@RequestBody ObjectNode requestBody) {
        String email = requestBody.get("email").asText();
        String password = requestBody.get("password").asText();
        Account authenticatedAccount = null;
        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_email", email);
        String hashedPassword = SecureHasher.secureHash("Email-" + email + ":" + password);


        for (Account account : accounts) {
            // if the email in form not found in h2
            if (!Objects.equals(account.getEmail(), email)) {
                throw new NotAcceptableException("User not found with email: " + email);
            }
            if (account.getHashedPassword().equals(hashedPassword)) {
                authenticatedAccount = account;
                break;
            }
        }

        if (authenticatedAccount != null) {
            JWToken jwToken = new JWToken(authenticatedAccount.getDisplayName(), authenticatedAccount.getId(), authenticatedAccount.getRole());
            String tokenString = jwToken.encode(
                    apiConfig.getIssuer(),
                    apiConfig.getPassphrase(),
                    apiConfig.getDurationOfValidity()
            );

            return ResponseEntity.accepted()
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenString)
                    .body(authenticatedAccount);
        } else {
            throw new NotAcceptableException("Cannot authenticate user by email=" + requestBody.get("email").asText());
        }
    }


    @PostMapping(path = "/signup", produces = "application/json")
    public ResponseEntity<Account> makeAnAccount(@RequestBody ObjectNode signUpInfo) {
        String displayName = signUpInfo.get("displayName").asText();
        String email = signUpInfo.get("email").asText();
        String password = signUpInfo.get("password").asText();
        String confirmPassword = signUpInfo.get("confirmPassword").asText();

        if (!signUpInfo.has("displayName") || !signUpInfo.has("email") || !signUpInfo.has("password") || !signUpInfo.has("confirmPassword")) {
            throw new NotAcceptableException("Missing required fields in sign-up information.");
        }

        // passwords should match check
        if (!password.equals(confirmPassword)) {
            throw new NotAcceptableException("Passwords do not match!");
        }
        String hashedPassword = SecureHasher.secureHash("Email-" + email + ":" + password);

        Account newAccount = new Account(email, hashedPassword, displayName);
        newAccount.generateActivationCode();
        newAccount.setExpiration();

//        String activationLink = "http://localhost:8085/authentication/activate/" + newAccount.getActivationCode();
//
//        // Construct email body
//        String emailBody = "Welcome to our platform! Please click the following link to activate your account: " + activationLink;
//
//        // Send email to user
//        emailService.sendEmail(newAccount.getEmail(), "Account Activation", emailBody);

        this.accountEntityRepository.save(newAccount);
        return ResponseEntity.ok(newAccount);


    }

    @GetMapping(path = "/account/all", produces = "application/json")
    public List<Account> getAccounts() {
        return accountEntityRepository.findAll();
    }

    @GetMapping(path = "/profileBatuhan/{id}", produces = "application/json")
    public ResponseEntity<Account> getUserProfile(@PathVariable Long id) {
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    //In authentication controller, add a new endpoint that updates the email of an account with a given id.
    @PutMapping(path = "/updateEmail/{id}", produces = "application/json")
    public ResponseEntity<Account> updateEmail(@PathVariable Long id, @RequestBody ObjectNode requestBody) {
        // Retrieve the new email from the request body
        String newEmail = requestBody.get("email").asText();

        // Find the account with the given id
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            // Update the email of the account
            account.setEmail(newEmail);

            // Save the updated account to the database
            accountEntityRepository.save(account);

            // Return the updated account
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    //insert profile image
    @PostMapping(path = "/uploadProfileImage/{id}", produces = "application/json")
    public ResponseEntity<Account> insertProfileImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File is empty");
        }

        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            try {
                byte[] bytes = file.getBytes();
                String base64Image = Base64.getEncoder().encodeToString(bytes);
                account.setProfilePicture(base64Image);
                accountEntityRepository.save(account);
                return ResponseEntity.ok(account);
            } catch (IOException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while uploading the file");
            } catch (DataAccessException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while saving the account");
            }
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    @PutMapping(path = "/updateDisplayName/{id}", produces = "application/json")
    public ResponseEntity<Account> updateDisplayName(@PathVariable Long id, @RequestBody ObjectNode requestBody) {
        // Retrieve the new display name from the request body
        String newDisplayName = requestBody.get("displayName").asText();

        // Find the account with the given id
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            // Update the display name of the account
            account.setDisplayName(newDisplayName);

            // Save the updated account to the database
            accountEntityRepository.save(account);

            // Return the updated account
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    //update age
    @PutMapping(path = "/updateAge/{id}", produces = "application/json")
    public ResponseEntity<Account> updateAge(@PathVariable Long id, @RequestBody ObjectNode requestBody) {
        // Retrieve the new age from the request body
        int newAge = requestBody.get("age").asInt();

        // Find the account with the given id
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            // Update the age of the account
            account.setAge(newAge);

            // Save the updated account to the database
            accountEntityRepository.save(account);

            // Return the updated account
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    //update country
    @PutMapping(path = "/updateCountry/{id}", produces = "application/json")
    public ResponseEntity<Account> updateCountry(@PathVariable Long id, @RequestBody ObjectNode requestBody) {
        // Retrieve the new country from the request body
        JsonNode countryNode = requestBody.get("country");
        if (countryNode == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Country is not provided or something" +
                    " is wrong with the request body.");
        }
        String newCountry = countryNode.asText();

        // Find the account with the given id
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            // Update the country of the account
            account.setCountry(newCountry);

            // Save the updated account to the database
            accountEntityRepository.save(account);

            // Return the updated account
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }
}
