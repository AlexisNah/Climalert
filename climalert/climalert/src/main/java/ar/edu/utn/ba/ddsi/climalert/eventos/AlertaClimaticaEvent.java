package ar.edu.utn.ba.ddsi.climalert.eventos;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import org.springframework.context.ApplicationEvent;

public class AlertaClimaticaEvent extends ApplicationEvent {

    private final RegistroClimatico registro;

    public AlertaClimaticaEvent(Object source, RegistroClimatico registro) {
        super(source);
        this.registro = registro;
    }

    public RegistroClimatico getRegistro() {
        return registro;
    }

}
