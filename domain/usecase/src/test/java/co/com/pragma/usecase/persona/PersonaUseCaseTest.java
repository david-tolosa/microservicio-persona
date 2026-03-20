package co.com.pragma.usecase.persona;

import co.com.pragma.model.persona.Persona;
import co.com.pragma.model.persona.gateways.PersonaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonaUseCaseTest {

    @Mock
    private PersonaRepository personaRepository;

    @InjectMocks
    private PersonaUseCase personaUseCase;

    private Persona persona;

    @BeforeEach
    void setUp() {
        persona = Persona.builder()
                .nombre("Carlos")
                .apellido("Garcia")
                .email("carlos@test.com")
                .telefono("3001234567")
                .edad(30)
                .build();
    }

    @Test
    void crear_debeGuardarYRetornarPersona() {
        Persona guardada = persona.toBuilder().id(1L).build();
        when(personaRepository.save(any(Persona.class))).thenReturn(guardada);

        Persona resultado = personaUseCase.crear(persona);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
        verify(personaRepository).save(persona);
    }

    @Test
    void obtenerPorId_existente_debeRetornarPersona() {
        Persona encontrada = persona.toBuilder().id(1L).build();
        when(personaRepository.findById(1L)).thenReturn(Optional.of(encontrada));

        Persona resultado = personaUseCase.obtenerPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
    }

    @Test
    void obtenerPorId_noExistente_debeLanzarExcepcion() {
        when(personaRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> personaUseCase.obtenerPorId(99L));

        assertEquals("Persona no encontrada con id: 99", ex.getMessage());
    }

    @Test
    void obtenerTodas_debeRetornarLista() {
        List<Persona> personas = List.of(
                persona.toBuilder().id(1L).build(),
                persona.toBuilder().id(2L).nombre("Ana").build()
        );
        when(personaRepository.findAll()).thenReturn(personas);

        List<Persona> resultado = personaUseCase.obtenerTodas();

        assertEquals(2, resultado.size());
    }

    @Test
    void actualizar_existente_debeActualizarYRetornar() {
        when(personaRepository.existsById(1L)).thenReturn(true);
        Persona actualizada = persona.toBuilder().id(1L).nombre("Carlos Updated").build();
        when(personaRepository.update(any(Persona.class))).thenReturn(actualizada);

        Persona resultado = personaUseCase.actualizar(1L, persona);

        assertNotNull(resultado);
        assertEquals("Carlos Updated", resultado.getNombre());
        verify(personaRepository).update(any(Persona.class));
    }

    @Test
    void actualizar_noExistente_debeLanzarExcepcion() {
        when(personaRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> personaUseCase.actualizar(99L, persona));

        verify(personaRepository, never()).update(any());
    }

    @Test
    void eliminar_existente_debeEliminar() {
        when(personaRepository.existsById(1L)).thenReturn(true);

        personaUseCase.eliminar(1L);

        verify(personaRepository).deleteById(1L);
    }

    @Test
    void eliminar_noExistente_debeLanzarExcepcion() {
        when(personaRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> personaUseCase.eliminar(99L));

        verify(personaRepository, never()).deleteById(any());
    }
}
