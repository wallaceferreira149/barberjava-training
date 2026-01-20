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

        return mapper.modelToEntity(jpaRespository.save(model));
    }

    @Override
    public List<Barber> findAll() {
        return jpaRespository
                .findAll()
                .stream()
                .map(barber -> mapper.modelToEntity(barber))
                .toList();
    }

    @Override
    public Optional<Barber> findById(Long barberId) {
        return jpaRespository.findById(barberId)
                .map(mapper::modelToEntity);
    }

    @Override
    public Optional<Barber> findByName(String name) {
        return jpaRespository.findByName(name)
                .map(mapper::modelToEntity);
    }

    @Override
    public boolean existsById(Long barberId) {
        return jpaRespository.existsById(barberId);
    }

    @Override
    public void deleteById(Long barberId) {
        jpaRespository.deleteById(barberId);
    }
}
