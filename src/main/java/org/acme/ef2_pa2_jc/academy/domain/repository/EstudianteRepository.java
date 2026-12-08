package org.acme.ef2_pa2_jc.academy.domain.repository;

import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Estudiante;

public interface EstudianteRepository {

    public void create(Estudiante estudiante);

    public Optional<Estudiante> read(Integer id);

    public void update(Estudiante estudiante);

    public void delete(Integer id);

}
