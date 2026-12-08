package org.acme.ef2_pa2_jc.academy.domain.repository;

import java.util.List;
import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Asignatura;

public interface AsignaturaRepository {

    public void create(Asignatura asignatura);

    
    public Optional<Asignatura> read(Integer id);
    public List<Asignatura> readByAnything(String texto, String nivel);
    public void update(Asignatura asignatura);

    public Long count();

    public void delete(Integer id);

}
