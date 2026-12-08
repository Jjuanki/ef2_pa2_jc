package org.acme.ef2_pa2_jc.academy.infraestructure.persistence.repository;

import org.acme.ef2_pa2_jc.academy.domain.model.Auditoria;
import org.acme.ef2_pa2_jc.academy.domain.repository.AuditoriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    EntityManager entityManager;
    @Override
    public void create(Auditoria auditoria) {
        entityManager.persist(auditoria);
        System.out.println(auditoria.toString());
    }

    

    
}
