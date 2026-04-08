package com.accenture.franchise.domain.exception;

import java.util.UUID;

public class ProductNotFoundException extends DomainException {

    public ProductNotFoundException(UUID id) {
        super("Producto no encontrado con id: " + id);
    }
}
