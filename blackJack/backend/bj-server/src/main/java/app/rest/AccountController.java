package app.rest;

import app.models.Account;
import app.repositories.EntityRepository;
import app.rest.exceptions.PreConditionFailedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


}
