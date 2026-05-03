package com.documentflow.service;

import com.documentflow.entity.Document;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendNotification(Document doc) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("system@documentflow.com");
        message.setTo("admin@documentflow.com");

        message.setSubject("Yeni Sənəd Bildirişi: " + doc.getTitle());

        String emailContent = String.format(
                "Sistemə yeni sənəd əlavə edildi.\n\n" +
                        "Sənəd adı: %s\n" +
                        "Göndərən: %s\n" +
                        "Status: %s\n" +
                        "Tarix: %s",
                doc.getTitle(),
                doc.getApproverEmail(),
                doc.getStatus(),
                doc.getUpdatedAt()
        );

        message.setText(emailContent);

        mailSender.send(message);
        System.out.println("--- Bildiriş MailHog-a göndərildi: " + doc.getTitle() + " ---");
    }
}