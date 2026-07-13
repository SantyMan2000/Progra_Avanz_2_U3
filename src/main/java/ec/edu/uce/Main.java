package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ProductoService;
import ec.edu.uce.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        ProductoService productoService;

        @Override
        public int run(String... args) {

            List<Producto> lista = new ArrayList<>();

            long inicio = System.currentTimeMillis();

            for (int i = 0; i < 500000; i++) {

                Producto producto = new Producto();

                producto.setNombre("Producto " + i);
                producto.setCategoria("Importado");
                producto.setPrecio(12.0 + i);
                producto.setStock(100 + i);
                producto.setFechaIngreso(LocalDate.now());

                lista.add(producto);
            }

            System.out.println("Productos creados: " + lista.size());


            
            // Guardar usando Parallel Stream
           // productoService.guardarListaProductoParalelo(lista);


            //long fin = System.currentTimeMillis();

           // System.out.println(
           //     "Tiempo total: " + (fin - inicio) + " ms"
            //);

            System.out.println("=== PROCESAMIENTO SECUENCIAL ===");
productoService.guardarListaProductoSecuencial(lista);

            return 0;
        }
    }
}