package ec.edu.uce.application.service;
 
import java.util.List;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
 
@ApplicationScoped
@Transactional
public class ReporteService {
 
    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    @MedirTiempo
 
    public void guardar(Reporte reporte) {
 
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo reporteService " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        try{
            Thread.sleep(3000);
        }catch (Exception e){

        }
        
        reporte.persist();
    }

   @MedirTiempo
    public void guardarListaReporte(List<Reporte> lista){
        for (Reporte p : lista){
            this.guardar(p);
        }
        
    }
 
    public Reporte buscarPorId(Integer id) {
 
        return Reporte.findById(id);
 
    }
 
}