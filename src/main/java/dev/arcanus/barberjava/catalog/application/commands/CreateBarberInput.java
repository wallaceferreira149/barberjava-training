package dev.arcanus.barberjava.catalog.application.commands;

import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public record CreateBarberInput(
        String name,
        String phone,
        List<CreateBarberServiceInput> services
) {
    public CreateBarberInput(String name, String phone, List<CreateBarberServiceInput> services) {
        this.name = name;
        this.phone = phone;
        this.services = services != null ? new ArrayList<>(services) : new ArrayList<>();
    }

    public Barber toEntity() {
        List<BarberService> services = new ArrayList<>();
        if (this.services != null) {
            services = this.services
                    .stream()
                    .map(service -> new BarberService(
                            service.name(),
                            new PriceVO(service.price()),
                            service.description(),
                            service.imageUrl(),
                            Duration.ofMinutes(service.durationInMinutes())
                    ))
                    .toList();
        }

        return new Barber(
          this.name,
          this.phone,
                services
        );
    }
}