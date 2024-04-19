package app.rest;

import app.models.Account;
import app.models.ProfileBatuhan;
import app.repositories.EntityRepository;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {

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

    @GetMapping(path = "/getAccounts", produces = "application/json")
    public List<Account> getAccounts() {
        return accountEntityRepository.findAll();
    }
    @Transactional
    @PutMapping("/{accountId}/addFriend/{friendId}")
    public ResponseEntity<Account> friendRequest(@PathVariable Long accountId, @PathVariable Long friendId) {
        // Retrieve the lobby from the repository
        Account account = accountEntityRepository.findById(accountId);
        Account friend= accountEntityRepository.findById(friendId);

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
    @GetMapping(path = "getOneAccount/{id}", produces = "application/json")
    public ResponseEntity<Account> getOneLobby(@PathVariable() long id) {
        Account account = this.accountEntityRepository.findById(id);

        if (account == null) {
            throw new PreConditionNotFoundException("Cannot provide an lobby with id=" + id);
        }

        return ResponseEntity.ok().body(account);
    }

}
