package dev.arcanus.barberjava.catalog.infra.api.dtos;

import java.util.List;

public record BarberResponseDto(
        Long id,
        String name,
        String phone,
        List<BarberServiceResponseDto> services
) {
}
