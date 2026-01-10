package dev.arcanus.barberjava.catalog.domain.respositories;

import dev.arcanus.barberjava.catalog.domain.entities.Barber;

import java.util.List;
import java.util.Optional;

public interface BarberRepository {

    Barber save(Barber barber);
    List<Barber> findAll();
    Optional<Barber> findById(Long barberId);
    Optional<Barber> findByName(String name);
    boolean existsById(Long barberId);
    void deleteById(Long barberId);
}
