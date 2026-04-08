package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.port.BranchRepository;
import com.accenture.franchise.infrastructure.persistence.mapper.BranchMapper;
import com.accenture.franchise.infrastructure.persistence.repository.R2dbcBranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BranchRepositoryAdapter implements BranchRepository {

    private final R2dbcBranchRepository r2dbcRepo;
    private final BranchMapper mapper;

    @Override
    public Mono<Branch> save(Branch branch) {
        return r2dbcRepo.save(mapper.toNewEntity(branch))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Branch> update(Branch branch) {
        return r2dbcRepo.save(mapper.toExistingEntity(branch))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Branch> findById(UUID id) {
        return r2dbcRepo.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByNameAndFranchiseId(String name, UUID franchiseId) {
        return r2dbcRepo.existsByNameAndFranchiseId(name, franchiseId);
    }

    @Override
    public Mono<Boolean> existsByNameAndFranchiseIdAndIdNot(String name, UUID franchiseId, UUID excludedId) {
        return r2dbcRepo.existsByNameAndFranchiseIdAndIdNot(name, franchiseId, excludedId);
    }

    @Override
    public Mono<Boolean> existsByIdAndFranchiseId(UUID branchId, UUID franchiseId) {
        return r2dbcRepo.existsByIdAndFranchiseId(branchId, franchiseId);
    }
}
