package dev.arcanus.barberjava.catalog.application.commands;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;

import java.math.BigDecimal;
import java.time.Duration;

public record CreateBarberServiceInput(
        String name,
        BigDecimal price,
        String description,
        String imageUrl,
        Long durationInMinutes
) {

    public BarberService toEntity() {
        return new BarberService(
                this.name,
                new PriceVO(this.price),
                this.description(),
                this.imageUrl(),
                Duration.ofMinutes(this.durationInMinutes)
        );
    }
}