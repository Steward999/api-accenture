package com.accenture.franchise.application.usecase.product;

import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.exception.ProductNotFoundException;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateProductNameUseCase {

    private final ProductRepository productRepository;

    @Transactional
    public Mono<Product> execute(UUID productId, UpdateNameRequest request) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(productId)))
                .flatMap(product ->
                        productRepository.existsByNameAndBranchIdAndIdNot(
                                request.name(), product.getBranchId(), productId)
                                .flatMap(exists -> {
                                    if (Boolean.TRUE.equals(exists)) {
                                        return Mono.error(new DuplicateNameException("producto", request.name()));
                                    }
                                    product.updateName(request.name());
                                    return productRepository.update(product);
                                })
                );
    }
}
