package com.accenture.franchise.application.usecase.product;

import com.accenture.franchise.application.dto.request.CreateProductRequest;
import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.BranchRepository;
import com.accenture.franchise.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddProductToBranchUseCase {

    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Mono<Product> execute(UUID branchId, CreateProductRequest request) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(branchId)))
                .flatMap(branch ->
                        productRepository.existsByNameAndBranchId(request.name(), branchId)
                                .flatMap(exists -> {
                                    if (Boolean.TRUE.equals(exists)) {
                                        return Mono.error(new DuplicateNameException("producto", request.name()));
                                    }
                                    Product product = Product.create(request.name(), request.stock(), branchId);
                                    return productRepository.save(product);
                                })
                );
    }
}
