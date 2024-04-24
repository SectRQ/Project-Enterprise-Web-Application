package app.repositories;

import app.models.Lobby;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository("LOBBY.JPA")
@Transactional
public class lobbyRepository implements EntityRepository<Lobby> {


    @PersistenceContext
    protected EntityManager entityManager;


    @Override
    public Lobby deleteByid(long id) {

        Lobby lobby = this.entityManager.find(Lobby.class, id);
        if (lobby != null) {
            this.entityManager.remove(lobby);
            return lobby;
        }
        return null;
    }

    @Override
    public Lobby save(Lobby lobby) {
        return this.entityManager.merge((lobby));
    }


    @Override
    public List<Lobby> findByQuery(String jpqlName, Object ...params) {
        TypedQuery<Lobby> query =
                this.entityManager.createNamedQuery(jpqlName, Lobby.class);

        // resolve all parameter values into the query
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i+1, params[i]);
        }

        // execute the query and return the result
        return query.getResultList();
    }


    @Override
    public List<Lobby> findAll() {
        TypedQuery<Lobby> query = this.entityManager.createQuery("SELECT a FROM Lobby a ", Lobby.class);
        return query.getResultList();
    }

    @Override
    public Lobby findById(long id) {
        return this.entityManager.find(Lobby.class, id);
    }

}
