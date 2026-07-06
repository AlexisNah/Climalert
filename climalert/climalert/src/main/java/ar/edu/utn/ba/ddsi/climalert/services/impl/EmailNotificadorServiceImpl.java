package ar.edu.utn.ba.ddsi.climalert.services.impl;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.eventos.AlertaClimaticaEvent;
import ar.edu.utn.ba.ddsi.climalert.services.EmailNotificadorServiceInterface;
import org.springframework.context.event.EventListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificadorServiceImpl implements EmailNotificadorServiceInterface {

    private final JavaMailSender mailSender;

    public EmailNotificadorServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @EventListener
    public void manejarAlertaClimatica(AlertaClimaticaEvent evento) {
        RegistroClimatico registro = evento.getRegistro();

/* Simulacion para probar
        System.out.println("======================================================");
        System.out.println("SIMULACIÓN DE ENVÍO DE CORREO (Mock)");
        System.out.println("Destinatarios: admin@clima.com, emergencias@clima.com, meteorologia@clima.com" + "");
        System.out.println("Asunto: ALERTA CLIMÁTICA CRÍTICA");
        System.out.println("Cuerpo del mensaje:");
        System.out.println("Se ha detectado una condición inusual:");
        System.out.println("Temperatura: " + registro.getTemperatura() + "°C");
        System.out.println("Humedad: " + registro.getHumedad() + "%");
        System.out.println("======================================================");
*/

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo("admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com");

        message.setSubject("ALERTA CLIMÁTICA");
        message.setText("Se detecto una condición inusual:\n" +
                "Temperatura: " + registro.getTemperatura() + "°C\n" +
                "Humedad: " + registro.getHumedad() + "%\n" +
                "- Fecha y hora de registro: " + registro.getTimestamp() + "\n");

        System.out.println("Intentando enviar correo de prueba...");
        mailSender.send(message);
        System.out.println("¡Correo enviado con éxito!");

    }
}
