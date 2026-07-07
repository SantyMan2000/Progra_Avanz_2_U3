package ec.edu.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped

public class FacturaServiceParalelo  {


    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteService reporteService;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @Inject
    private MailService mailService;

    @Inject
    private MailServiceTarea mailServiceTarea;

      @MedirTiempo
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {
        String nombreHiloString = Thread.currentThread().getName();
        System.out.println("nombre de hilo FacturaService" + nombreHiloString);
        System.out.println("ID" +Thread.currentThread().threadId());
 
        this.facturaRepository.persist(factura);
        
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Reporte repo = new Reporte();
        repo.setAutor("Santiago Saltos");
        repo.setEstado("aprobado");
        repo.setTitulo("Reporte de Facturación");
        repo.setDescripcion("Generación automática de reporte");
        repo.setFecha(LocalDateTime.now());
       // ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo,reporteService);
       this.reporteServiceTarea.setReporte(repo);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);
       // this.reporteService.guardar(repo);
       
 
        Mail mail = new Mail();
        mail.setAsunto("Enviando el mail de Matrícula");
        mail.setDestinatario("director");
        mail.setRemitente("sistema@uce.edu.ec");
        mail.setMensaje("Cuerpo del mensaje de la factura");
        mail.setFecha(LocalDateTime.of(2025, 5, 10, 18, 22));
       // MailServiceTarea mailTarea = new MailServiceTarea(mail);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);
        

        reporteFuture.get();
        mailFuture.get();
        //this.mailService.guardar(mail);

        //cerrar el proceso de ejecucion indicando que no voy enviar mas tareas
       
    
         executorService.shutdown();
    }
 
   

}
