package com.accenture.franchise.infrastructure.persistence.repository;

import com.accenture.franchise.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface R2dbcProductRepository extends ReactiveCrudRepository<ProductEntity, UUID> {

    Mono<Boolean> existsByNameAndBranchId(String name, UUID branchId);

    Mono<Boolean> existsByNameAndBranchIdAndIdNot(String name, UUID branchId, UUID id);

    Mono<Boolean> existsByIdAndBranchId(UUID id, UUID branchId);
}
