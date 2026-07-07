package ec.edu.uce.application.service;
 
import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
 
@ApplicationScoped
@Transactional
public class MailService {
 
    @Inject
    private MailRepositoryImpl mailRepositoryImpl;

    @MedirTiempo
 
    public void guardar(Mail mail) {
 
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo MailService " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());
 
        mail.persist();
    }
 
    public Mail buscarPorId(Integer id) {
 
        return Mail.findById(id);
 
    }
 
}