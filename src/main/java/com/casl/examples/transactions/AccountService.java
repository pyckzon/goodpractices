package com.casl.examples.transactions;

import com.casl.examples.persistence.AccountEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(long id, String name) {
        entityManager.persist(new AccountEntity(id, name));
    }

    @Transactional
    public void saveThenFail(long id, String name) {
        entityManager.persist(new AccountEntity(id, name));
        throw new IllegalStateException("Fallo didáctico para provocar rollback");
    }

    @Transactional(readOnly = true)
    public long count() {
        return entityManager.createQuery("select count(a) from AccountEntity a", Long.class)
                .getSingleResult();
    }

    public void saveThroughSelfInvocation(long id, String name) {
        save(id, name); // Error: llamada interna directa; no cruza el proxy que aplica @Transactional.
    }
}