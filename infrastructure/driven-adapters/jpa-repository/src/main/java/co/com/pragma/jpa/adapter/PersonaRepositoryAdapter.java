package co.com.pragma.jpa.adapter;

import co.com.pragma.jpa.entity.PersonaEntity;
import co.com.pragma.jpa.repository.PersonaDataRepository;
import co.com.pragma.model.persona.Persona;
import co.com.pragma.model.persona.gateways.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PersonaRepositoryAdapter implements PersonaRepository {

    private final PersonaDataRepository dataRepository;

    @Override
    public Persona save(Persona persona) {
        PersonaEntity entity = toEntity(persona);
        return toModel(dataRepository.save(entity));
    }

    @Override
    public Optional<Persona> findById(Long id) {
        return dataRepository.findById(id).map(this::toModel);
    }

    @Override
    public List<Persona> findAll() {
        return dataRepository.findAll().stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    public Persona update(Persona persona) {
        PersonaEntity entity = toEntity(persona);
        return toModel(dataRepository.save(entity));
    }

    @Override
    public void deleteById(Long id) {
        dataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return dataRepository.existsById(id);
    }

    private PersonaEntity toEntity(Persona persona) {
        return PersonaEntity.builder()
                .id(persona.getId())
                .nombre(persona.getNombre())
                .apellido(persona.getApellido())
                .email(persona.getEmail())
                .telefono(persona.getTelefono())
                .edad(persona.getEdad())
                .build();
    }

    private Persona toModel(PersonaEntity entity) {
        return Persona.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .email(entity.getEmail())
                .telefono(entity.getTelefono())
                .edad(entity.getEdad())
                .build();
    }
}
