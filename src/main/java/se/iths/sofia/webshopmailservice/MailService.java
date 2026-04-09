package se.iths.sofia.webshopmailservice;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOrderConfirmationMail(String to, String username, String orderDetails) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("Orderbekräftelse");
        msg.setText("Hej " + username + "!\n\n" + orderDetails);
        mailSender.send(msg);
    }

    public void sendUserDataMail(String to, String userData) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("Dina uppgifter");
        msg.setText(userData);
        mailSender.send(msg);
    }

    public void sendOttMail(String to, String ottLink) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("One Time Token - Login Link");
        msg.setText("Klicka på denna länk för att logga in:\n\n" + ottLink);
        mailSender.send(msg);
    }


}
