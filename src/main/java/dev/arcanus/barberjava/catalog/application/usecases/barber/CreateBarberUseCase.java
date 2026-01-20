package dev.arcanus.barberjava.catalog.application.usecases.barber;

import dev.arcanus.barberjava.catalog.application.commands.CreateBarberInput;
import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import jakarta.transaction.Transactional;

@UseCase
public class CreateBarberUseCase {

    private BarberRepositoryAdapter repository;

    @Transactional
    public Barber execute(CreateBarberInput barberInput) {
        return repository.save(barberInput.toEntity());
    }
}
