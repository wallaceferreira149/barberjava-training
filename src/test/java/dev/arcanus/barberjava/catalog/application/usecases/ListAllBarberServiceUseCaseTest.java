package dev.arcanus.barberjava.catalog.application.usecases;

import dev.arcanus.barberjava.catalog.application.usecases.barberservice.ListAllBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListAllBarberServiceUseCaseTest {

    @Mock
    private BarberServiceRepositoryAdapter repository;

    @InjectMocks
    private ListAllBarberServiceUseCase useCase;

    @Test
    @DisplayName("Deve listar todos os serviços disponíveis")
    void shouldListAllBarberServices() {

        List<BarberService> expectedServices = List.of(
                new BarberService(1L, "Corte de Cabelo", new PriceVO(new BigDecimal(60)),"Corte de cabelo no padrão", null, Duration.ofMinutes(25)),
                new BarberService(2L, "Corte de Cabelo", new PriceVO(new BigDecimal(60)),"Corte de cabelo na régua", null, Duration.ofMinutes(50))
        );

        when(repository.findAll()).thenReturn(expectedServices);

        when(useCase.execute()).thenReturn(expectedServices);

        assertEquals(2, useCase.execute().size());
        assertEquals(expectedServices, useCase.execute());
        assertEquals("Corte de Cabelo", useCase.execute().get(0).getName());
    }

    @Test
    @DisplayName("Deve retornar uma lista vazia quando não houver serviços disponíveis")
    void shouldReturnEmptyListWhenNoServicesAvailable() {
        when(repository.findAll()).thenReturn(List.of());

        when(useCase.execute()).thenReturn(List.of());

        assertTrue(useCase.execute().isEmpty());
    }
}