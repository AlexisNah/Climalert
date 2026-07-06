package ar.edu.utn.ba.ddsi.climalert.services.impl;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.eventos.AlertaClimaticaEvent;
import ar.edu.utn.ba.ddsi.climalert.repository.ClimaRepositoryInterface;
import ar.edu.utn.ba.ddsi.climalert.services.ProcesarAlertaServiceInterface;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProcesarAlertaServiceImpl implements ProcesarAlertaServiceInterface {

    private final ClimaRepositoryInterface climaRepository;
    private ApplicationEventPublisher eventPublisher;

    public ProcesarAlertaServiceImpl(ClimaRepositoryInterface climaRepository, ApplicationEventPublisher eventPublisher) {
        this.climaRepository = climaRepository;
        this.eventPublisher = eventPublisher;
    }

    @Scheduled(fixedRate = 60000)
    public void analizarClima() {
        Optional<RegistroClimatico> ultimoRegistro = climaRepository.obtenerRegistro();

        if (ultimoRegistro.isPresent()) {
            RegistroClimatico registro = ultimoRegistro.get();

            if(registro.getTemperatura() > 35.0 && registro.getHumedad() > 60){
                System.out.println("Generando alerta...");

                AlertaClimaticaEvent evento = new AlertaClimaticaEvent(this, registro);
                eventPublisher.publishEvent(evento);
            } else {
                System.out.println("Clima normal. Temp: " + registro.getTemperatura() + "°C, Hum: " + registro.getHumedad() + "%");
            }
        } else {
            System.out.println("Aún no hay registros guardados para analizar.");
        }
    }

}
