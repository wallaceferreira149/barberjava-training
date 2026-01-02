package dev.arcanus.barberjava.catalog.infra.persistence.repositories;

import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface BarberServiceJpaRepository extends JpaRepository<BarberServiceModel, Long> {
}
