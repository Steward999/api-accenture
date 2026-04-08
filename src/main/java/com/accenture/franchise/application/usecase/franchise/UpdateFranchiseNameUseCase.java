package com.accenture.franchise.application.usecase.franchise;

import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateFranchiseNameUseCase {

    private final FranchiseRepository franchiseRepository;

    @Transactional
    public Mono<Franchise> execute(UUID franchiseId, UpdateNameRequest request) {
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMap(franchise ->
                        franchiseRepository.existsByNameAndIdNot(request.name(), franchiseId)
                                .flatMap(exists -> {
                                    if (Boolean.TRUE.equals(exists)) {
                                        return Mono.error(new DuplicateNameException("franquicia", request.name()));
                                    }
                                    franchise.updateName(request.name());
                                    return franchiseRepository.update(franchise);
                                })
                );
    }
}
