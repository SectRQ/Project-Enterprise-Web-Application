package app.repositories;

import app.models.imageTest;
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
public class imageTestRepository implements EntityRepository<imageTest> {
    @PersistenceContext
    protected EntityManager entityManager;

    @Override
    public List<imageTest> findAll() {
        TypedQuery<imageTest> query = entityManager.createQuery("select i from imageTest i", imageTest.class);
        return query.getResultList();
    }

    @Override
    public imageTest findById(long id) {
        return entityManager.find(imageTest.class, id);
    }

    @Override
    public imageTest deleteByid(long id) {
        imageTest image = findById(id);
        if (image != null) {
            entityManager.remove(image);
        }
        return image;
    }

    @Override
    public imageTest save(imageTest image) {
        return entityManager.merge(image);
    }

    @Override
    public List<imageTest> findByQuery(String jpqlName, Object... params) {
        TypedQuery<imageTest> query = entityManager.createNamedQuery(jpqlName, imageTest.class);
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }
        return query.getResultList();
    }
}