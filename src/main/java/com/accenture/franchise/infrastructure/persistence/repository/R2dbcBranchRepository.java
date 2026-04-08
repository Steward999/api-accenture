package com.accenture.franchise.infrastructure.persistence.repository;

import com.accenture.franchise.infrastructure.persistence.entity.BranchEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface R2dbcBranchRepository extends ReactiveCrudRepository<BranchEntity, UUID> {

    Mono<Boolean> existsByNameAndFranchiseId(String name, UUID franchiseId);

    Mono<Boolean> existsByNameAndFranchiseIdAndIdNot(String name, UUID franchiseId, UUID id);

    Mono<Boolean> existsByIdAndFranchiseId(UUID id, UUID franchiseId);
}
