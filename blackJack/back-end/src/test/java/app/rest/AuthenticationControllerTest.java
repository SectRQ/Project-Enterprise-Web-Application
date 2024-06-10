package app.rest;

import app.models.Account;
import app.repositories.AccountRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AuthenticationControllerTest {

    @MockBean
    private AccountRepository accountRepository;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void canSignUp(){
        // create an account
        Account mockAccount = new Account("test-account@gmail.com", "TestAccount");
        mockAccount.setPassword("Testpassword123!");

        // Mock the behavior of accountRepository.save to return the mock account
        Mockito.when(accountRepository.save(Mockito.any(Account.class))).thenReturn(mockAccount);

        // mock a requestbody
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("displayName", "TestAccount");
        requestBody.put("email", "test-account@gmail.com");
        requestBody.put("password", "Testpassword123!");
        requestBody.put("confirmPassword", "Testpassword123!");

        // send a POST request
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/authentication/signup", requestBody, Account.class);

        // check if the status code of the response is OK
        assertEquals(accountResponse.getStatusCode(), HttpStatus.OK, "Status code should be the same");

        // Verify the response body is not null and has the expected display name
        assertNotNull(accountResponse.getBody(), "Body should not be null");
        assertEquals(accountResponse.getBody().getDisplayName(), mockAccount.getDisplayName(),
                "ResponseBody displayName should be the same as mockAccount.getDisplayName");
    }
    @Test
    public void missingDisplayNameInSignUp(){
        // Creating the request body without display name
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("email", "test-account@gmail.com");
        requestBody.put("password", "Testpassword123!");
        requestBody.put("confirmPassword", "Testpassword123!");

        // send a POST request
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/authentication/signup", requestBody, Account.class);

        // check if the status code of the response is NOT_ACCEPTABLE
        assertEquals(accountResponse.getStatusCode(), HttpStatus.NOT_ACCEPTABLE, "Status code should be the same");
    }

    @Test
    public void canResetPassword() {
        // create account and define password
        String newPassword = "newPassword123!";
        Account account = new Account("test-account@gmail.com", "TestAcc");
        String activationCode = account.getActivationCode();

        // Mock the behavior of accountRepository.findByQuery to return the created account when the activation code is provided
        Mockito.when(accountRepository.findByQuery("find_right_code", activationCode))
                .thenReturn(Collections.singletonList(account));

        // Creating request body
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("activationCode", activationCode);
        requestBody.put("password", newPassword);
        requestBody.put("confirmPassword", newPassword);

        Mockito.when(accountRepository.save(Mockito.any(Account.class))).thenAnswer(invocation -> {
            Account savedAccount = invocation.getArgument(0);
            savedAccount.setPassword(newPassword); // Hash the password as it would be done in the actual code
            return savedAccount;
        });

        // Sending a POST request to reset password
        ResponseEntity<Account> responseEntity = restTemplate.postForEntity("/authentication/resetPassword",
                requestBody,
                Account.class);

        // Verifying response, body not null and password
        assertEquals(responseEntity.getStatusCode(), HttpStatus.OK, "Status code should be the same");
        assertNotNull(responseEntity.getBody(), "Body should not be null");
        assertEquals(responseEntity.getBody().getHashedPassword(), account.hashPassword(newPassword),
                "Body password should be the same as account password");
    }


}
