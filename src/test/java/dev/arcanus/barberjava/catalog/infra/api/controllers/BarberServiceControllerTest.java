package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.application.usecases.CreateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebMvcTest(controllers = BarberServiceController.class)
class BarberServiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BarberServiceMapper serviceMapper;

    @MockitoBean
    private CreateBarberServiceUseCase createServiceUseCase;

    @Test
    @DisplayName("Deve criar um serviço da barbearia com sucesso")
    void shouldCreateBarberServiceWhenDataCorrect() throws Exception {
        var validBody = """
            {
              "name": "Corte Degradê + Barba",
              "price": 85.50,
              "description": "Combo completo com toalha quente e finalização com pomada premium.",
              "image_url": "http://www.barberjava.com/images/barba",
              "durationInMinutes": 60
            }
            """;

        BarberService entity = new BarberService(
                1L, // ID gerado simulado
                "Corte Degradê + Barba",
                new PriceVO(new BigDecimal("85.50")),
                "Combo completo com toalha quente e finalização com pomada premium.",
                "http://www.barberjava.com/images/barba",
                Duration.ofMinutes(60) // Convertendo o Long do DTO para Duration do domínio
        );

        CreateBarberServiceInput input = new CreateBarberServiceInput(
                "Corte Degradê + Barba",
                new BigDecimal("85.50"),
                "Combo completo com toalha quente e finalização com pomada premium.",
                "http://www.barberjava.com/images/barba",
                60L
        );

        when(createServiceUseCase.execute(any())).thenReturn(entity);
        when(serviceMapper.dtoToCommand(any())).thenReturn(input);
        when(serviceMapper.entityToResponse(entity)).thenReturn(
                new BarberServiceResponseDto(
                        1L,
                        "Corte Degradê + Barba",
                        new BigDecimal("85.50"),
                        "Combo completo com toalha quente e finalização com pomada premium.",
                        "http://www.barberjava.com/images/barba",
                        60L
                )
        );


        mockMvc.perform(post("/api/v1/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.status").value("success"));


    }
}