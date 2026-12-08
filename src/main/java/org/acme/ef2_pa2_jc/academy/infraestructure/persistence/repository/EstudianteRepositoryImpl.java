package org.acme.ef2_pa2_jc.academy.infraestructure.persistence.repository;

import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Estudiante;
import org.acme.ef2_pa2_jc.academy.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped 
public class EstudianteRepositoryImpl implements EstudianteRepository {


    @Inject
    EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
        entityManager.persist(estudiante);
    }

    @Override
    public Optional<Estudiante> read(Integer id) {
        Estudiante estudiante = entityManager.find(Estudiante.class, id);
        return Optional.ofNullable(estudiante);
    }

    @Override
    public void update(Estudiante estudiante) {
        
        entityManager.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        read(id).ifPresent(entityManager::remove);
    }

    
}
