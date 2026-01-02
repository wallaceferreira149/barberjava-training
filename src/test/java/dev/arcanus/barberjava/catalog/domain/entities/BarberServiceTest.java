package dev.arcanus.barberjava.catalog.domain.entities;

import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class BarberServiceTest {

    @Test
    @DisplayName("Deve criar um Serviço com sucesso")
    void shouldCreateBarberServiceSucessfully() {
        BarberService service = new BarberService(
                "Barba",
                new PriceVO(new BigDecimal("30.00")),
                "Descrição do serviço",
                "https://exemplo.com/imagem.jpg",
                Duration.ofMinutes(30)
        );

        assertNotNull(service);
        assertEquals("Barba", service.getName());

    }

    @Test
    @DisplayName("Não deve criar um serviço sem nome")
    void shouldThrowErrorIfServiceDoesHaveNotName() {
        assertThrows(BarberIllegalArgumentException.class, () -> {
           BarberService service = new BarberService(
                   null,
                   new PriceVO(new BigDecimal("30.00")),
                   "Descrição do serviço",
                   "https://exemplo.com/imagem.jpg",
                   Duration.ofMinutes(30)
           );
        });
        assertThrows(BarberIllegalArgumentException.class, () -> {
            BarberService service = new BarberService(
                    "",
                    new PriceVO(new BigDecimal("30.00")),
                    "Descrição do serviço",
                    "https://exemplo.com/imagem.jpg",
                    Duration.ofMinutes(30)
            );
        });
    }

}