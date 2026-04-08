package com.accenture.franchise.application.usecase;

import com.accenture.franchise.application.dto.request.CreateFranchiseRequest;
import com.accenture.franchise.application.usecase.franchise.CreateFranchiseUseCase;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.port.FranchiseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateFranchiseUseCaseTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    private CreateFranchiseUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new CreateFranchiseUseCase(franchiseRepository);
    }

    @Test
    void execute_shouldCreateFranchiseWhenNameIsUnique() {
        CreateFranchiseRequest request = new CreateFranchiseRequest("Nueva Franquicia");

        when(franchiseRepository.existsByName("Nueva Franquicia")).thenReturn(Mono.just(false));
        when(franchiseRepository.save(any(Franchise.class)))
                .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(useCase.execute(request))
                .assertNext(franchise -> {
                    assertThat(franchise.getName()).isEqualTo("Nueva Franquicia");
                    assertThat(franchise.getId()).isNotNull();
                })
                .verifyComplete();
    }

    @Test
    void execute_shouldReturnErrorWhenNameAlreadyExists() {
        CreateFranchiseRequest request = new CreateFranchiseRequest("Duplicada");

        when(franchiseRepository.existsByName("Duplicada")).thenReturn(Mono.just(true));

        StepVerifier.create(useCase.execute(request))
                .expectError(DuplicateNameException.class)
                .verify();
    }

    @Test
    void execute_shouldReturnErrorOnRepositoryFailure() {
        CreateFranchiseRequest request = new CreateFranchiseRequest("Franquicia");

        when(franchiseRepository.existsByName("Franquicia")).thenReturn(Mono.just(false));
        when(franchiseRepository.save(any())).thenReturn(Mono.error(new RuntimeException("DB error")));

        StepVerifier.create(useCase.execute(request))
                .expectError(RuntimeException.class)
                .verify();
    }
}
