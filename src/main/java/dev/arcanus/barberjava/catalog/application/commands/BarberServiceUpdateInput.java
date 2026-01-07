package dev.arcanus.barberjava.catalog.application.commands;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;

import java.math.BigDecimal;
import java.time.Duration;

public record BarberServiceUpdateInput(
        Long id,
        String name,
        BigDecimal price,
        String description,
        String imageUrl,
        Long durationInMinutes
) {
}
