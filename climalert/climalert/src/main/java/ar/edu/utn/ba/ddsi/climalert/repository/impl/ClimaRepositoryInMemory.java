package ar.edu.utn.ba.ddsi.climalert.repository.impl;

import ar.edu.utn.ba.ddsi.climalert.domain.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.repository.ClimaRepositoryInterface;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClimaRepositoryInMemory implements ClimaRepositoryInterface {

    private final List<RegistroClimatico> registrosClimaticos = new ArrayList<>();

    @Override
    public void guardarRegistro(RegistroClimatico registro) {
        this.registrosClimaticos.add(registro);
    }

    @Override
    public Optional<RegistroClimatico> obtenerRegistro(){
        if(registrosClimaticos.isEmpty()){
            return Optional.empty();
        }
        return Optional.of(registrosClimaticos.get(registrosClimaticos.size() - 1));
    }

}
