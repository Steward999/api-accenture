package com.accenture.franchise.domain.exception;

public class DuplicateNameException extends DomainException {

    public DuplicateNameException(String entity, String name) {
        super("Ya existe un(a) " + entity + " con el nombre: '" + name + "'");
    }
}
