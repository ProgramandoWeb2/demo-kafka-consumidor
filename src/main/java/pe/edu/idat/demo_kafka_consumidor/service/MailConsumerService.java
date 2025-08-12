package pe.edu.idat.demo_kafka_consumidor.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MailConsumerService {

    private final MailService mailService;

    public MailConsumerService(MailService mailService) {
        this.mailService = mailService;
    }


    @KafkaListener(topics = "idat-topic", groupId = "app-consumidor")
    public void enviarEmail(String email){
        System.out.println("Mensaje por enviar ..."+ email);
        mailService.enviarEmail(email,
                "Mensaje al correo KAFKA");
    }
}
