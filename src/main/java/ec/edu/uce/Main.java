package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.application.service.FacturaServiceCompletaFuture;
import ec.edu.uce.application.service.FacturaServiceParalelo;
import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Reporte;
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

        @Inject
        private ReporteService reporteService;

    @Override
        public int run(String... args) {

            List<Reporte> lista = new ArrayList<>();

             for(int i=0;i<10; i++){
            Reporte r1 = new Reporte();
            
            r1.setDescripcion("texto prueba" +i);
            lista.add(r1);

              }
            this.reporteService.guardarListaReporte(lista);
              return 0;
            }    
           


            
        }
    }


