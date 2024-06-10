package app.repositories;

import app.models.Account;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Repository;

import jakarta.persistence.Entity;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = {Repository.class, Entity.class}))
public class AccountRepositoryTest {

    @Qualifier("ACCOUNT.JPA")
    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @Test
    public void testSaveAnAccount(){
        // create user
        Account account = new Account("test-account@gmail.com", "TestAccount");
        account.setPassword("Testpassword123!");

        // Save the user
        Account savedAccount = accountEntityRepository.save(account);

        // verify it
        Account foundAccount = accountEntityRepository.findById(savedAccount.getId());

        // check if found acc is not null and if acc has the same email as found acc
        assertNotNull(foundAccount, "Account should exist");
        assertEquals(account.getEmail(), foundAccount.getEmail(), "Accounts should have the same email");
    }
    @Test
    public void testDeleteAnAccount(){
        // create user
        Account account = new Account("test-account@gmail.com", "TestAccount");
        account.setPassword("Testpassword123!");

        // Save the user
        Account savedAccount = accountEntityRepository.save(account);

        // Delete the user
        accountEntityRepository.deleteByid(savedAccount.getId());

        // Verify that the acc was deleted
        Account foundAccount = accountEntityRepository.findById(savedAccount.getId());
        assertNull(foundAccount, "Account should not exist");
    }

}
