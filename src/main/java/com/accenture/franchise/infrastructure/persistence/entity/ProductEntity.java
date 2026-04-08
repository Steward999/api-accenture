package com.accenture.franchise.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("product")
public class ProductEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @Column("name")
    private String name;

    @Column("stock")
    private int stock;

    @Column("branch_id")
    private UUID branchId;

    @Transient
    private boolean newEntity;

    public static ProductEntity ofNew(UUID id, String name, int stock, UUID branchId) {
        ProductEntity e = new ProductEntity();
        e.id = id;
        e.name = name;
        e.stock = stock;
        e.branchId = branchId;
        e.newEntity = true;
        return e;
    }

    public static ProductEntity ofExisting(UUID id, String name, int stock, UUID branchId) {
        ProductEntity e = new ProductEntity();
        e.id = id;
        e.name = name;
        e.stock = stock;
        e.branchId = branchId;
        e.newEntity = false;
        return e;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public boolean isNew() { return newEntity; }

    public String getName() { return name; }
    public int getStock() { return stock; }
    public UUID getBranchId() { return branchId; }
}
