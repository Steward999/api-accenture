package com.accenture.franchise.application.dto.response;

import java.util.UUID;

public record BranchResponse(UUID id, String name, UUID franchiseId) {}
