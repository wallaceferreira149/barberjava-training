package dev.arcanus.barberjava.catalog.infra.mappers;

import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberModel;
import org.springframework.stereotype.Component;

@Component
public class BarberMapper {

    public BarberModel entityToModel(Barber entity) {
        if (entity == null) return null;

        return new BarberModel(
                entity.getName(),
                entity.getPhone(),
                null
        );
    }

    public Barber modelToEntity(BarberModel model) {
        if (model == null) return null;

        return new Barber(
                model.getId(),
                model.getName(),
                model.getPhone(),
                model.getServices()
        );
    }
}
