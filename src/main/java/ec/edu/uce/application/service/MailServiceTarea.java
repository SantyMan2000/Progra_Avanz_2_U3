package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Mail;
import jakarta.inject.Inject;

public class MailServiceTarea implements Runnable {

    //@Inject
    private MailService mailService;

    private Mail mail;


    public MailServiceTarea(Mail mail, MailService mailService) {
       this.mail = mail;
       this.mailService = mailService;
    }

    @Override
    public void run() {
        this.mailService.guardar(this.mail);
    }
}


