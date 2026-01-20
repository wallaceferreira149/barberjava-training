package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.commands.BarberServiceUpdateInput;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.application.usecases.barberservice.CreateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.barberservice.DeleteBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.barberservice.ListAllBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.barberservice.UpdateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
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

    @MockitoBean
    private ListAllBarberServiceUseCase listAllUseCase;

    @MockitoBean
    private UpdateBarberServiceUseCase updateServiceUseCase;

    @MockitoBean
    private DeleteBarberServiceUseCase deleteUseCase;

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
        when(serviceMapper.dtoToCreateCommand(any())).thenReturn(input);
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
                .andExpect(jsonPath("$.id").value(1));

    }

    @Test
    @DisplayName("Deve retornar todos serviços da barbearia com sucesso")
    void shouldReturnAllBarberServicesSuccessfully() throws Exception{
        when(listAllUseCase.execute()).thenReturn(
                List.of(
                        new BarberService(
                                1L,
                                "Corte Degradê + Barba",
                                new PriceVO(new BigDecimal("85.50")),
                                "Combo completo com toalha quente e finalização com pomada premium.",
                                "http://www.barberjava.com/images/barba",
                                Duration.ofMinutes(60)
                        ),
                        new BarberService(
                                2L,
                                "Corte Simples",
                                new PriceVO(new BigDecimal("40.00")),
                                "Corte rápido e estiloso.",
                                "http://www.barberjava.com/images/corte-simples",
                                Duration.ofMinutes(30)
                        )
                )
        );

        mockMvc.perform(get("/api/v1/services")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }

    @Test
    @DisplayName("Deve atualizar um serviço da barbearia com sucesso")
    void shouldUpdateBarberServiceWhenDataCorrect() throws Exception {
        var validBody = """
            {
              "id": 1,
              "name": "Corte Degradê + Barba Atualizado",
              "price": 90.00,
              "description": "Combo completo atualizado com toalha quente e finalização com pomada premium.",
              "image_url": "http://www.barberjava.com/images/barba-atualizado",
              "durationInMinutes": 70
            }
            """;

        BarberService updatedEntity = new BarberService(
                1L,
                "Corte Degradê + Barba Atualizado",
                new PriceVO(new BigDecimal("90.00")),
                "Combo completo atualizado com toalha quente e finalização com pomada premium.",
                "http://www.barberjava.com/images/barba-atualizado",
                Duration.ofMinutes(70)
        );

        var updateInput = new BarberServiceUpdateInput(
                1L,
                "Corte Degradê + Barba Atualizado",
                new BigDecimal("90.00"),
                "Combo completo atualizado com toalha quente e finalização com pomada premium.",
                "http://www.barberjava.com/images/barba-atualizado",
                70L
        );

        when(serviceMapper.dtoToUpdateCommand(any())).thenReturn(
                updateInput
        );

        when(updateServiceUseCase.execute(updateInput, 1L)).thenReturn(
                updatedEntity
        );

        when(serviceMapper.entityToResponse(updatedEntity)).thenReturn(
                new BarberServiceResponseDto(
                        1L,
                        "Corte Degradê + Barba Atualizado",
                        new BigDecimal("90.00"),
                        "Combo completo atualizado com toalha quente e finalização com pomada premium.",
                        "http://www.barberjava.com/images/barba-atualizado",
                        70L
                )
        );

        mockMvc.perform(put("/api/v1/services/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Corte Degradê + Barba Atualizado"));
    }

    @Test
    @DisplayName("Deve retornar erro ao atualizar serviço com ID inexistente")
    void shouldReturnErrorWhenUpdatingNonExistentService() throws Exception {
        var validBody = """
            {
              "id": 999,
              "name": "Serviço Inexistente",
              "price": 100.00,
              "description": "Descrição do serviço inexistente.",
              "image_url": "http://www.barberjava.com/images/servico-inexistente",
              "durationInMinutes": 50
            }
            """;

        var updateInput = new BarberServiceUpdateInput(
                999L,
                "Serviço Inexistente",
                new BigDecimal("100.00"),
                "Descrição do serviço inexistente.",
                "http://www.barberjava.com/images/servico-inexistente",
                50L
        );

        when(serviceMapper.dtoToUpdateCommand(any())).thenReturn(
                updateInput
        );

        when(updateServiceUseCase.execute(updateInput, 999L))
                .thenThrow(new BarberNotFoundException("Serviço de barbearia não encontrado"));

        mockMvc.perform(put("/api/v1/services/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validBody))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Recurso não encontrado"))
                .andExpect(jsonPath("$.detail").value("Serviço de barbearia não encontrado"));
    }

    @Test
    @DisplayName("Deve deletar um serviço da barbearia com sucesso")
    void shouldDeleteBarberServiceSuccessfully() throws Exception {

        // Cenário
        Long clientId = 1L;

        // Configuramos o mock para não fazer nada (comportamento padrão de void)
        doNothing().when(deleteUseCase).execute(clientId);

        // Execução e Verificação
        mockMvc.perform(delete("/api/v1/services/{id}", clientId))
                .andExpect(status().isNoContent());

        // Verificamos se o use case foi realmente chamado uma vez
        verify(deleteUseCase).execute(clientId);
    }

    @Test
    @DisplayName("Deve retornar erro ao deletar serviço com ID inexistente")
    void shouldReturnErrorWhenDeletingNonExistentService() throws Exception {
        Long nonExistentServiceId = 999L;
        doThrow(new BarberNotFoundException("Serviço não econtrado"))
                .when(deleteUseCase).execute(nonExistentServiceId);
        mockMvc.perform(delete("/api/v1/services/{id}", nonExistentServiceId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Recurso não encontrado"))
                .andExpect(jsonPath("$.detail").value("Serviço não econtrado"));
    }
}