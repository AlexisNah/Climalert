package ar.edu.utn.ba.ddsi.climalert.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RegistroClimatico {
    //private Long id;
    private double temperatura;
    private int humedad;
    private LocalDateTime timestamp;
    private String lugar;

}
