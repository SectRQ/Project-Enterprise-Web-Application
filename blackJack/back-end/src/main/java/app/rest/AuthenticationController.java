package app.rest;

import app.APIConfig;
import app.exceptions.NotAcceptableException;
import app.models.Account;
import app.repositories.EntityRepository;
import app.security.JWToken;
import app.security.SecureHasher;
import app.services.EmailService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


@RestController
@RequestMapping("authentication")
public class AuthenticationController {

    @Autowired
    APIConfig apiConfig;
    @Autowired
    EmailService emailService;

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
            JWToken jwToken = new JWToken(authenticatedAccount.getDisplayName(), authenticatedAccount.getId());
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

        this.accountEntityRepository.save(newAccount);
        return ResponseEntity.ok(newAccount);
    }


    @PostMapping(path = "/requestPasswordReset")
    public ResponseEntity<Account> requestPasswordReset(@RequestBody ObjectNode requestBody) {
        Account authenticatedAccount = null;
        String email = requestBody.get("email").asText();
        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_email", email);
        for (Account account : accounts) {
            if (account != null) {
                String code = account.generateActivationCode();
                account.setActivationCode(code);
                this.accountEntityRepository.save(account);

                String resetLinkLocal = "https://front-end-ige8.onrender.com/#/passwordResetLink?token=" + code;

//                String resetLinkLocal = "http://localhost:4909/#/passwordResetLink?token=" + code;

                String emailBody = "To reset your password, click the following link: " + resetLinkLocal;
                emailService.sendSimpleMessage(account.getEmail(), "Password Reset", emailBody);
                authenticatedAccount = account;
            }

        }
        return ResponseEntity.ok(authenticatedAccount);
    }

    @PostMapping(path = "/resetPassword")
    public ResponseEntity<Account> resetPassword(@RequestBody ObjectNode requestBody) {
        Account authenticatedAccount = null;
            String code = requestBody.get("activationCode").asText();
        String password = requestBody.get("password").asText();
        String confirmPassword = requestBody.get("confirmPassword").asText();
        if (!password.equals(confirmPassword)) {
            throw new NotAcceptableException("Passwords do not match!");
        }

        List<Account> accounts = this.accountEntityRepository.findByQuery("find_right_code", code);
        for (Account account : accounts) {
            if (account != null) {
                String hashedPassword = SecureHasher.secureHash("Email-" + account.getEmail() + ":" + password);
                account.setHashedPassword(hashedPassword);
                account.setActivationCode(null);
                this.accountEntityRepository.save(account);
                authenticatedAccount = account;
            }
        }
        return ResponseEntity.ok(authenticatedAccount);
    }

    /**
     * @return
     * @Author Ali
     */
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


//    //insert profile image
//    @PostMapping(path = "/uploadProfileImage/{id}", produces = "application/json")
//    public ResponseEntity<Account> insertProfileImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
//        if (file.isEmpty()) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File is empty");
//        }
//
//        Account account = accountEntityRepository.findById(id);
//
//        if (account != null) {
//            try {
//                byte[] bytes = file.getBytes();
//                String base64Image = Base64.getEncoder().encodeToString(bytes);
//                account.setProfilePicture(base64Image);
//                accountEntityRepository.save(account);
//                return ResponseEntity.ok(account);
//            } catch (IOException e) {
//                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while uploading the file");
//            } catch (DataAccessException e) {
//                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while saving the account");
//            }
//        } else {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
//        }
//    }
}
