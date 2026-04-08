package com.accenture.franchise.application.usecase.branch;

import com.accenture.franchise.application.dto.request.CreateBranchRequest;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.port.BranchRepository;
import com.accenture.franchise.domain.port.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddBranchToFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;
    private final BranchRepository branchRepository;

    @Transactional
    public Mono<Branch> execute(UUID franchiseId, CreateBranchRequest request) {
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise ->
                        branchRepository.existsByNameAndFranchiseId(request.name(), franchiseId)
                                .flatMap(exists -> {
                                    if (Boolean.TRUE.equals(exists)) {
                                        return Mono.error(new DuplicateNameException("sucursal", request.name()));
                                    }
                                    Branch branch = Branch.create(request.name(), franchiseId);
                                    return branchRepository.save(branch);
                                })
                );
    }
}
