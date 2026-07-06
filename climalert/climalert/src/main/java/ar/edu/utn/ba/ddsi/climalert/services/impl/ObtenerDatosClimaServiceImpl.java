package ar.edu.utn.ba.ddsi.climalert.services.impl;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.dtos.clima.ClimaResponseDTO;
import ar.edu.utn.ba.ddsi.climalert.repository.ClimaRepositoryInterface;
import ar.edu.utn.ba.ddsi.climalert.services.ObtenerDatosClimaServiceInterface;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;


@Service
public class ObtenerDatosClimaServiceImpl implements ObtenerDatosClimaServiceInterface{

    private final ClimaRepositoryInterface repository;
    private final RestTemplate restTemplate;

    @Value("${clima.api.key}")
    private String apiKey;

    @Value("${clima.api.cuidad}")
    private String ciudad;

    public ObtenerDatosClimaServiceImpl(ClimaRepositoryInterface repository) {
        this.repository = repository;
        this.restTemplate = new RestTemplate();
    }

    //Se ejecuta cada 5 minutos (300000 milisegundos)
    @Override
    @Scheduled(fixedRate = 300000)
    public void obtenerDatosClima() {
        try {
            //armo la URL con los query params
            String url = UriComponentsBuilder
                    .fromUriString("http://api.weatherapi.com/v1/current.json")
                    .queryParam("key", apiKey)
                    .queryParam("q", ciudad)
                    .toUriString();

            //petición GET.
            ClimaResponseDTO respuestaJson = restTemplate.getForObject(url, ClimaResponseDTO.class);

            if (respuestaJson != null) {
                //mapeo los datos
                RegistroClimatico nuevoRegistro = new RegistroClimatico();
                nuevoRegistro.setTemperatura(respuestaJson.current().temp_c());
                nuevoRegistro.setHumedad(respuestaJson.current().humidity());
                nuevoRegistro.setTimestamp(respuestaJson.location().localtime());
                nuevoRegistro.setLugar(respuestaJson.location().name());

                repository.guardarRegistro(nuevoRegistro);
                System.out.println("Registro guardado exitosamente: " + nuevoRegistro.getTemperatura() + "°C");
            }

        } catch (Exception e) {
            System.err.println("Error de conexión al obtener el clima: " + e.getMessage());
        }
    }

}
