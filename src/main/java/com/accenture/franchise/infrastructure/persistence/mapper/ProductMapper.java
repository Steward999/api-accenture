package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.infrastructure.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductEntity toNewEntity(Product product) {
        return ProductEntity.ofNew(
                product.getId(), product.getName(), product.getStock(), product.getBranchId());
    }

    public ProductEntity toExistingEntity(Product product) {
        return ProductEntity.ofExisting(
                product.getId(), product.getName(), product.getStock(), product.getBranchId());
    }

    public Product toDomain(ProductEntity entity) {
        return Product.reconstitute(
                entity.getId(), entity.getName(), entity.getStock(), entity.getBranchId());
    }
}
