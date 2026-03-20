package co.com.pragma.api;

import co.com.pragma.api.dto.CrearUsuarioRequest;
import co.com.pragma.model.usuario.Usuario;
import co.com.pragma.usecase.usuario.UsuarioUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios (requiere autenticación)")
@SecurityRequirement(name = "bearerAuth")
public class UsuarioController {

    private final UsuarioUseCase usuarioUseCase;

    @PostMapping("/mesero")
    @Operation(summary = "Crear usuario mesero (requiere rol ADMIN)")
    public ResponseEntity<Usuario> crearMesero(@RequestBody CrearUsuarioRequest request) {
        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioUseCase.crearMesero(usuario));
    }

    @GetMapping
    @Operation(summary = "Listar todos los usuarios")
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioUseCase.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioUseCase.obtenerPorId(id));
    }
}
