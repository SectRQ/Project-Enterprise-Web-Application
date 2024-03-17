package app.rest;

import app.APIConfig;
import app.exceptions.NotAcceptableException;
import app.models.Account;
import app.security.JWToken;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/authentication")
public class AuthenticationController {

    @Autowired
    APIConfig apiConfig;

    @PostMapping(path = "/login")
    public ResponseEntity<Account> authenticateAccount(@RequestBody ObjectNode requestBody){
        String email = requestBody.get("email").asText();
        String password = requestBody.get("password").asText();
        String username;

        try{
            String [] emailPart = email.split("@");
            username = emailPart[0];
        } catch (Exception e) {
            throw new NotAcceptableException("Invalid email format");
        }

        if (!username.isEmpty() && !password.isEmpty() && Objects.equals(password, username)) {
            Account account = new Account(0L, email, password, "registered user");
            JWToken jwToken = new JWToken(account.getDisplayName(), account.getId(), account.getRole());
            String tokenString = jwToken.encode(
                    apiConfig.getIssuer(),
                    apiConfig.getPassphrase(),
                    apiConfig.getDurationOfValidity()
            );

            return ResponseEntity.accepted()
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenString)
                    .body(account);
        } else {
            throw new NotAcceptableException("Cannot authenticate user by email=" + requestBody.get("email").asText());
        }

    }
}
