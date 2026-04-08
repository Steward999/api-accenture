package com.accenture.franchise.application.dto.response;

import java.util.UUID;

public record ProductResponse(UUID id, String name, int stock, UUID branchId) {}
