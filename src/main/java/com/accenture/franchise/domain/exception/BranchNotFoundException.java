package com.accenture.franchise.domain.exception;

import java.util.UUID;

public class BranchNotFoundException extends DomainException {

    public BranchNotFoundException(UUID id) {
        super("Sucursal no encontrada con id: " + id);
    }
}
