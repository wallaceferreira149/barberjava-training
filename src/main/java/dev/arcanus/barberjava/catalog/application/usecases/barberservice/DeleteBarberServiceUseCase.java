package dev.arcanus.barberjava.catalog.application.usecases.barberservice;

import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
import org.springframework.transaction.annotation.Transactional;

@UseCase
public class DeleteBarberServiceUseCase {

    private final BarberServiceRepositoryAdapter repository;

    public DeleteBarberServiceUseCase(BarberServiceRepositoryAdapter repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(Long id) {
        if (!repository.isExist(id)) {
            throw new BarberNotFoundException("Serviço não econtrado");
        }
        repository.delete(id);
    }

}
