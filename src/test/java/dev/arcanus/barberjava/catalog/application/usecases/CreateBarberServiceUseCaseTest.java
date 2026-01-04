package dev.arcanus.barberjava.catalog.application.usecases;

import dev.arcanus.barberjava.catalog.application.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.respositories.BarberServiceRepository;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateBarberServiceUseCaseTest {

    @Mock
    private BarberServiceRepositoryAdapter repository;

    @Mock
    private BarberServiceMapper applicationMapper;

    @InjectMocks
    private CreateBarberServiceUseCase usecase;

    @Test
    @DisplayName("Deve criar um Serviço da barbearia com sucesso")
    void shouldCreateBarberServiceWhenGivenValidData() {
        CreateBarberServiceInput input = new CreateBarberServiceInput(
                "Cabelo",
                new BigDecimal(30.00),
                "corte de cabelo na regua",
                "http://qualquerurl.com.br/cabelo",
                30L
        );
        BarberService entity = new BarberService(
                "Cabelo",
                new PriceVO(new BigDecimal(30)),
                "corte de cabelo na regua",
                "http://qualquerurl.com.br/cabelo",
                Duration.ofMinutes(30)
        );

        BarberService entitySaved = new BarberService(
                1L,
                "Cabelo",
                new PriceVO(new BigDecimal(30)),
                "corte de cabelo na regua",
                "http://qualquerurl.com.br/cabelo",
                Duration.ofMinutes(30)
        );

        when(applicationMapper.createCommandToEntity(input)).thenReturn(entity);

        when(repository.save(entity)).thenReturn(entitySaved);

        BarberService barberService = usecase.execute(input);

        assertNotNull(barberService);
        assertEquals(1L, barberService.getId());
        assertEquals("Cabelo", barberService.getName());
    }
}