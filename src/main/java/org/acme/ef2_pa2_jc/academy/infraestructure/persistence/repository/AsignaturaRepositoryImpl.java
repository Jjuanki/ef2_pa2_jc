package org.acme.ef2_pa2_jc.academy.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.acme.ef2_pa2_jc.academy.domain.model.Asignatura;
import org.acme.ef2_pa2_jc.academy.domain.repository.AsignaturaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped 
public class AsignaturaRepositoryImpl implements AsignaturaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void create(Asignatura asignatura) {
        this.entityManager.persist(asignatura);
    }

    @Override
    public Optional<Asignatura> read(Integer id) {
        Asignatura asignatura = this.entityManager.find(Asignatura.class, id);
        return Optional.ofNullable(asignatura);
    }

    @Override
    public List<Asignatura> readByAnything(String texto, String nivel) {
        
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Asignatura> myQuery = myBuilder.createQuery(Asignatura.class);
        Root<Asignatura> tabla = myQuery.from(Asignatura.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(texto!= null) {
            Predicate condicionTexto = myBuilder.like(tabla.get("nombre"), "%" + texto+ "%");
            condiciones.add(condicionTexto);
        }

        if(nivel != null) {
            Predicate condicionNivel = myBuilder.equal(tabla.get("nivel"), nivel);
            condiciones.add(condicionNivel);
        }

        myQuery.select(tabla).where(condiciones);
        TypedQuery<Asignatura> query = this.entityManager.createQuery(myQuery);

        return query.getResultList();
    }


    @Override
    public void update(Asignatura asignatura) {
        this.entityManager.merge(asignatura);
    }

    @Override
    public void delete(Integer id) {
        read(id).ifPresent(entityManager::remove);
    }

    @Override
    public Long count() {

        TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(*) FROM Asignatura", Long.class);
        return query.getSingleResult();
    }
}
