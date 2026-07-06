package ar.edu.utn.ba.ddsi.climalert;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.repository.ClimaRepositoryInterface;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.LocalDateTime;

@SpringBootApplication
@EnableScheduling
public class ClimalertApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClimalertApplication.class, args);
	}

	/* Uso para prueba que funciona la generacion de alerta
	@Bean
	public CommandLineRunner cargarDatosDePrueba(ClimaRepositoryInterface repository) {
		return args -> {
			System.out.println("--- Inyectando datos de prueba  ---");

			RegistroClimatico registroFalso = new RegistroClimatico();
			// Fuerzo las condiciones de alerta
			registroFalso.setTemperatura(38.5);
			registroFalso.setHumedad(75);
			registroFalso.setTimestamp(LocalDateTime.now());

			repository.guardarRegistro(registroFalso);
			System.out.println("--- Registro extremo guardado exitosamente ---");
		};
	}*/
}
