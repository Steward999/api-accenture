package com.accenture.franchise.application.usecase;

import com.accenture.franchise.application.dto.request.CreateProductRequest;
import com.accenture.franchise.application.usecase.product.AddProductToBranchUseCase;
import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.port.BranchRepository;
import com.accenture.franchise.domain.port.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AddProductToBranchUseCaseTest {

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private ProductRepository productRepository;

    private AddProductToBranchUseCase useCase;

    private final UUID branchId = UUID.randomUUID();
    private final UUID franchiseId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        useCase = new AddProductToBranchUseCase(branchRepository, productRepository);
    }

    @Test
    void execute_shouldAddProductWhenBranchExistsAndNameIsUnique() {
        Branch branch = Branch.reconstitute(branchId, "Sucursal", franchiseId);
        CreateProductRequest request = new CreateProductRequest("Producto A", 50);

        when(branchRepository.findById(branchId)).thenReturn(Mono.just(branch));
        when(productRepository.existsByNameAndBranchId("Producto A", branchId)).thenReturn(Mono.just(false));
        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(useCase.execute(branchId, request))
                .assertNext(product -> {
                    assertThat(product.getName()).isEqualTo("Producto A");
                    assertThat(product.getStock()).isEqualTo(50);
                    assertThat(product.getBranchId()).isEqualTo(branchId);
                })
                .verifyComplete();
    }

    @Test
    void execute_shouldReturnErrorWhenBranchDoesNotExist() {
        CreateProductRequest request = new CreateProductRequest("Producto A", 50);

        when(branchRepository.findById(branchId)).thenReturn(Mono.empty());

        StepVerifier.create(useCase.execute(branchId, request))
                .expectError(BranchNotFoundException.class)
                .verify();
    }

    @Test
    void execute_shouldReturnErrorWhenProductNameAlreadyExistsInBranch() {
        Branch branch = Branch.reconstitute(branchId, "Sucursal", franchiseId);
        CreateProductRequest request = new CreateProductRequest("Duplicado", 50);

        when(branchRepository.findById(branchId)).thenReturn(Mono.just(branch));
        when(productRepository.existsByNameAndBranchId("Duplicado", branchId)).thenReturn(Mono.just(true));

        StepVerifier.create(useCase.execute(branchId, request))
                .expectError(DuplicateNameException.class)
                .verify();
    }
}
