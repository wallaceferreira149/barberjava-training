package dev.arcanus.barberjava.catalog.domain.respositories;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;

import java.util.List;
import java.util.Optional;

public interface BarberServiceRepository {

    BarberService save(BarberService service);
    List<BarberService> findAll();
    void delete(Long serviceId);
    Boolean isExist(Long serviceId);
    Optional<BarberService> findById(Long serviceId);
}
