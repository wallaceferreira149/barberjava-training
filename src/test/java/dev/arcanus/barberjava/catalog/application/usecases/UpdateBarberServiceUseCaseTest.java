package dev.arcanus.barberjava.catalog.application.usecases;

import dev.arcanus.barberjava.catalog.application.commands.BarberServiceUpdateInput;
import dev.arcanus.barberjava.catalog.application.usecases.barberservice.UpdateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateBarberServiceUseCaseTest {

    @Mock
    private BarberServiceRepositoryAdapter repository;

    @InjectMocks
    private UpdateBarberServiceUseCase useCase;

    @Test
    @DisplayName("Deve atualizar um serviço da barbearia com sucesso")
    void shouldUpdateBarberServiceWhenDataCorrect() {
        BarberServiceUpdateInput input = new BarberServiceUpdateInput(
                1L,
                "Corte Clássico Atualizado",
                new BigDecimal(70.00),
                "Descrição atualizada do corte clássico.",
                "http://www.barberjava.com/images/corte_classico_atualizado",
                40L
        );
        BarberService service = new BarberService(
                1L,
                "Corte Clássico",
                new PriceVO(new BigDecimal(70.00)),
                "Descrição do corte clássico.",
                "http://www.barberjava.com/images/corte_classico",
                Duration.ofMinutes(40)
        );
        BarberService updatedService = new BarberService(
                1L,
                "Corte Clássico Atualizado",
                new PriceVO(new BigDecimal(70.00)),
                "Descrição atualizada do corte clássico.",
                "http://www.barberjava.com/images/corte_classico_atualizado",
                Duration.ofMinutes(40)
        );
        when(repository.findById(1L)).thenReturn(
                Optional.of(service)
        );
        when(repository.save(any())).thenReturn(updatedService);
        when(useCase.execute(input, 1L)).thenReturn(updatedService);

        assertEquals(input.id(), useCase.execute(input, 1L).getId());
        assertEquals(input.name(), useCase.execute(input, 1L).getName());
    }

    @Test
    @DisplayName("Deve lançar exceção quando o serviço da barbearia não for encontrado")
    void shouldThrowExceptionWhenBarberServiceNotFound() {
        assertThrows(BarberNotFoundException.class, () -> {
            BarberServiceUpdateInput input = new BarberServiceUpdateInput(
                    99L,
                    "Corte Inexistente",
                    new BigDecimal(80.00),
                    "Descrição do corte inexistente.",
                    "http://www.barberjava.com/images/corte_inexistente",
                    50L
            );
            when(repository.findById(99L)).thenReturn(Optional.empty());
            useCase.execute(input, 99L);
        });
    }
}