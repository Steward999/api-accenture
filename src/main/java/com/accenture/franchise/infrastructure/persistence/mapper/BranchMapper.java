package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.infrastructure.persistence.entity.BranchEntity;
import org.springframework.stereotype.Component;

@Component
public class BranchMapper {

    public BranchEntity toNewEntity(Branch branch) {
        return BranchEntity.ofNew(branch.getId(), branch.getName(), branch.getFranchiseId());
    }

    public BranchEntity toExistingEntity(Branch branch) {
        return BranchEntity.ofExisting(branch.getId(), branch.getName(), branch.getFranchiseId());
    }

    public Branch toDomain(BranchEntity entity) {
        return Branch.reconstitute(entity.getId(), entity.getName(), entity.getFranchiseId());
    }
}
