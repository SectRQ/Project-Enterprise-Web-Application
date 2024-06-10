package app.rest;

import app.models.Account;
import app.repositories.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ProfileControllerTest {

    @Autowired
    private AccountController profileController;

    @Autowired
    private AccountRepository profileRepository;

    @Test
    void contextLoads() {
        assertThat(profileController).isNotNull();
        assertThat(profileRepository).isNotNull();
    }

    @Test
    void testGetProfileName() {
        // Create a new Account
        Account account = new Account();
        account.setDisplayName("Batuhan");

        // Save the account to the database
        account = profileRepository.save(account);

        // Now fetch the Account using the method in AccountController
        Account fetchedAccount = profileController.getSessionAccount(account.getId()).getBody();

        // Check that the fetched account is not null and has the expected name
        assertThat(fetchedAccount).isNotNull();
        assertEquals(account.getDisplayName(), fetchedAccount.getDisplayName());
    }
    @Test
    void testGetProfileEmail() {
        // Create a new Account
        Account account = new Account();
        account.setDisplayName("Batuhan");
        account.setEmail("MikeTyson@example.com");

        // Save the account to the database
        account = profileRepository.save(account);

        // Now fetch the Account using the method in AccountController
        Account fetchedAccount = profileController.getSessionAccount(account.getId()).getBody();

        // Check that the fetched account is not null and has the expected name
        assertThat(fetchedAccount).isNotNull();
        assertEquals(account.getEmail(), fetchedAccount.getEmail());
    }

    @Test
    void testGetMatchesWon() {
        // Create a new account
        Account account = new Account();
        account.setMatchesWon(5);

        // Saving the account
        account = profileRepository.save(account);

        // Using the method in AccountController to fetch the account
        Account fetchedAccount = profileController.getSessionAccount(account.getId()).getBody();

        // Check that the fetched account is not null and has the expected name
        assertThat(fetchedAccount).isNotNull();
        assertEquals(account.getMatchesWon(), fetchedAccount.getMatchesWon());
    }

    @Test
    void testGetTotalGamesPlayed() {
        // Creating a new account
        Account account = new Account();
        account.setTotalGamesPlayed(10);

        // Saving the account
        account = profileRepository.save(account);

        // Using the method in AccountController
        Account fetchedAccount = profileController.getSessionAccount(account.getId()).getBody();

        // Check that the fetched account is not null and has the expected name
        assertThat(fetchedAccount).isNotNull();
        assertEquals(account.getTotalGamesPlayed(), fetchedAccount.getTotalGamesPlayed());
    }

}