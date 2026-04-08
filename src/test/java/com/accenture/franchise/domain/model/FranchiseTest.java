package com.accenture.franchise.domain.model;

import com.accenture.franchise.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FranchiseTest {

    @Test
    void create_shouldSetNameAndGenerateId() {
        Franchise franchise = Franchise.create("Mi Franquicia");

        assertThat(franchise.getName()).isEqualTo("Mi Franquicia");
        assertThat(franchise.getId()).isNotNull();
    }

    @Test
    void create_shouldTrimWhitespaceFromName() {
        Franchise franchise = Franchise.create("  Mi Franquicia  ");

        assertThat(franchise.getName()).isEqualTo("Mi Franquicia");
    }

    @Test
    void create_shouldThrowWhenNameIsNull() {
        assertThatThrownBy(() -> Franchise.create(null))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("vacío");
    }

    @Test
    void create_shouldThrowWhenNameIsBlank() {
        assertThatThrownBy(() -> Franchise.create("   "))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("vacío");
    }

    @Test
    void create_shouldThrowWhenNameExceeds100Chars() {
        String longName = "a".repeat(101);

        assertThatThrownBy(() -> Franchise.create(longName))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("100 caracteres");
    }

    @Test
    void create_shouldAcceptExactly100Chars() {
        String name = "a".repeat(100);
        Franchise franchise = Franchise.create(name);

        assertThat(franchise.getName()).hasSize(100);
    }

    @Test
    void updateName_shouldChangeName() {
        Franchise franchise = Franchise.create("Original");
        franchise.updateName("Nuevo Nombre");

        assertThat(franchise.getName()).isEqualTo("Nuevo Nombre");
    }

    @Test
    void updateName_shouldThrowWhenNewNameIsBlank() {
        Franchise franchise = Franchise.create("Original");

        assertThatThrownBy(() -> franchise.updateName(""))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void reconstitute_shouldPreserveIdAndName() {
        Franchise created = Franchise.create("Test");
        Franchise reconstituted = Franchise.reconstitute(created.getId(), created.getName());

        assertThat(reconstituted.getId()).isEqualTo(created.getId());
        assertThat(reconstituted.getName()).isEqualTo(created.getName());
    }
}
