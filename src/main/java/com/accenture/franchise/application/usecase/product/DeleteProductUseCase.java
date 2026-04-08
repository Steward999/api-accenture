package com.accenture.franchise.application.usecase.product;

import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.ProductNotFoundException;
import com.accenture.franchise.domain.port.BranchRepository;
import com.accenture.franchise.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteProductUseCase {

    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Mono<Void> execute(UUID branchId, UUID productId) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(branchId)))
                .flatMap(branch ->
                        productRepository.existsByIdAndBranchId(productId, branchId)
                                .flatMap(exists -> {
                                    if (Boolean.FALSE.equals(exists)) {
                                        return Mono.error(new ProductNotFoundException(productId));
                                    }
                                    return productRepository.deleteById(productId);
                                })
                );
    }
}
