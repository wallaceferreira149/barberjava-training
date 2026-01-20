package dev.arcanus.barberjava.catalog.application.usecases.barberservice;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.application.commands.CreateBarberServiceInput;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import org.springframework.transaction.annotation.Transactional;

@UseCase
public class CreateBarberServiceUseCase {

    private final BarberServiceRepositoryAdapter repository;

    public CreateBarberServiceUseCase(BarberServiceRepositoryAdapter repository) {
        this.repository = repository;
    }

    @Transactional
    public BarberService execute(CreateBarberServiceInput input) {
        return repository.save(input.toEntity());
    }
}
