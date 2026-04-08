package com.accenture.franchise.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("branch")
public class BranchEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @Column("name")
    private String name;

    @Column("franchise_id")
    private UUID franchiseId;

    @Transient
    private boolean newEntity;

    public static BranchEntity ofNew(UUID id, String name, UUID franchiseId) {
        BranchEntity e = new BranchEntity();
        e.id = id;
        e.name = name;
        e.franchiseId = franchiseId;
        e.newEntity = true;
        return e;
    }

    public static BranchEntity ofExisting(UUID id, String name, UUID franchiseId) {
        BranchEntity e = new BranchEntity();
        e.id = id;
        e.name = name;
        e.franchiseId = franchiseId;
        e.newEntity = false;
        return e;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public boolean isNew() { return newEntity; }

    public String getName() { return name; }
    public UUID getFranchiseId() { return franchiseId; }
}
