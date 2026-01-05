package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.usecases.CreateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.CreateBarberServiceDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.shared.infra.models.http.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v${api.version}/services")
public class BarberServiceController {

    private final BarberServiceMapper serviceMapper;
    private final CreateBarberServiceUseCase createUseCase;

    public BarberServiceController(
            BarberServiceMapper serviceMapper,
            CreateBarberServiceUseCase createUseCase
    ) {
        this.serviceMapper = serviceMapper;
        this.createUseCase = createUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BarberServiceResponseDto>> create(
            @RequestBody @Valid CreateBarberServiceDto createServiceDto) {

        BarberService serviceCreated = createUseCase.execute(serviceMapper.dtoToCommand(createServiceDto));

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(serviceCreated.getId())
                .toUri();

        BarberServiceResponseDto data = serviceMapper.entityToResponse(serviceCreated);

        return ResponseEntity
                .created(uri)
                .body(ApiResponse
                        .success(
                                "Serviço criado com sucesso",
                                data,
                                uri
                        ));

    }
}
