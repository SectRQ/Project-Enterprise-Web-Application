package app.rest;

import app.models.Account;
import app.repositories.AccountRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AccountControllerTest {

    @MockBean
    private AccountRepository accountRepository;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void totalGamesPlayedTest() {

        // Creating account for test
        Account mockAccount = new Account("test@gmail.com", "Test");
        mockAccount.setPassword("TestAccount123!");
        long accountid = 1L;
        mockAccount.setId(accountid);

        // Mock accountRepository.findById to return the mock account
        Mockito.when(accountRepository.findById(accountid)).thenReturn(mockAccount);

        // Mock accountRepository.save to return the mock account
        Mockito.when(accountRepository.save(Mockito.any(Account.class))).thenReturn(mockAccount);

        // create a request body with total games played 10
        Map<String, Integer> requestBody = new HashMap<>();
        requestBody.put("totalGamesPlayed", 10);

        // send a POST request
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/account/updateGamesPlayed/" + accountid, requestBody, Account.class);

        // check if the status code of the response is OK
        assertEquals(accountResponse.getStatusCode(), HttpStatus.OK, "Status code should be the same");

        // Verify the response body is not null and has the expected total games played
        assertNotNull(accountResponse.getBody(), "Body should not be null");
        assertEquals(accountResponse.getBody().getTotalGamesPlayed(), requestBody.get("totalGamesPlayed"),
                "ResponseBody totalGamesPlayed should be the same as in the request");


    }

    @Test
    public void updateGamesAccountNotFoundTest() {

        long accountid = 1L;

        Map<String, Integer> requestBody = new HashMap<>();
        requestBody.put("totalGamesPlayed", 10);

        // Return null account
        Mockito.when(accountRepository.findById(accountid)).thenReturn(null);

        // send a POST request
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/account/updateGamesPlayed/" + accountid, requestBody, Account.class);

        // Check if NOT FOUND status is provided
        assertEquals(accountResponse.getStatusCode(), HttpStatus.NOT_FOUND);
    }

    @Test
    public void updateCreditsTest() {

        // Creating account for test
        Account mockAccount = new Account("test@gmail.com", "Test");
        mockAccount.setPassword("TestAccount123!");
        long accountid = 1L;
        mockAccount.setId(accountid);

        // Mock accountRepository.findById to return the mock account
        Mockito.when(accountRepository.findById(accountid)).thenReturn(mockAccount);

        // Mock accountRepository.save to return the mock account
        Mockito.when(accountRepository.save(Mockito.any(Account.class))).thenReturn(mockAccount);

        // create a request body with 5000 credits
        Map<String, Integer> requestBody = new HashMap<>();
        requestBody.put("playerCredits", 5000);

        // send a POST request to update credits
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/account/updateCredits/" + accountid, requestBody, Account.class);

        // check if the status code of the response is OK
        assertEquals(accountResponse.getStatusCode(), HttpStatus.OK, "Status code should be the same");

        // Verify the response body is not null and has the expected credits
        assertNotNull(accountResponse.getBody(), "Body should not be null");
        assertEquals(accountResponse.getBody().getCredits(), requestBody.get("playerCredits"),
                "ResponseBody playerCredits should be the same as in the request");
    }

    @Test
    public void updateCreditsRequestBodyInvalidTest() {


        // Creating account for test
        Account mockAccount = new Account("test@gmail.com", "Test");
        mockAccount.setPassword("TestAccount123!");
        long accountid = 1L;
        mockAccount.setId(accountid);

        // Mock accountRepository.findById to return the mock account
        Mockito.when(accountRepository.findById(accountid)).thenReturn(mockAccount);

        // Send post request with null
        ResponseEntity<Account> accountResponse = restTemplate.postForEntity("/account/updateCredits/" + accountid, null, Account.class);

        // check if the status code of the response is unsupported
        assertEquals(accountResponse.getStatusCode(), HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Status code should be the same");


    }

}
