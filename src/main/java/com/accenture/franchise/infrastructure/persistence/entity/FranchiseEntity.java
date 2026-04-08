package com.accenture.franchise.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("franchise")
public class FranchiseEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @Column("name")
    private String name;

    @Transient
    private boolean newEntity;

    public static FranchiseEntity ofNew(UUID id, String name) {
        FranchiseEntity e = new FranchiseEntity();
        e.id = id;
        e.name = name;
        e.newEntity = true;
        return e;
    }

    public static FranchiseEntity ofExisting(UUID id, String name) {
        FranchiseEntity e = new FranchiseEntity();
        e.id = id;
        e.name = name;
        e.newEntity = false;
        return e;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public boolean isNew() { return newEntity; }

    public String getName() { return name; }
}
