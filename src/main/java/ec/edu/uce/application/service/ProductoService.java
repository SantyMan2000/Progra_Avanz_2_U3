package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @MedirTiempo
    public void guardar(Producto producto) {
        producto.persist();
    }

    @MedirTiempo
    public void guardarLista(List<Producto> productos) {

        for (Producto p : productos) {
            this.guardar(p);
        }

    }

}