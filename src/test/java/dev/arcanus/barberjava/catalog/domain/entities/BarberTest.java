package dev.arcanus.barberjava.catalog.domain.entities;

import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BarberTest {

        private BarberService createBarberService(Long id) {
            return new BarberService(
                    id,
                    "Corte de Cabelo",
                    new PriceVO(new BigDecimal(50.0)),
                    "Corte de cabelo masculino",
                    "http://example.com/image.jpg",
                    Duration.ofMinutes(30)
            );
        }

    @Test
    @DisplayName("Deve criar um barbeiro com dados válidos")
    void shouldCreateBarberWhenDataIsValid() {
        Barber barber = new Barber(1L, "João", "(11) 91234-5678", null);
        List<BarberService> services = List.of(createBarberService(1L), createBarberService(2L));

        barber.addService(services.get(0));
        barber.addService(services.get(1));

        assertEquals("João", barber.getName());
        assertEquals("11912345678", barber.getPhone());
        assertEquals(2, barber.getServices().size());
        assertEquals(services, barber.getServices());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar barbeiro com nome nulo ou vazio")
    void shouldThrowExceptionWhenNameIsNullOrEmpty() {
        assertThrows(BarberIllegalArgumentException.class,
                () -> new Barber("", "(11) 91234-5678", null));
        assertThrows(BarberIllegalArgumentException.class,
                () -> new Barber(null, "(11) 91234-5678", null));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar barbeiro com telefone nulo, vazio ou inválido")
    void shouldThrowExceptionWhenPhoneIsNullOrEmpty() {
        assertThrows(BarberIllegalArgumentException.class,
                () -> new Barber("João", "", null));
        assertThrows(BarberIllegalArgumentException.class,
                () -> new Barber("João", null, null));
        assertThrows(BarberIllegalArgumentException.class,
                () -> new Barber("João", "12345", null));
    }
}