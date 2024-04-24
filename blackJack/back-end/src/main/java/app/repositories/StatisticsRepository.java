package app.repositories;

import app.models.Statistic;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Transactional
@Repository
@Primary
public class StatisticsRepository implements EntityRepository<Statistic> {


    @PersistenceContext
    protected EntityManager entityManager;

    @Override
    public List<Statistic> findAll() {
        TypedQuery<Statistic> query = entityManager.createQuery("select s from Statistic s", Statistic.class);
        return query.getResultList();
    }

    @Override
    public Statistic findById(long id) {
        return entityManager.find(Statistic.class, id);

    }

    @Override
    public Statistic deleteByid(long id) {
        Statistic scooter = findById(id);
        if (scooter != null) {
            entityManager.remove(scooter);
        }
        return scooter;
    }

    @Override
    public Statistic save(Statistic statistic) {
        return entityManager.merge(statistic);
    }

    @Override
    public List<Statistic> findByQuery(String jpqlName, Object... params) {

        TypedQuery<Statistic> query = entityManager.createNamedQuery(jpqlName, Statistic.class);

        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }
        return query.getResultList();
    }
}
