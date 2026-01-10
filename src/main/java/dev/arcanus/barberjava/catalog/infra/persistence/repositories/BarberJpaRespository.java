package dev.arcanus.barberjava.catalog.infra.persistence.repositories;

import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public interface BarberJpaRespository extends JpaRepository<BarberModel, Long> {
    Optional<BarberModel> findByName(String name);
}
