package dev.arcanus.barberjava.catalog.infra.mappers;

import java.math.BigDecimal;
import java.time.Duration;

import dev.arcanus.barberjava.catalog.application.commands.BarberServiceUpdateInput;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.catalog.infra.api.dtos.BarberServiceResponseDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.CreateBarberServiceDto;
import dev.arcanus.barberjava.catalog.infra.api.dtos.UpdateBarberServiceDto;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import org.springframework.stereotype.Component;

@Component
public class BarberServiceMapper {

    public BarberService modeltoEntity(BarberServiceModel model) {
        if (model == null) return null;

        // 1. Tratamento seguro da Duração
        Duration duration = model.getDuration() != null
                ? Duration.ofMinutes(model.getDuration())
                : null;

        // 2. Tratamento seguro do Preço (Objeto de Valor)
        // Se o preço for nulo no banco, podemos passar null ou um valor padrão para o VO
        PriceVO priceVO = model.getPrice() != null
                ? new PriceVO(model.getPrice())
                : null;

        // 3. Criação da Entidade de Domínio
        // O domínio deve ser capaz de lidar com ID nulo (se for uma entidade nova vinda da infra)
        return new BarberService(
                model.getId(),
                model.getName(),
                priceVO,
                model.getDescription(),
                model.getImage_url(), // Verifique se o getter não deveria ser getImageUrl()
                duration
        );
    }

    public BarberServiceModel entityToModel(BarberService entity) {
        if (entity == null) return null;

        // Converte os VOs e tipos de tempo
        Long durationMinutes = entity.getDuration() != null ? entity.getDuration().toMinutes() : null;
        BigDecimal priceValue = entity.getPrice().value() != null ? entity.getPrice().value() : null;

        System.out.println("########"+priceValue);

        // Se entity.getId() for null, o model terá ID null -> JPA fará INSERT
        // Se entity.getId() tiver valor, o model terá ID -> JPA fará UPDATE
        return new BarberServiceModel(
                entity.getId(),
                entity.getName(),
                priceValue,
                entity.getDescription(),
                entity.getImage(),
                durationMinutes
        );
    }

    public CreateBarberServiceInput dtoToCreateCommand(CreateBarberServiceDto dto) {
        return new CreateBarberServiceInput(
                dto.name(),
                dto.price(),
                dto.description(),
                dto.image_url(),
                dto.durationInMinutes()
        );
    }

    public BarberServiceUpdateInput dtoToUpdateCommand(UpdateBarberServiceDto dto) {
        return new BarberServiceUpdateInput(
                dto.id(),
                dto.name(),
                dto.price(),
                dto.description(),
                dto.image_url(),
                dto.durationInMinutes()
        );
    }


    public BarberServiceResponseDto entityToResponse(BarberService entity) {
        if (entity == null) return null;

        // Converte os VOs e tipos de tempo
        Long durationMinutes = entity.getDuration() != null ? entity.getDuration().toMinutes() : null;
        BigDecimal priceValue = entity.getPrice().value() != null ? entity.getPrice().value() : null;

        return new BarberServiceResponseDto(
                entity.getId(),
                entity.getName(),
                priceValue,
                entity.getDescription(),
                entity.getImage(),
                durationMinutes
        );
    }

    public BarberService createCommandToEntity(CreateBarberServiceInput input) {
        if (input == null) return null;
        PriceVO price = input.price() != null ? new PriceVO(input.price()) : null;
        Duration duration = input.durationInMinutes() != null ? Duration.ofMinutes(input.durationInMinutes()) : null;
        return new BarberService(
                input.name(),
                price,
                input.description(),
                input.imageUrl(),
                duration
        );
    }

}

