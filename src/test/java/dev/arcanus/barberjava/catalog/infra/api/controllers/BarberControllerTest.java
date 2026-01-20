package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberInput;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.application.usecases.barber.CreateBarberUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberMapper;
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
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebMvcTest(controllers = BarberController.class)
class BarberControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BarberMapper mapper;

    @MockitoBean
    private CreateBarberUseCase createBarberUseCase;

    @Test
    @DisplayName("Deve criar um Barbeiro com sucesso se dados corretos")
    void shouldCreateBarberWhenDataIsCorrect() throws Exception {
        var validBody = """
                {
                   "name": "João da Silva",
                   "phone": "(11) 91234-5678",
                   "services": [
                     {
                       "name": "Corte de Cabelo",
                       "price": 50.00,
                       "description": "Corte masculino clássico com acabamento na navalha",
                       "imageUrl": "http://example.com/images/corte.jpg",
                       "duration": 30
                     },
                     {
                       "name": "Barba",
                       "price": 35.00,
                       "description": "Barba completa com toalha quente",
                       "imageUrl": "http://example.com/images/barba.jpg",
                       "duration": 20
                     }
                   ]
                 }
                """;

        BarberService corte = new BarberService(
                null, // ID nulo para nova criação
                "Corte de Cabelo",
                new PriceVO(new BigDecimal("50.00")),
                "Corte masculino clássico com acabamento na navalha",
                "http://example.com/images/corte.jpg",
                Duration.ofMinutes(30) // Representa o "PT30M" do JSON
        );

        BarberService barba = new BarberService(
                null,
                "Barba",
                new PriceVO(new BigDecimal("35.00")),
                "Barba completa com toalha quente",
                "http://example.com/images/barba.jpg",
                Duration.ofMinutes(20) // Representa o "PT20M" do JSON
        );

// 2. Instanciar o Barbeiro (Barber)
// Usando o construtor: Barber(name, phone, services)
        Barber barberCreated = new Barber(
                1L,
                "João da Silva",
                "(11) 91234-5678",
                new ArrayList<>() // Iniciamos com lista vazia para usar o addService
        );

// 3. Adicionar os serviços usando o comportamento de negócio (addService)
// Isso garante que suas validações de duplicidade sejam executadas
        barberCreated.addService(corte);
        barberCreated.addService(barba);

        // 1. Criar os inputs de serviço (Baseado no seu método toEntity)
        var service1 = new CreateBarberServiceInput(
                "Corte de Cabelo",
                new BigDecimal("50.00"),
                "Corte masculino clássico com acabamento na navalha",
                "http://example.com/images/corte.jpg",
                30L // durationInMinutes
        );

        var service2 = new CreateBarberServiceInput(
                "Barba",
                new BigDecimal("35.00"),
                "Barba completa com toalha quente",
                "http://example.com/images/barba.jpg",
                20L // durationInMinutes
        );

// 2. Criar o input principal
        CreateBarberInput input = new CreateBarberInput(
                "João da Silva",
                "(11) 91234-5678",
                List.of(service1, service2)
        );

        // 1. Instanciar os serviços do Response (incluindo IDs e duração em Long)
        var serviceResponse1 = new BarberServiceResponseDto(
                1L,
                "Corte de Cabelo",
                new BigDecimal("50.00"),
                "Corte masculino clássico com acabamento na navalha",
                "http://example.com/images/corte.jpg",
                30L // durationInMinutes como Long
        );

        var serviceResponse2 = new BarberServiceResponseDto(
                2L,
                "Barba",
                new BigDecimal("35.00"),
                "Barba completa com toalha quente",
                "http://example.com/images/barba.jpg",
                20L // durationInMinutes como Long
        );

// 2. Instanciar o Response principal do Barbeiro
        BarberResponseDto response = new BarberResponseDto(
                1L, // ID do Barbeiro
                "João da Silva",
                "11912345678",
                List.of(serviceResponse1, serviceResponse2)
        );


        when(mapper.dtoToCommand(any())).thenReturn(input);
        when(createBarberUseCase.execute(any())).thenReturn(barberCreated);
        when(mapper.entityToResponseDto(any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/barbers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(validBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("João da Silva"));
    }
}