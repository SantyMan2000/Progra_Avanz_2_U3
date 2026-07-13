package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.application.service.interceptores.Auditar;
import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
@Auditar
public class ProductoService {

    @MedirTiempo
    public void guardar(Producto producto) {
        producto.persist();
    }

    // MÉTODO SECUENCIAL
    @Auditar
    @MedirTiempo
    public void guardarListaProductoSecuencial(List<Producto> lista) {

        lista.stream().forEach(prod -> {
            this.guardar(prod);
        });

    }

    /*
    // MÉTODO PARALELO (COMENTADO)

    @Auditar
    @MedirTiempo
    public void guardarListaProductoParalelo(List<Producto> lista) {

        lista.parallelStream().forEach(prod -> {
            this.guardar(prod);
        });

    }
    */

    @MedirTiempo
    public void procesarListaSecuencial(List<Producto> lista) {

        lista.stream().forEach(prod -> {

            prod.setCategoria(prod.getCategoria().toUpperCase());

            if (prod.getStock() % 100000 == 0) {
                System.out.println("Procesando: " + prod.getNombre());
            }

        });

    }

}