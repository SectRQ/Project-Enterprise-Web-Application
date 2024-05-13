package app.rest;

import app.models.Account;
import app.models.ProfileBatuhan;
import app.repositories.EntityRepository;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.Map;

@RestController
@RequestMapping("/account")
public class AccountController {
    private static String UPLOADED_FOLDER = "blackJack/frontEnd/public/flags/";

    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @PostMapping(path = "makeAccount", produces = "application/json")
    public Account addAccount(@RequestBody Account account) {

        if (account != null) {

            return accountEntityRepository.save(account);


        } else {
            throw new PreConditionFailedException("Request body is null or empty");
        }

    }

    @GetMapping(path = "/", produces = "application/json")
    public List<Account> getAccounts() {
        return accountEntityRepository.findAll();
    }

    @Transactional
    @PutMapping("/{accountId}/addFriend/{friendId}")
    public ResponseEntity<Account> friendRequest(@PathVariable Long accountId, @PathVariable Long friendId) {
        // Retrieve the lobby from the repository
        Account account = accountEntityRepository.findById(accountId);
        Account friend = accountEntityRepository.findById(friendId);

        if (account != null) {

            // Add the account to the friend list of the lobby
            account.getFriends().add(friend);

            // Update the lobby in the repository
            accountEntityRepository.save(account);

            return ResponseEntity.ok(account);
        } else {
            // Lobby not found
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(path = "{id}", produces = "application/json")
    public ResponseEntity<Account> getSessionAccount(@PathVariable() long id) {
        Account account = this.accountEntityRepository.findById(id);

        if (account == null) {
            throw new PreConditionNotFoundException("Cannot provide an lobby with id=" + id);
        }

        return ResponseEntity.ok().body(account);
    }

    @Transactional
    @PutMapping(path = "/updateEmail/{id}", produces = "application/json")
    public ResponseEntity<Account> updateEmail(@PathVariable Long id, @RequestBody Map<String, String> requestBody) {
        // Retrieve the new email from the request body
        String newEmail = requestBody.get("email");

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
    @PostMapping(path = "/uploadProfileImage/{id}", consumes = "multipart/form-data")
    public ResponseEntity<Account> uploadProfileImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File is empty");
        }

        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            try {
                String base64Image = Base64.getEncoder().encodeToString(file.getBytes());
                account.setProfilePicture(base64Image);
                accountEntityRepository.save(account);
                return ResponseEntity.ok(account);
            } catch (IOException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while uploading the file");
            }
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    @PostMapping(path = "/updateCredits/{id}")
    public ResponseEntity<Account> updateCredits(@PathVariable Long id, @RequestBody Map<String, Double> requestBody) {

        Double credits = requestBody.get("playerCredits");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setCredits(credits);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }

    @PostMapping(path = "/updateWins/{id}")
    public ResponseEntity<Account> updateWins(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {



        Integer matchesWon = requestBody.get("matchesWon");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setMatchesWon(matchesWon);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }


}






//    private String sanitizeFilename(String filename) {
//        return filename.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
//    }


