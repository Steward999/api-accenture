package com.accenture.franchise.application.usecase.product;

import com.accenture.franchise.application.dto.request.UpdateStockRequest;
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
public class UpdateProductStockUseCase {

    private final ProductRepository productRepository;

    @Transactional
    public Mono<Product> execute(UUID productId, UpdateStockRequest request) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(productId)))
                .flatMap(product -> {
                    product.updateStock(request.stock());
                    return productRepository.update(product);
                });
    }
}
