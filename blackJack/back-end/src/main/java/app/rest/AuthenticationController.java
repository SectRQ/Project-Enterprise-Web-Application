package app.rest;

import app.APIConfig;
import app.exceptions.NotAcceptableException;
import app.models.Account;
import app.repositories.EntityRepository;
import app.security.JWToken;
import app.security.SecureHasher;
import app.services.EmailService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;


@RestController
@RequestMapping("authentication")
public class AuthenticationController {

    @Autowired
    APIConfig apiConfig;
    @Autowired
    EmailService emailService;
    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @PostMapping(path = "/login")
    public ResponseEntity<Account> authenticateAccount(@RequestBody ObjectNode requestBody) {
        String email = requestBody.get("email").asText();
        String password = requestBody.get("password").asText();

        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_email", email);
        Account authenticatedAccount = accounts.size() > 0 ? accounts.get(0) : null;

        if (authenticatedAccount == null || !authenticatedAccount.verifyPassword(password)) {
            throw new NotAcceptableException("Cannot authenticate account with email=" + email);
        }

        JWToken jwToken = new JWToken(authenticatedAccount.getDisplayName(), authenticatedAccount.getId());
        String tokenString = jwToken.encode(
                apiConfig.getIssuer(),
                apiConfig.getPassphrase(),
                apiConfig.getDurationOfValidity());

        return ResponseEntity.accepted()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenString)
                .body(authenticatedAccount);
    }


    @PostMapping(path = "/signup", produces = "application/json")
    public ResponseEntity<Account> makeAnAccount(@RequestBody ObjectNode signUpInfo) {
        JsonNode displayNameNode = signUpInfo.get("displayName");
        JsonNode emailNode = signUpInfo.get("email");
        JsonNode passwordNode = signUpInfo.get("password");
        JsonNode confirmPasswordNode = signUpInfo.get("confirmPassword");

        if (displayNameNode == null || emailNode == null || passwordNode == null || confirmPasswordNode == null) {
            throw new NotAcceptableException("Missing required fields in sign-up information.");
        }

        String displayName = displayNameNode.asText();
        String email = emailNode.asText();
        String password = passwordNode.asText();
        String confirmPassword = confirmPasswordNode.asText();

        // passwords should match check
        if (!password.equals(confirmPassword)) {
            throw new NotAcceptableException("Passwords do not match!");
        }

        Account newAccount = new Account(email, displayName);
        newAccount.setPassword(password);
        this.accountEntityRepository.save(newAccount);

        return ResponseEntity.ok(newAccount);
    }


    @PostMapping(path = "/requestPasswordReset")
    public ResponseEntity<Account> requestPasswordReset(@RequestBody ObjectNode requestBody) {
        String email = requestBody.get("email").asText();
        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_email", email);
        Account account = accounts.size() > 0 ? accounts.get(0) : null;

        if (account == null) {
            throw new NotAcceptableException("Cannot find account with email=" + email);
        }

        String code = account.generateActivationCode();
        account.setActivationCode(code);
        this.accountEntityRepository.save(account);

//        String resetLinkLocal = "https://front-end-ige8.onrender.com/#/passwordResetLink?token=" + code;
        String resetLinkLocal = "http://localhost:4909/#/passwordResetLink?token=" + code;

        String emailBody = "To reset your password, click the following link: " + resetLinkLocal;
        emailService.sendSimpleMessage(account.getEmail(), "Password Reset", emailBody);
        return ResponseEntity.ok(account);
    }

    @PostMapping(path = "/resetPassword")
    public ResponseEntity<Account> resetPassword(@RequestBody ObjectNode requestBody) {
        String code = requestBody.get("activationCode").asText();
        String password = requestBody.get("password").asText();
        String confirmPassword = requestBody.get("confirmPassword").asText();
        if (!password.equals(confirmPassword)) {
            throw new NotAcceptableException("Passwords do not match!");
        }


        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_code", code);
        Account account = accounts.size() > 0 ? accounts.get(0) : null;

        if (account == null) {
            throw new NotAcceptableException("Cannot find account with code=" + code);
        }
        account.setPassword(password);
        String newCode = account.generateActivationCode();
        account.setActivationCode(newCode);
        this.accountEntityRepository.save(account);
        return ResponseEntity.ok(account);
    }
    @PostMapping(path = "/changePassword")
    public ResponseEntity<?> changePassword(@RequestBody ObjectNode requestBody) {
        // Extract request fields
        String currentPassword = requestBody.get("currentPassword").asText();
        String newPassword = requestBody.get("newPassword").asText();
        String confirmPassword = requestBody.get("confirmPassword").asText();
        Long accountId = requestBody.get("accountId").asLong(); // Get the logged-in user's ID

        // Check if new password and confirm password match
        if (!newPassword.equals(confirmPassword)) {
            throw new NotAcceptableException("New passwords do not match!");
        }

        // Fetch the account by accountId
        Account account = accountEntityRepository.findById(accountId);


        // Verify current password
        if (!account.verifyPassword(currentPassword)) { // Ensure verifyPassword checks the hashed password
            throw new NotAcceptableException("Current password is incorrect.");
        }

        // Set the new password
        account.setPassword(newPassword); // Ensure this hashes the password
        accountEntityRepository.save(account);

        return ResponseEntity.ok(Map.of("message", "Password successfully changed."));
    }

    @GetMapping(path = "/account/all", produces = "application/json")
    public List<Account> getAccounts() {
        return accountEntityRepository.findAll();
    }

    @GetMapping(path = "/profile/{id}", produces = "application/json")
    public ResponseEntity<Account> getUserProfile(@PathVariable Long id) {
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

}
