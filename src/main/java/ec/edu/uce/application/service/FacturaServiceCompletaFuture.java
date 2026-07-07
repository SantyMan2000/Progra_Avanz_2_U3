package ec.edu.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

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
public class FacturaServiceCompletaFuture {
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
 
        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardar(repo));
 
 
        Mail mail = new Mail();
        mail.setAsunto("Enviando el mail de Matrícula");
        mail.setDestinatario("director");
        mail.setRemitente("sistema@uce.edu.ec");
        mail.setMensaje("Cuerpo del mensaje de la factura");
        mail.setFecha(LocalDateTime.of(2025, 5, 10, 18, 22));
 

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> this.mailService.guardar(mail));

         CompletableFuture.allOf(completableReporte, completableMail).join();

    }
 

}