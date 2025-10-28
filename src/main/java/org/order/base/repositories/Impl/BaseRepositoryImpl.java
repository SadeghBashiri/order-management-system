package org.order.base.repositories.Impl;

import jakarta.persistence.*;
import org.order.base.domains.BaseEntity;
import org.order.base.repositories.BaseRepository;

import java.io.Serializable;
import java.util.*;

public class BaseRepositoryImpl<E extends BaseEntity<PK>, PK extends Serializable> implements BaseRepository<E, PK> {

    private final EntityManagerFactory emf;
    private EntityManager entityManager;

    public BaseRepositoryImpl(EntityManagerFactory emf) {
        this.emf = emf;
        this.entityManager = emf.createEntityManager();
    }

    @Override
    public void closeEntityManger() {
        if (entityManager != null && entityManager.isOpen()) {
            entityManager.close();
        }
        if (emf.isOpen()) {
            emf.close();
        }
    }

    private void beginTransaction() {
        if (!entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().begin();
        }
    }

    private void commitTransaction() {
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().commit();
        }
    }

    private void rollbackTransaction() {
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().rollback();
        }
    }

    @Override
    public E saveOne(E e) {
        try {
            beginTransaction();
            entityManager.persist(e);
            commitTransaction();
            return e;
        } catch (EntityExistsException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean saveMany(List<E> entities) {
        try {
            beginTransaction();
            for (E item : entities)
                entityManager.persist(item);
            commitTransaction();
            return true;
        } catch (EntityExistsException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public E updateOne(E e) {
        try {
            beginTransaction();
            E merged = entityManager.merge(e);
            commitTransaction();
            return merged;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<E> updateMany(List<E> entities) {
        List<E> updated = new ArrayList<>();
        try {
            beginTransaction();
            for (E item : entities) {
                updated.add(entityManager.merge(item));
            }
            commitTransaction();
            return updated;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<E> findById(Class<E> eClass, PK id) {
        E entity = entityManager.find(eClass, id);
        return entity != null ? Optional.of(entity) : Optional.empty();
    }

    @Override
    public boolean deleteById(Class<E> eClass, PK id) {
        try {
            beginTransaction();
            E entity = entityManager.getReference(eClass, id);
            entityManager.remove(entity);
            commitTransaction();
            return true;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteOne(E e) {
        try {
            beginTransaction();
            entityManager.remove(entityManager.contains(e) ? e : entityManager.merge(e));
            commitTransaction();
            return true;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteMany(List<E> entities) {
        try {
            beginTransaction();
            for (E entity : entities) {
                entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
            }
            commitTransaction();
            return true;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteAll(Iterable<? extends E> entities) {
        try {
            beginTransaction();
            for (E entity : entities) {
                entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
            }
            commitTransaction();
            return true;
        } catch (IllegalArgumentException | RollbackException ex) {
            rollbackTransaction();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public List<E> findAll(Class<E> eClass) {
        try {
            TypedQuery<E> query = entityManager.createQuery(
                    "select e from " + eClass.getSimpleName() + " e", eClass
            );
            return query.getResultList();
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }

    @Override
    public List<E> findAllByIdsIn(Class<E> eClass, Collection<PK> ids) {
        try {
            TypedQuery<E> query = entityManager.createQuery(
                    "select e from " + eClass.getSimpleName() + " e where e.id in :ids", eClass
            );
            query.setParameter("ids", ids);
            return query.getResultList();
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }
}
