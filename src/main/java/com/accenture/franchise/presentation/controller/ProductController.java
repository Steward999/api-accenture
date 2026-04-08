package com.accenture.franchise.presentation.controller;

import com.accenture.franchise.application.dto.request.CreateProductRequest;
import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.application.dto.request.UpdateStockRequest;
import com.accenture.franchise.application.dto.response.ProductResponse;
import com.accenture.franchise.application.usecase.product.AddProductToBranchUseCase;
import com.accenture.franchise.application.usecase.product.DeleteProductUseCase;
import com.accenture.franchise.application.usecase.product.UpdateProductNameUseCase;
import com.accenture.franchise.application.usecase.product.UpdateProductStockUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@Validated
@RequiredArgsConstructor
public class ProductController {

    private final AddProductToBranchUseCase addProductToBranchUseCase;
    private final DeleteProductUseCase deleteProductUseCase;
    private final UpdateProductStockUseCase updateProductStockUseCase;
    private final UpdateProductNameUseCase updateProductNameUseCase;

    /** Criterio 4: Agregar producto a sucursal. */
    @PostMapping("/api/v1/branches/{branchId}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> addProduct(
            @PathVariable UUID branchId,
            @Valid @RequestBody CreateProductRequest request) {
        return addProductToBranchUseCase.execute(branchId, request)
                .map(p -> new ProductResponse(p.getId(), p.getName(), p.getStock(), p.getBranchId()));
    }

    /** Criterio 5: Eliminar producto de una sucursal. */
    @DeleteMapping("/api/v1/branches/{branchId}/products/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteProduct(
            @PathVariable UUID branchId,
            @PathVariable UUID productId) {
        return deleteProductUseCase.execute(branchId, productId);
    }

    /** Criterio 6: Modificar stock de un producto. */
    @PatchMapping("/api/v1/products/{productId}/stock")
    public Mono<ProductResponse> updateStock(
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateStockRequest request) {
        return updateProductStockUseCase.execute(productId, request)
                .map(p -> new ProductResponse(p.getId(), p.getName(), p.getStock(), p.getBranchId()));
    }

    /** Plus: Actualizar nombre del producto. */
    @PatchMapping("/api/v1/products/{productId}/name")
    public Mono<ProductResponse> updateName(
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateProductNameUseCase.execute(productId, request)
                .map(p -> new ProductResponse(p.getId(), p.getName(), p.getStock(), p.getBranchId()));
    }
}
