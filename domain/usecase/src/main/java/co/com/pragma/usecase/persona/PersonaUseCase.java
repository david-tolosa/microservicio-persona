package co.com.pragma.usecase.persona;

import co.com.pragma.model.persona.Persona;
import co.com.pragma.model.persona.gateways.PersonaRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class PersonaUseCase {

    private final PersonaRepository personaRepository;

    public Persona crear(Persona persona) {
        return personaRepository.save(persona);
    }

    public Persona obtenerPorId(Long id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
    }

    public List<Persona> obtenerTodas() {
        return personaRepository.findAll();
    }

    public Persona actualizar(Long id, Persona persona) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con id: " + id);
        }
        persona.setId(id);
        return personaRepository.update(persona);
    }

    public void eliminar(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con id: " + id);
        }
        personaRepository.deleteById(id);
    }
}
