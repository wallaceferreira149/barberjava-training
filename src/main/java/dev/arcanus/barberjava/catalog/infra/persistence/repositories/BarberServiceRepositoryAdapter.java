package dev.arcanus.barberjava.catalog.infra.persistence.repositories;

import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.catalog.domain.respositories.BarberServiceRepository;
import dev.arcanus.barberjava.catalog.infra.mappers.BarberServiceMapper;
import dev.arcanus.barberjava.catalog.infra.persistence.model.BarberServiceModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BarberServiceRepositoryAdapter implements BarberServiceRepository {

    private final BarberServiceJpaRepository jpaRepository;
    private final BarberServiceMapper mapper;

    public BarberServiceRepositoryAdapter(BarberServiceJpaRepository jpaRepository, BarberServiceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }


    @Override
    public BarberService save(BarberService service) {
        BarberServiceModel model = jpaRepository.save(mapper.entityToModel(service));
        return mapper.modeltoEntity(model);
    }

    @Override
    public List<BarberService> findAll() {
        return jpaRepository
                .findAll()
                .stream()
                .map(mapper::modeltoEntity)
                .toList();
    }

    @Override
    public void delete(Long serviceId) {
        jpaRepository.deleteById(serviceId);
    }

    @Override
    public Boolean isExist(Long serviceId) {
        return jpaRepository.existsById(serviceId);
    }

    @Override
    public Optional<BarberService> findById(Long serviceId) {
        return jpaRepository.findById(serviceId)
                .map(mapper::modeltoEntity);
    }
}
