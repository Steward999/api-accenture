package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;

import java.util.Objects;
import java.util.UUID;

/**
 * Entidad de dominio: Sucursal.
 * Invariante: nombre no vacío (max 100 chars), franchiseId no nulo.
 */
public class Branch {

    private final UUID id;
    private String name;
    private final UUID franchiseId;

    private Branch(UUID id, String name, UUID franchiseId) {
        this.id = Objects.requireNonNull(id, "El id de la sucursal no puede ser nulo");
        this.name = validateName(name);
        this.franchiseId = Objects.requireNonNull(franchiseId, "El franchiseId no puede ser nulo");
    }

    public static Branch create(String name, UUID franchiseId) {
        return new Branch(UUID.randomUUID(), name, franchiseId);
    }

    public static Branch reconstitute(UUID id, String name, UUID franchiseId) {
        return new Branch(id, name, franchiseId);
    }

    public Branch updateName(String newName) {
        this.name = validateName(newName);
        return this;
    }

    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("El nombre de la sucursal no puede estar vacío");
        }
        String trimmed = name.trim();
        if (trimmed.length() > 100) {
            throw new DomainException("El nombre de la sucursal no puede exceder 100 caracteres");
        }
        return trimmed;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public UUID getFranchiseId() { return franchiseId; }
}
