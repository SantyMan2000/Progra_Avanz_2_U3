package ec.edu.uce;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;

import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.application.service.FacturaServiceCompletaFuture;
import ec.edu.uce.application.service.FacturaServiceParalelo;
import ec.edu.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args){
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication{
        @Inject
        private FacturaService facturaService;
        @Inject
        private FacturaServiceParalelo facturaServiceParalelo;

        @Inject
        private FacturaServiceCompletaFuture facturaServiceCompletaFuture;
    @Override
        public int run(String... args) throws InterruptedException, ExecutionException{

            String nombreHilo = Thread.currentThread().getName();
            System.err.println("nombre del hilo main:" + nombreHilo);
            System.err.println("ID" + Thread.currentThread().threadId());

            System.out.println("Prueba nuevo proyecto");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2016, 10, 2));
            factura.setNumero("0001-222");
            factura.setRuc("21212122");
            this.facturaServiceParalelo.guardar(factura);

         
           

            this.facturaServiceCompletaFuture.guardar(factura);

            
           
           // Factura fact = this.facturaService.buscarPorId(1);
            //System.out.println(fact.getNumero());


            return 0;
        }
    }

}
