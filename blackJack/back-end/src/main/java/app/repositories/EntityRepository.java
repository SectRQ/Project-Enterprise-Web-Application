package app.repositories;

import java.util.List;

public interface EntityRepository<E> {
    List<E> findAll();// finds all available instances
    E findById(long id);
    E deleteByid(long id);
    E save(E e);
    List<E> findByQuery(String jpqlName, Object... params);

}
