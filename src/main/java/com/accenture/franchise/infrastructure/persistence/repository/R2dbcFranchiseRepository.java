package com.accenture.franchise.infrastructure.persistence.repository;

import com.accenture.franchise.infrastructure.persistence.entity.FranchiseEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface R2dbcFranchiseRepository extends ReactiveCrudRepository<FranchiseEntity, UUID> {

    Mono<Boolean> existsByName(String name);

    Mono<Boolean> existsByNameAndIdNot(String name, UUID id);
}
