package com.casl.examples.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorQueryService {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void seedDeterministicData() {
        for (int authorNumber = 1; authorNumber <= 3; authorNumber++) {
            AuthorEntity author = new AuthorEntity("Autor " + authorNumber);
            author.addBook("Libro " + authorNumber + " A");
            author.addBook("Libro " + authorNumber + " B");
            entityManager.persist(author);
        }
    }

    @Transactional(readOnly = true)
    public int countBooksNaively() {
        List<AuthorEntity> authors = entityManager.createQuery(
                "select author from AuthorEntity author order by author.id", AuthorEntity.class
        ).getResultList();
        return authors.stream().mapToInt(author -> author.getBooks().size()).sum(); // Error didáctico: cada colección lazy puede disparar otra consulta (N+1).
    }

    @Transactional(readOnly = true)
    public int countBooksWithFetchJoin() {
        List<AuthorEntity> authors = entityManager.createQuery(
                "select distinct author from AuthorEntity author left join fetch author.books order by author.id",
                AuthorEntity.class
        ).getResultList();
        return authors.stream().mapToInt(author -> author.getBooks().size()).sum();
    }
}