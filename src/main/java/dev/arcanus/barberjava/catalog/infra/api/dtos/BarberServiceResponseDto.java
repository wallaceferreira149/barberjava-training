package dev.arcanus.barberjava.catalog.infra.api.dtos;

import java.math.BigDecimal;

public record BarberServiceResponseDto(
        Long id,
        String name,
        BigDecimal price,
        String description,
        String image_url,
        Long durationInMinutes
) {}
