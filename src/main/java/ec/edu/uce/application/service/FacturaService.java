package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped

public class FacturaService {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;


public void guardar(Factura factura ){
    factura.persist();
//this.facturaRepositoryImpl.persist(factura);
}    
    public Factura buscarporId(Integer id){
        return this.facturaRepositoryImpl.findById(id);

}

}
