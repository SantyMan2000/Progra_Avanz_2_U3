package ec.edu.uce.application.service.interceptores;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object medirTiempoEjecucion(InvocationContext context) throws Exception {
        // Obtener el nombre del método y la clase para un log claro
        String metodoNombre = context.getMethod().getName();
        String claseNombre = context.getMethod().getDeclaringClass().getSimpleName();

        long tiempoInicio = System.currentTimeMillis();

        try {
            // Esto permite que el método original (guardar) se ejecute
            return context.proceed();
        } finally {
            long tiempoFin = System.currentTimeMillis();
            long tiempoTotal = tiempoFin - tiempoInicio;

            System.out.printf("[CRONÓMETRO] El método %s.%s tardó %d ms en completarse.%n", 
                    claseNombre, metodoNombre, tiempoTotal);
        }
    }
}