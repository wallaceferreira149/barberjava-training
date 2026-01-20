package dev.arcanus.barberjava.catalog.application.usecases.barber;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberInput;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberRepositoryAdapter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateBarberUseCaseTest {

    @Mock
    private BarberRepositoryAdapter repository;

    @InjectMocks
    private CreateBarberUseCase createBarberUseCase;

    private BarberService createBarberService(Long id, String name) {
        return new BarberService(
                id,
                name,
                new PriceVO(new BigDecimal(50.0)),
                "Corte de cabelo masculino",
                "http://example.com/image.jpg",
                Duration.ofMinutes(30)
        );
    }

    private CreateBarberServiceInput createBarberServiceInput(String name) {
        return new CreateBarberServiceInput(
                name,
                new BigDecimal(50.0),
                "Corte de cabelo masculino",
                "http://example.com/image.jpg",
                30L
        );
    }

    @Test
    @DisplayName("Deve criar um barbeiro com sucesso quando dados ok")
    void shouldCreateBarberWhenDataCorrect() {
        CreateBarberInput input = new CreateBarberInput(
                "João",
                "(11) 91234-5678",
                List.of(
                        createBarberServiceInput("Corte de cabelo"),
                        createBarberServiceInput("Barba grossa"))
        );

        Barber barberInput = new Barber("João", "(11) 91234-5678", null);
        barberInput.addService(createBarberService(1L, "Corte de cabelo"));
        barberInput.addService(createBarberService(2L, "Barba grossa"));

        Barber barberSaved = new Barber(1L, "João", "(11) 91234-5678", null);
        barberSaved.addService(createBarberService(1L, "Corte de cabelo"));
        barberSaved.addService(createBarberService(2L, "Barba grossa"));


        when(repository.save(any(Barber.class))).thenReturn(barberSaved);

        Barber barber = createBarberUseCase.execute(input);

        //assertNotNull(barberSaved);
        assertEquals(1L, barber.getId());
        assertEquals(input.name(), barber.getName());
        assertEquals(input.services().getFirst(), barber.getServices().getFirst());
    }
}