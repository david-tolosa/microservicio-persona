package co.com.pragma.model.persona.gateways;

import co.com.pragma.model.persona.Persona;

import java.util.List;
import java.util.Optional;

public interface PersonaRepository {
    Persona save(Persona persona);
    Optional<Persona> findById(Long id);
    List<Persona> findAll();
    Persona update(Persona persona);
    void deleteById(Long id);
    boolean existsById(Long id);
}
