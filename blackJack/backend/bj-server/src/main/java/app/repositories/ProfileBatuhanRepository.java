package app.repositories;

import app.models.ProfileBatuhan;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ProfileBatuhanRepository implements EntityRepository<ProfileBatuhan> {

    @PersistenceContext
    protected EntityManager entityManager;

    @Override
    public List<ProfileBatuhan> findAll() {
        TypedQuery<ProfileBatuhan> query = entityManager.createQuery("SELECT p FROM ProfileBatuhan p", ProfileBatuhan.class);
        return query.getResultList();
    }

    @Override
    public ProfileBatuhan findById(long id) {
        return entityManager.find(ProfileBatuhan.class, id);
    }

    @Override
    public ProfileBatuhan deleteByid(long id) {
        ProfileBatuhan profileBatuhan = findById(id);
        if (profileBatuhan != null) {
            entityManager.remove(profileBatuhan);
        }
        return profileBatuhan;
    }

    @Override
    public ProfileBatuhan save(ProfileBatuhan profileBatuhan) {
        return entityManager.merge(profileBatuhan);
    }

    @Override
    public List<ProfileBatuhan> findByQuery(String jpqlName, Object... params) {
        TypedQuery<ProfileBatuhan> query = entityManager.createNamedQuery(jpqlName, ProfileBatuhan.class);
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }
        return query.getResultList();
    }
}