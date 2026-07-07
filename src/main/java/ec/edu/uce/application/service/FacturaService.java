package ec.edu.uce.application.service;
 
import java.time.LocalDateTime;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
 
@ApplicationScoped
@Transactional
public class FacturaService {
 
    @Inject
    private FacturaRepositoryImpl facturaRepository;
 
    @Inject
    private ReporteService reporteService;
 
    @Inject
    private MailService mailService;
    @MedirTiempo
    public void guardar(Factura factura) {
 
       // this.facturaRepository.persist(factura);
       this.facturaRepository.getEntityManager().merge(factura);
 
        Reporte repo = new Reporte();
        repo.setAutor("Santiago Saltos");
        repo.setEstado("aprobado");
        repo.setTitulo("Reporte de Facturación");
        repo.setDescripcion("Generación automática de reporte");
        repo.setFecha(LocalDateTime.now());
 
        this.reporteService.guardar(repo);
 
        Mail mail = new Mail();
        mail.setAsunto("Enviando el mail de Matrícula");
        mail.setDestinatario("director");
        mail.setRemitente("sistema@uce.edu.ec");
        mail.setMensaje("Cuerpo del mensaje de la factura");
        mail.setFecha(LocalDateTime.of(2025, 5, 10, 18, 22));
 
        this.mailService.guardar(mail);
    }
 
    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
    }
}