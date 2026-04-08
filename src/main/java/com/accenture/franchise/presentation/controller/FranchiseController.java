package com.accenture.franchise.presentation.controller;

import com.accenture.franchise.application.dto.request.CreateFranchiseRequest;
import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.application.dto.response.FranchiseResponse;
import com.accenture.franchise.application.dto.response.TopProductResponse;
import com.accenture.franchise.application.usecase.franchise.CreateFranchiseUseCase;
import com.accenture.franchise.application.usecase.franchise.UpdateFranchiseNameUseCase;
import com.accenture.franchise.application.usecase.product.GetTopStockProductsUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
@Validated
public class FranchiseController {

    private final CreateFranchiseUseCase createFranchiseUseCase;
    private final UpdateFranchiseNameUseCase updateFranchiseNameUseCase;
    private final GetTopStockProductsUseCase getTopStockProductsUseCase;

    /** Criterio 2: Agregar nueva franquicia. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<FranchiseResponse> createFranchise(@Valid @RequestBody CreateFranchiseRequest request) {
        return createFranchiseUseCase.execute(request)
                .map(f -> new FranchiseResponse(f.getId(), f.getName()));
    }

    /** Plus: Actualizar nombre de franquicia. */
    @PatchMapping("/{franchiseId}/name")
    public Mono<FranchiseResponse> updateName(
            @PathVariable UUID franchiseId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateFranchiseNameUseCase.execute(franchiseId, request)
                .map(f -> new FranchiseResponse(f.getId(), f.getName()));
    }

    /** Criterio 7: Producto con más stock por sucursal para una franquicia. */
    @GetMapping("/{franchiseId}/top-products")
    public Flux<TopProductResponse> getTopProducts(@PathVariable UUID franchiseId) {
        return getTopStockProductsUseCase.execute(franchiseId);
    }
}
