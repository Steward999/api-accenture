package com.accenture.franchise.domain.port;

import com.accenture.franchise.domain.model.Branch;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Puerto de repositorio para la entidad Branch.
 * Definido en el dominio; implementado en la capa de infraestructura.
 */
public interface BranchRepository {

    Mono<Branch> save(Branch branch);

    Mono<Branch> update(Branch branch);

    Mono<Branch> findById(UUID id);

    Mono<Boolean> existsByNameAndFranchiseId(String name, UUID franchiseId);

    Mono<Boolean> existsByNameAndFranchiseIdAndIdNot(String name, UUID franchiseId, UUID excludedId);

    Mono<Boolean> existsByIdAndFranchiseId(UUID branchId, UUID franchiseId);
}
