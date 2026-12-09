package com.casl.examples.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "demo_account")
public class AccountEntity {
    @Id
    private long id;

    private String name;

    protected AccountEntity() {
    }

    public AccountEntity(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}