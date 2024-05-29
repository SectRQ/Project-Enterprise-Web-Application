package app.repositories;

import app.models.Account;
import app.models.Card;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Transactional
public class CardRepository implements EntityRepository<Card> {


    @PersistenceContext
    protected EntityManager entityManager;


    @Override
    public Card deleteByid(long id) {

        Card card = this.entityManager.find(Card.class, id);
        if (card != null) {
            this.entityManager.remove(card);
            return card;
        }
        return null;
    }

    @Override
    public Card save(Card card) {
        return this.entityManager.merge((card));
    }


    @Override
    public List<Card> findByQuery(String jpqlName, Object... params) {
        TypedQuery<Card> query =
                this.entityManager.createNamedQuery(jpqlName, Card.class);

        // resolve all parameter values into the query
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }

        // execute the query and return the result
        return query.getResultList();
    }


    @Override
    public List<Card> findAll() {
        TypedQuery<Card> query = this.entityManager.createQuery("SELECT a FROM Card a ", Card.class);
        return query.getResultList();
    }

    @Override
    public Card findById(long id) {
        return this.entityManager.find(Card.class, id);
    }

}
