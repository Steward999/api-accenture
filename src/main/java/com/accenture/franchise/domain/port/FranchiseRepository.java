package com.accenture.franchise.domain.port;

import com.accenture.franchise.domain.model.Franchise;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Puerto de repositorio para la entidad Franchise.
 * Definido en el dominio; implementado en la capa de infraestructura.
 */
public interface FranchiseRepository {

    Mono<Franchise> save(Franchise franchise);

    Mono<Franchise> update(Franchise franchise);

    Mono<Franchise> findById(UUID id);

    Mono<Boolean> existsByName(String name);

    Mono<Boolean> existsByNameAndIdNot(String name, UUID excludedId);
}
