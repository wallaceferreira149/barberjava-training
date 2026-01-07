package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.usecases.CreateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.DeleteBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.ListAllBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.application.usecases.UpdateBarberServiceUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.CreateBarberServiceDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.UpdateBarberServiceDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.shared.infra.models.http.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.w3c.dom.stylesheets.LinkStyle;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v${api.version}/services")
public class BarberServiceController {

    private final BarberServiceMapper serviceMapper;
    private final CreateBarberServiceUseCase createUseCase;
    private final ListAllBarberServiceUseCase listAllUseCase;
    private final UpdateBarberServiceUseCase updateUseCase;
    private final DeleteBarberServiceUseCase deleteUseCase;

    public BarberServiceController(
            BarberServiceMapper serviceMapper,
            CreateBarberServiceUseCase createUseCase,
            ListAllBarberServiceUseCase listAllUseCase,
            UpdateBarberServiceUseCase updateUseCase,
            DeleteBarberServiceUseCase deleteUseCase
    ) {
        this.serviceMapper = serviceMapper;
        this.createUseCase = createUseCase;
        this.listAllUseCase = listAllUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
    }

    @PostMapping
    public ResponseEntity<BarberServiceResponseDto> create(
            @RequestBody @Valid CreateBarberServiceDto createServiceDto) {

        BarberService serviceCreated = createUseCase.execute(serviceMapper.dtoToCreateCommand(createServiceDto));

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(serviceCreated.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(serviceMapper.entityToResponse(serviceCreated));

    }

    @GetMapping
    public ResponseEntity<List<BarberServiceResponseDto>> listAll() {
        List<BarberService> services = listAllUseCase.execute();
        List<BarberServiceResponseDto> listServicesResponseDto = services.stream()
                .map(serviceMapper::entityToResponse)
                .toList();
        return ResponseEntity.ok(listServicesResponseDto);
    }

    @PutMapping("/{id}")
            public ResponseEntity<BarberServiceResponseDto> update(
            @PathVariable Long id,
            @RequestBody @Valid UpdateBarberServiceDto updateServiceDto) {

        BarberService serviceUpdated = updateUseCase.execute(
                serviceMapper.dtoToUpdateCommand(updateServiceDto),
                id
        );

        return ResponseEntity.ok(serviceMapper.entityToResponse(serviceUpdated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        deleteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
    

}
