package com.accenture.franchise.domain.exception;

import java.util.UUID;

public class FranchiseNotFoundException extends DomainException {

    public FranchiseNotFoundException(UUID id) {
        super("Franquicia no encontrada con id: " + id);
    }
}
