package ec.edu.uce.application.service;



import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Auditoria;
import ec.edu.uce.infraestructure.repository.AuditoriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl aRepositoryImpl;

    @MedirTiempo
    public void guardar(Auditoria auditoria) {

        this.aRepositoryImpl.persist(auditoria);

    }

}
