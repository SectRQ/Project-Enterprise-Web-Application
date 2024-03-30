package app.repositories;

import app.models.Account;
import app.models.Lobby;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository("ACCOUNT.JPA")
@Transactional
public class AccountRepository implements EntityRepository<Account> {


    @PersistenceContext
    protected EntityManager entityManager;


    @Override
    public Account deleteByid(long id) {

        Account account = this.entityManager.find(Account.class, id);
        if (account != null) {
            this.entityManager.remove(account);
            return account;
        }
        return null;
    }

    @Override
    public Account save(Account account) {
        return this.entityManager.merge((account));
    }


    @Override
    public List<Account> findByQuery(String jpqlName, Object... params) {
        TypedQuery<Account> query =
                this.entityManager.createNamedQuery(jpqlName, Account.class);

        // resolve all parameter values into the query
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }

        // execute the query and return the result
        return query.getResultList();
    }


    @Override
    public List<Account> findAll() {
        TypedQuery<Account> query = this.entityManager.createQuery("SELECT a FROM Account a ", Account.class);
        return query.getResultList();
    }

    @Override
    public Account findById(long id) {
        return this.entityManager.find(Account.class, id);
    }

}


