package dev.arcanus.barberjava.catalog.application.usecases;

import dev.arcanus.barberjava.catalog.application.usecases.barberservice.DeleteBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeleteBarberServiceUseCaseTest {

    @Mock
    private BarberServiceRepositoryAdapter repository;

    @InjectMocks
    private DeleteBarberServiceUseCase useCase;

    @Test
    @DisplayName("Deve deletar um serviço de barbeiro com sucesso")
    void shouldDeleteBarberServiceSuccessfully() {
        Long serviceId = 1L;

        // Configurar o mock para retornar true quando isExist for chamado
        when(repository.isExist(serviceId)).thenReturn(true);

        // Executar o caso de uso
        assertDoesNotThrow(() -> useCase.execute(serviceId));

        // Verificar se o método delete foi chamado com o ID correto
        verify(repository).delete(serviceId);
    }

    @Test
    @DisplayName("Deve lançar exeção quando o serviço de barbeiro não for encontrado")
    void shouldThrowExceptionWhenBarberServiceNotFound() {
        Long serviceId = 1L;

        when(repository.isExist(serviceId)).thenReturn(false);

        assertThrows(BarberNotFoundException.class, () -> useCase.execute(serviceId));
    }
}