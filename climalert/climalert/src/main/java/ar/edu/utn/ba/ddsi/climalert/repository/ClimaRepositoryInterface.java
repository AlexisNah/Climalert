package ar.edu.utn.ba.ddsi.climalert.repository;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;

import java.util.Optional;

public interface ClimaRepositoryInterface {

    void guardarRegistro(RegistroClimatico registro);

    Optional<RegistroClimatico> obtenerRegistro();

}
