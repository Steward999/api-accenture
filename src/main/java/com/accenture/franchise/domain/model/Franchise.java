package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;

import java.util.Objects;
import java.util.UUID;

/**
 * Entidad raíz de dominio: Franquicia.
 * Invariante: el nombre no puede ser nulo, vacío ni exceder 100 caracteres.
 */
public class Franchise {

    private final UUID id;
    private String name;

    private Franchise(UUID id, String name) {
        this.id = Objects.requireNonNull(id, "El id de la franquicia no puede ser nulo");
        this.name = validateName(name);
    }

    /** Factory method para crear una nueva franquicia (genera UUID). */
    public static Franchise create(String name) {
        return new Franchise(UUID.randomUUID(), name);
    }

    /** Factory method para reconstituir desde persistencia. */
    public static Franchise reconstitute(UUID id, String name) {
        return new Franchise(id, name);
    }

    /** Actualiza el nombre respetando las invariantes del dominio. */
    public Franchise updateName(String newName) {
        this.name = validateName(newName);
        return this;
    }

    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("El nombre de la franquicia no puede estar vacío");
        }
        String trimmed = name.trim();
        if (trimmed.length() > 100) {
            throw new DomainException("El nombre de la franquicia no puede exceder 100 caracteres");
        }
        return trimmed;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
}
