package com.accenture.franchise.application.dto.response;

import java.util.UUID;

public record TopProductResponse(
        UUID branchId,
        String branchName,
        UUID productId,
        String productName,
        int stock
) {}
