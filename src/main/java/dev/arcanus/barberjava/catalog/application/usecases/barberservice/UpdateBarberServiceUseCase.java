package dev.arcanus.barberjava.catalog.application.usecases.barberservice;

import dev.arcanus.barberjava.catalog.application.commands.BarberServiceUpdateInput;
import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.infra.persistence.repositories.BarberServiceRepositoryAdapter;
import dev.arcanus.barberjava.shared.application.config.annotations.UseCase;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
import org.springframework.transaction.annotation.Transactional;

@UseCase
public class UpdateBarberServiceUseCase {

    private final BarberServiceRepositoryAdapter repository;

    public UpdateBarberServiceUseCase(BarberServiceRepositoryAdapter repository) {
        this.repository = repository;
    }

    @Transactional
    public BarberService execute(BarberServiceUpdateInput input, Long id) {
        BarberService service = repository.findById(id)
                        .orElseThrow(() -> new BarberNotFoundException("Serviço de barbearia não encontrado"));

        return repository.save(service.update(
                input.name(),
                input.price(),
                input.description(),
                input.imageUrl(),
                input.durationInMinutes()
        ));
    }
}
