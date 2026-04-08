package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BranchTest {

    private final UUID franchiseId = UUID.randomUUID();

    @Test
    void create_shouldSetFieldsAndGenerateId() {
        Branch branch = Branch.create("Sucursal Norte", franchiseId);

        assertThat(branch.getName()).isEqualTo("Sucursal Norte");
        assertThat(branch.getFranchiseId()).isEqualTo(franchiseId);
        assertThat(branch.getId()).isNotNull();
    }

    @Test
    void create_shouldTrimName() {
        Branch branch = Branch.create("  Sucursal Norte  ", franchiseId);

        assertThat(branch.getName()).isEqualTo("Sucursal Norte");
    }

    @Test
    void create_shouldThrowWhenNameIsNull() {
        assertThatThrownBy(() -> Branch.create(null, franchiseId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenNameIsBlank() {
        assertThatThrownBy(() -> Branch.create("", franchiseId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenNameExceeds100Chars() {
        assertThatThrownBy(() -> Branch.create("a".repeat(101), franchiseId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenFranchiseIdIsNull() {
        assertThatThrownBy(() -> Branch.create("Sucursal", null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void updateName_shouldChangeName() {
        Branch branch = Branch.create("Original", franchiseId);
        branch.updateName("Actualizada");

        assertThat(branch.getName()).isEqualTo("Actualizada");
    }
}
