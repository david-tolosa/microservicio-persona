package co.com.pragma.api;

import co.com.pragma.model.persona.Persona;
import co.com.pragma.usecase.persona.PersonaUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/personas")
@RequiredArgsConstructor
@Tag(name = "Persona", description = "CRUD de personas")
public class PersonaController {

    private final PersonaUseCase personaUseCase;

    @PostMapping
    @Operation(summary = "Crear una persona")
    public ResponseEntity<Persona> crear(@RequestBody Persona persona) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaUseCase.crear(persona));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener persona por ID")
    public ResponseEntity<Persona> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(personaUseCase.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Obtener todas las personas")
    public ResponseEntity<List<Persona>> obtenerTodas() {
        return ResponseEntity.ok(personaUseCase.obtenerTodas());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una persona")
    public ResponseEntity<Persona> actualizar(@PathVariable Long id, @RequestBody Persona persona) {
        return ResponseEntity.ok(personaUseCase.actualizar(id, persona));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una persona")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        personaUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
