package com.accenture.franchise.application.usecase.product;

import com.accenture.franchise.application.dto.response.TopProductResponse;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.port.FranchiseRepository;
import com.accenture.franchise.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetTopStockProductsUseCase {

    private final FranchiseRepository franchiseRepository;
    private final ProductRepository productRepository;

    public Flux<TopProductResponse> execute(UUID franchiseId) {
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(reactor.core.publisher.Mono.error(new FranchiseNotFoundException(franchiseId)))
                .flatMapMany(franchise ->
                        productRepository.findTopStockProductByBranch(franchiseId)
                                .map(tp -> new TopProductResponse(
                                        tp.branchId(),
                                        tp.branchName(),
                                        tp.productId(),
                                        tp.productName(),
                                        tp.stock()
                                ))
                );
    }
}
