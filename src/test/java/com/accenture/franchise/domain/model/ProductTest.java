package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;
import com.accenture.franchise.domain.exception.InvalidStockException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductTest {

    private final UUID branchId = UUID.randomUUID();

    @Test
    void create_shouldSetAllFieldsAndGenerateId() {
        Product product = Product.create("Producto A", 100, branchId);

        assertThat(product.getName()).isEqualTo("Producto A");
        assertThat(product.getStock()).isEqualTo(100);
        assertThat(product.getBranchId()).isEqualTo(branchId);
        assertThat(product.getId()).isNotNull();
    }

    @Test
    void create_shouldAllowZeroStock() {
        Product product = Product.create("Producto A", 0, branchId);

        assertThat(product.getStock()).isZero();
    }

    @Test
    void create_shouldThrowWhenStockIsNegative() {
        assertThatThrownBy(() -> Product.create("Producto A", -1, branchId))
                .isInstanceOf(InvalidStockException.class)
                .hasMessageContaining("negativo");
    }

    @Test
    void create_shouldThrowWhenNameIsNull() {
        assertThatThrownBy(() -> Product.create(null, 10, branchId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenNameIsBlank() {
        assertThatThrownBy(() -> Product.create("  ", 10, branchId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenNameExceeds100Chars() {
        assertThatThrownBy(() -> Product.create("a".repeat(101), 10, branchId))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void create_shouldThrowWhenBranchIdIsNull() {
        assertThatThrownBy(() -> Product.create("Producto A", 10, null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void updateStock_shouldChangeStock() {
        Product product = Product.create("Producto A", 100, branchId);
        product.updateStock(250);

        assertThat(product.getStock()).isEqualTo(250);
    }

    @Test
    void updateStock_shouldThrowWhenNewStockIsNegative() {
        Product product = Product.create("Producto A", 100, branchId);

        assertThatThrownBy(() -> product.updateStock(-5))
                .isInstanceOf(InvalidStockException.class);
    }

    @Test
    void updateName_shouldChangeName() {
        Product product = Product.create("Original", 10, branchId);
        product.updateName("Actualizado");

        assertThat(product.getName()).isEqualTo("Actualizado");
    }

    @Test
    void create_shouldTrimName() {
        Product product = Product.create("  Producto A  ", 10, branchId);

        assertThat(product.getName()).isEqualTo("Producto A");
    }
}
