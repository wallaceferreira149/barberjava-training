package dev.arcanus.barberjava.catalog.infra.api.controllers;

import dev.arcanus.barberjava.catalog.application.usecases.barber.CreateBarberUseCase;
import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.CreateBarberRequestDto;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v${api.version}/barbers")
public class BarberController {


    private final BarberMapper mapper;
    private final CreateBarberUseCase createBarberUseCase;

    public BarberController(
            BarberMapper mapper,
            CreateBarberUseCase createBarberUseCase
    ) {
        this.mapper = mapper;
        this.createBarberUseCase = createBarberUseCase;
    }

    @PostMapping
    public ResponseEntity<BarberResponseDto> create(@RequestBody @Valid CreateBarberRequestDto dto) {
        Barber barberCreated = createBarberUseCase.execute(mapper.dtoToCommand(dto));
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(barberCreated)
                .toUri();
        return ResponseEntity.created(uri).body(mapper.entityToResponseDto(barberCreated));
    }
}
