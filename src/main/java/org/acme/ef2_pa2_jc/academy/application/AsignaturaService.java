package org.acme.ef2_pa2_jc.academy.application;

import java.util.List;
import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Asignatura;
import org.acme.ef2_pa2_jc.academy.domain.repository.AsignaturaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional
public class AsignaturaService {

    @Inject
    AsignaturaRepository asignaturaRepository;

    public void create(Asignatura asignatura) {
        this.asignaturaRepository.create(asignatura);
    }

    public Optional<Asignatura> read(Integer id) {
        return this.asignaturaRepository.read(id);
    }

    public List<Asignatura> readByAnything(String texto, String nivel){
        return this.asignaturaRepository.readByAnything(texto, nivel);
    }

    public Long count() {
        return this.asignaturaRepository.count();
    }

    public void deleete(Integer id) {
        this.asignaturaRepository.delete(id);
    }

}
