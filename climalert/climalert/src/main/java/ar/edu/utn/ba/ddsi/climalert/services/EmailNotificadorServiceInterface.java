package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.eventos.AlertaClimaticaEvent;

public interface EmailNotificadorServiceInterface {
    public void manejarAlertaClimatica(AlertaClimaticaEvent evento);
}
