package dev.arcanus.barberjava.catalog.infra.mappers;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberInput;
import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.CreateBarberRequestDto;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberModel;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class BarberMapper {

    private final BarberServiceMapper serviceMapper;

    public BarberMapper(BarberServiceMapper serviceMapper) {
        this.serviceMapper = serviceMapper;
    }

    public BarberModel entityToModel(Barber entity) {
        if (entity == null) return null;

        BarberModel model = new BarberModel();

        model.setName(entity.getName());
        model.setPhone(entity.getPhone());

        if (entity.getServices() != null) {
            List<BarberServiceModel> services = entity.getServices().stream()
                    .map(service -> {
                                BarberServiceModel serviceModel = serviceMapper.entityToModel(service);
                                serviceModel.setBarber(model);
                                return serviceModel;
                            }
                    )
                    .toList();
            model.setServices(services);
        }
        return model;
    }

    public Barber modelToEntity(BarberModel model) {
        if (model == null) return null;
        List<BarberService> services = model.getServices().stream()
                .map(service -> serviceMapper.modeltoEntity(service))
                .toList();
        return new Barber(
                model.getId(),
                model.getName(),
                model.getPhone(),
                services
        );
    }

    public CreateBarberInput dtoToCommand(CreateBarberRequestDto dto) {
        if (dto == null) return null;
        var services = dto.services()
                .stream()
                .map(serviceMapper::dtoToCreateCommand)
                .toList();
        return new CreateBarberInput(
                dto.name(),
                dto.phone(),
                services
        );
    }

    public BarberResponseDto entityToResponseDto(Barber entity) {
        if (entity == null) return null;

        List<BarberServiceResponseDto> services = entity.getServices()
                .stream()
                .map(service -> {
                    Long durationMinutes = service.getDuration() != null ? service.getDuration().toMinutes() : null;
                    BigDecimal priceValue = service.getPrice().value() != null ? service.getPrice().value() : null;
                    var serviceCreated = new BarberServiceResponseDto(
                            service.getId(),
                            service.getName(),
                            priceValue,
                            service.getDescription(),
                            service.getImage(),
                            durationMinutes
                    );
                    return serviceCreated;
                }).toList();

        return new BarberResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getPhone(),
                services
        );
    }
}
