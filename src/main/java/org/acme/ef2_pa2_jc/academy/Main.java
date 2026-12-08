package org.acme.ef2_pa2_jc.academy;

import org.acme.ef2_pa2_jc.academy.application.AsignaturaService;
import org.acme.ef2_pa2_jc.academy.application.EstudianteService;
import org.acme.ef2_pa2_jc.academy.domain.model.Estudiante;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication {

    public static void main(String[] args) {
        
        Quarkus.run(Main.class, args);
    }

    @Inject
    AsignaturaService asignaturaService;

    @Inject
    EstudianteService estudianteService;


    @Override
    public int run(String... args) throws Exception {
        
/*         Asignatura asignatura = new Asignatura();
        asignatura.setCodigo("001");
        asignatura.setFechaCreacion(LocalDateTime.now());
        asignatura.setNombre("Programación Avanzada II");
        asignatura.setNumeroCreditos(31);
        asignatura.setNivel("sexto");
        asignaturaService.create(asignatura);

        Asignatura asignatura2 = new Asignatura();
        asignatura2.setCodigo("002");
        asignatura2.setFechaCreacion(LocalDateTime.now());
        asignatura2.setNombre("Optimización y Simulación");
        asignatura2.setNumeroCreditos(24);
        asignatura2.setNivel("sexto");
        asignaturaService.create(asignatura2);

        Asignatura asignatura3 = new Asignatura();
        asignatura3.setCodigo("003");
        asignatura3.setFechaCreacion(LocalDateTime.now());
        asignatura3.setNombre("Arquitectura y Entornos Operativos");
        asignatura3.setNumeroCreditos(30);
        asignatura3.setNivel("quinto");
        asignaturaService.create(asignatura3);

        */

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan Caranqui");
        estudianteService.create(estudiante);
        estudiante.setNombre("Juan Fernando Caranqui");
        estudianteService.update(estudiante);
        estudianteService.delete(1);
        
        return 0;
    }



}
