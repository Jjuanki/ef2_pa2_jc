package org.acme.ef2_pa2_jc.academy.infraestructure.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.acme.ef2_pa2_jc.academy.domain.model.Auditoria;
import org.acme.ef2_pa2_jc.academy.domain.repository.AuditoriaRepository;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @Inject
    AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setArgumentos(Arrays.toString(context.getParameters()));
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempoEjecucionMS(fin-inicio);
        auditoria.toString();
        auditoriaRepository.create(auditoria);
        return resultado;
    }
}
