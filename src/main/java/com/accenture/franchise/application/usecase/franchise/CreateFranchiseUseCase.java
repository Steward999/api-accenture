package com.accenture.franchise.application.usecase.franchise;

import com.accenture.franchise.application.dto.request.CreateFranchiseRequest;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CreateFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    @Transactional
    public Mono<Franchise> execute(CreateFranchiseRequest request) {
        return franchiseRepository.existsByName(request.name())
                .flatMap(exists -> {
                    if (Boolean.TRUE.equals(exists)) {
                        return Mono.error(new DuplicateNameException("franquicia", request.name()));
                    }
                    Franchise franchise = Franchise.create(request.name());
                    return franchiseRepository.save(franchise);
                });
    }
}
