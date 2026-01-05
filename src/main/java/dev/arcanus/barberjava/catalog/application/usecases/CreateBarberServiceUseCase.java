package dev.arcanus.barberjava.catalog.application.usecases;

import dev.arcanus.barberjava.catalog.application.mappers.BarberServiceMapperApp;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import jakarta.transaction.Transactional;

@UseCase
public class CreateBarberServiceUseCase {

    private final BarberServiceRepositoryAdapter repository;
    private final BarberServiceMapper mapper;

    public CreateBarberServiceUseCase(BarberServiceRepositoryAdapter repository, BarberServiceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public BarberService execute(CreateBarberServiceInput input) {
        return repository.save(mapper.createCommandToEntity(input));
    }
}
