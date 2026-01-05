package dev.arcanus.barberjava.catalog.application.mappers;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class BarberServiceMapperApp {

    public BarberService createCommandToEntity(CreateBarberServiceInput input) {
        if (input == null) return null;
        PriceVO price = input.price() != null ? new PriceVO(input.price()) : null;
        Duration duration = input.durationInMinutes() != null ? Duration.ofMinutes(input.durationInMinutes()) : null;
        return new BarberService(
          input.name(),
          null,
          input.description(),
          input.image_url(),
          duration
        );
    }
}
