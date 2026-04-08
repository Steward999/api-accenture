package com.accenture.franchise.domain.model;

import java.util.UUID;

/**
 * Objeto de valor (Value Object) que representa el resultado
 * de la consulta: producto con mayor stock por sucursal.
 */
public record TopProduct(
        UUID branchId,
        String branchName,
        UUID productId,
        String productName,
        int stock
) {}
