package com.accenture.franchise.presentation.controller;

import com.accenture.franchise.application.dto.request.CreateBranchRequest;
import com.accenture.franchise.application.dto.request.UpdateNameRequest;
import com.accenture.franchise.application.dto.response.BranchResponse;
import com.accenture.franchise.application.usecase.branch.AddBranchToFranchiseUseCase;
import com.accenture.franchise.application.usecase.branch.UpdateBranchNameUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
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
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Validated
public class BranchController {

    private final AddBranchToFranchiseUseCase addBranchToFranchiseUseCase;
    private final UpdateBranchNameUseCase updateBranchNameUseCase;

    /** Criterio 3: Agregar sucursal a una franquicia. */
    @PostMapping("/franchises/{franchiseId}/branches")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<BranchResponse> addBranch(
            @PathVariable UUID franchiseId,
            @Valid @RequestBody CreateBranchRequest request) {
        return addBranchToFranchiseUseCase.execute(franchiseId, request)
                .map(b -> new BranchResponse(b.getId(), b.getName(), b.getFranchiseId()));
    }

    /** Plus: Actualizar nombre de sucursal. */
    @PatchMapping("/branches/{branchId}/name")
    public Mono<BranchResponse> updateName(
            @PathVariable UUID branchId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateBranchNameUseCase.execute(branchId, request)
                .map(b -> new BranchResponse(b.getId(), b.getName(), b.getFranchiseId()));
    }
}
