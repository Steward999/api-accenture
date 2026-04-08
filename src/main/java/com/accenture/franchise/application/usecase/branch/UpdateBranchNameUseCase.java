package com.accenture.franchise.application.usecase.branch;

import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.port.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateBranchNameUseCase {

    private final BranchRepository branchRepository;

    @Transactional
    public Mono<Branch> execute(UUID branchId, UpdateNameRequest request) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(branchId)))
                .flatMap(branch ->
                        branchRepository.existsByNameAndFranchiseIdAndIdNot(
                                request.name(), branch.getFranchiseId(), branchId)
                                .flatMap(exists -> {
                                    if (Boolean.TRUE.equals(exists)) {
                                        return Mono.error(new DuplicateNameException("sucursal", request.name()));
                                    }
                                    branch.updateName(request.name());
                                    return branchRepository.update(branch);
                                })
                );
    }
}
