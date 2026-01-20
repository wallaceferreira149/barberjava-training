package dev.arcanus.barberjava.catalog.infra.api.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CreateBarberRequestDto(
        @NotBlank
        String name,
        @NotBlank
        String phone,
        List<CreateBarberServiceDto> services
) {
}
