package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.FranchiseRepository;
import com.accenture.franchise.infrastructure.persistence.mapper.FranchiseMapper;
import com.accenture.franchise.infrastructure.persistence.repository.R2dbcFranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FranchiseRepositoryAdapter implements FranchiseRepository {

    private final R2dbcFranchiseRepository r2dbcRepo;
    private final FranchiseMapper mapper;

    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return r2dbcRepo.save(mapper.toNewEntity(franchise))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Franchise> update(Franchise franchise) {
        return r2dbcRepo.save(mapper.toExistingEntity(franchise))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Franchise> findById(UUID id) {
        return r2dbcRepo.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByName(String name) {
        return r2dbcRepo.existsByName(name);
    }

    @Override
    public Mono<Boolean> existsByNameAndIdNot(String name, UUID excludedId) {
        return r2dbcRepo.existsByNameAndIdNot(name, excludedId);
    }
}
