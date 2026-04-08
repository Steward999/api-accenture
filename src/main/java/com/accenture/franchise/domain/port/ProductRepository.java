package com.accenture.franchise.domain.port;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.model.TopProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Puerto de repositorio para la entidad Product.
 * Definido en el dominio; implementado en la capa de infraestructura.
 */
public interface ProductRepository {

    Mono<Product> save(Product product);

    Mono<Product> update(Product product);

    Mono<Product> findById(UUID id);

    Mono<Void> deleteById(UUID id);

    Mono<Boolean> existsByNameAndBranchId(String name, UUID branchId);

    Mono<Boolean> existsByNameAndBranchIdAndIdNot(String name, UUID branchId, UUID excludedId);

    Mono<Boolean> existsByIdAndBranchId(UUID productId, UUID branchId);

    /** Retorna el producto con mayor stock por cada sucursal de la franquicia dada. */
    Flux<TopProduct> findTopStockProductByBranch(UUID franchiseId);
}
