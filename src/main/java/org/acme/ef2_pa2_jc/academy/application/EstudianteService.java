package org.acme.ef2_pa2_jc.academy.application;

import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Estudiante;
import org.acme.ef2_pa2_jc.academy.domain.repository.EstudianteRepository;
import org.acme.ef2_pa2_jc.academy.infraestructure.interceptor.MedirTiempo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional
public class EstudianteService {

    @Inject
    EstudianteRepository estudianteRepository;

    @MedirTiempo
    public void create(Estudiante estudiante) {
        this.estudianteRepository.create(estudiante);
    }
     public Optional<Estudiante> read(Integer id) {
        return this.estudianteRepository.read(id);
     }

    @MedirTiempo
    public void update(Estudiante estudiante) {
        this.estudianteRepository.update(estudiante);
    }

    @MedirTiempo
    public void delete(Integer id) {
        this.estudianteRepository.delete(id);
    }
}
