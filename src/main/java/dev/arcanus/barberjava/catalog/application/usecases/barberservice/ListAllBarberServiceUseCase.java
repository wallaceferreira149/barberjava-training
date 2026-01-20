package dev.arcanus.barberjava.catalog.application.usecases.barberservice;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@UseCase
public class ListAllBarberServiceUseCase {

    private final BarberServiceRepositoryAdapter repository;

    public ListAllBarberServiceUseCase(BarberServiceRepositoryAdapter repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<BarberService> execute() {
        return repository.findAll();
    }

}
