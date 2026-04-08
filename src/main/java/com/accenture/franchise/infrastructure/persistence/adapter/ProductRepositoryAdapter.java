package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.model.TopProduct;
import com.accenture.franchise.domain.port.ProductRepository;
import com.accenture.franchise.infrastructure.persistence.mapper.ProductMapper;
import com.accenture.franchise.infrastructure.persistence.repository.R2dbcProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {

    private final R2dbcProductRepository r2dbcRepo;
    private final ProductMapper mapper;
    private final DatabaseClient databaseClient;

    @Override
    public Mono<Product> save(Product product) {
        return r2dbcRepo.save(mapper.toNewEntity(product))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Product> update(Product product) {
        return r2dbcRepo.save(mapper.toExistingEntity(product))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Product> findById(UUID id) {
        return r2dbcRepo.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return r2dbcRepo.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByNameAndBranchId(String name, UUID branchId) {
        return r2dbcRepo.existsByNameAndBranchId(name, branchId);
    }

    @Override
    public Mono<Boolean> existsByNameAndBranchIdAndIdNot(String name, UUID branchId, UUID excludedId) {
        return r2dbcRepo.existsByNameAndBranchIdAndIdNot(name, branchId, excludedId);
    }

    @Override
    public Mono<Boolean> existsByIdAndBranchId(UUID productId, UUID branchId) {
        return r2dbcRepo.existsByIdAndBranchId(productId, branchId);
    }

    /**
     * Retorna el producto con mayor stock de cada sucursal para una franquicia dada.
     * Usa DISTINCT ON (PostgreSQL) para obtener el top 1 por sucursal ordenado por stock DESC.
     */
    @Override
    public Flux<TopProduct> findTopStockProductByBranch(UUID franchiseId) {
        String sql = """
                SELECT DISTINCT ON (p.branch_id)
                    p.id        AS product_id,
                    p.name      AS product_name,
                    p.stock,
                    p.branch_id,
                    b.name      AS branch_name
                FROM product p
                JOIN branch b ON p.branch_id = b.id
                WHERE b.franchise_id = :franchiseId
                ORDER BY p.branch_id, p.stock DESC
                """;

        return databaseClient.sql(sql)
                .bind("franchiseId", franchiseId)
                .map((row, meta) -> new TopProduct(
                        row.get("branch_id", UUID.class),
                        row.get("branch_name", String.class),
                        row.get("product_id", UUID.class),
                        row.get("product_name", String.class),
                        row.get("stock", Integer.class)
                ))
                .all();
    }
}
