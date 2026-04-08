package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.infrastructure.persistence.entity.FranchiseEntity;
import org.springframework.stereotype.Component;

@Component
public class FranchiseMapper {

    public FranchiseEntity toNewEntity(Franchise franchise) {
        return FranchiseEntity.ofNew(franchise.getId(), franchise.getName());
    }

    public FranchiseEntity toExistingEntity(Franchise franchise) {
        return FranchiseEntity.ofExisting(franchise.getId(), franchise.getName());
    }

    public Franchise toDomain(FranchiseEntity entity) {
        return Franchise.reconstitute(entity.getId(), entity.getName());
    }
}
