package ec.edu.uce.application.service;
 
import ec.edu.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
 
@Dependent
public class MailServiceTarea implements Runnable {
 
    @Inject
    private MailService mailService;
 
    private Mail mail;
 
    @Override
    public void run() {
        this.mailService.guardar(this.mail);
 
    }
 
    public void setMailService(MailService mailService) {
        this.mailService = mailService;
    }
 
    public void setMail(Mail mail) {
        this.mail = mail;
    }
 
}
 
