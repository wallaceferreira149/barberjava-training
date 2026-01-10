package dev.arcanus.barberjava.catalog.infra.persistence.repositories;

import dev.arcanus.barberjava.catalog.domain.entities.Barber;
import dev.arcanus.barberjava.catalog.domain.respositories.BarberRepository;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberMapper;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BarberRepositoryAdapter implements BarberRepository {

    private final BarberJpaRespository jpaRespository;
    private final BarberMapper mapper;

    public BarberRepositoryAdapter(BarberJpaRespository jpaRespository, BarberMapper mapper) {
        this.jpaRespository = jpaRespository;
        this.mapper = mapper;
    }


    @Override
    public Barber save(Barber barber) {
        BarberModel model = mapper.entityToModel(barber);
        return mapper.jpaRespository.save();
    }

    @Override
    public List<Barber> findAll() {
        return List.of();
    }

    @Override
    public Optional<Barber> findById(Long barberId) {
        return Optional.empty();
    }

    @Override
    public Optional<Barber> findByName(String name) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long barberId) {
        return false;
    }

    @Override
    public void deleteById(Long barberId) {

    }
}
