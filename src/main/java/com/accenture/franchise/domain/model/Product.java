package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;
import com.accenture.franchise.domain.exception.InvalidStockException;

import java.util.Objects;
import java.util.UUID;

/**
 * Entidad de dominio: Producto.
 * Invariantes: nombre no vacío (max 100 chars), stock >= 0, branchId no nulo.
 */
public class Product {

    private final UUID id;
    private String name;
    private int stock;
    private final UUID branchId;

    private Product(UUID id, String name, int stock, UUID branchId) {
        this.id = Objects.requireNonNull(id, "El id del producto no puede ser nulo");
        this.name = validateName(name);
        this.stock = validateStock(stock);
        this.branchId = Objects.requireNonNull(branchId, "El branchId no puede ser nulo");
    }

    public static Product create(String name, int stock, UUID branchId) {
        return new Product(UUID.randomUUID(), name, stock, branchId);
    }

    public static Product reconstitute(UUID id, String name, int stock, UUID branchId) {
        return new Product(id, name, stock, branchId);
    }

    public Product updateStock(int newStock) {
        this.stock = validateStock(newStock);
        return this;
    }

    public Product updateName(String newName) {
        this.name = validateName(newName);
        return this;
    }

    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("El nombre del producto no puede estar vacío");
        }
        String trimmed = name.trim();
        if (trimmed.length() > 100) {
            throw new DomainException("El nombre del producto no puede exceder 100 caracteres");
        }
        return trimmed;
    }

    private static int validateStock(int stock) {
        if (stock < 0) {
            throw new InvalidStockException("El stock no puede ser negativo: " + stock);
        }
        return stock;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }
    public UUID getBranchId() { return branchId; }
}
