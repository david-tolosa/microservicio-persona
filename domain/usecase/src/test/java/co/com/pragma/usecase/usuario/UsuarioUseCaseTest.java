package co.com.pragma.usecase.usuario;

import co.com.pragma.model.usuario.Rol;
import co.com.pragma.model.usuario.Usuario;
import co.com.pragma.model.usuario.gateways.UsuarioRepository;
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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioUseCase usuarioUseCase;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = Usuario.builder()
                .username("admin1")
                .password("password123")
                .nombre("Juan")
                .apellido("Perez")
                .email("juan@test.com")
                .build();
    }

    @Test
    void crearAdmin_debeAsignarRolAdminYGuardar() {
        Usuario guardado = usuario.toBuilder().id(1L).rol(Rol.ADMIN).build();
        when(usuarioRepository.existsByUsername("admin1")).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(guardado);

        Usuario resultado = usuarioUseCase.crearAdmin(usuario);

        assertNotNull(resultado);
        assertEquals(Rol.ADMIN, resultado.getRol());
        assertEquals(1L, resultado.getId());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void crearMesero_debeAsignarRolMeseroYGuardar() {
        Usuario guardado = usuario.toBuilder().id(2L).rol(Rol.MESERO).build();
        when(usuarioRepository.existsByUsername("admin1")).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(guardado);

        Usuario resultado = usuarioUseCase.crearMesero(usuario);

        assertNotNull(resultado);
        assertEquals(Rol.MESERO, resultado.getRol());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void crearAdmin_conUsernameExistente_debeLanzarExcepcion() {
        when(usuarioRepository.existsByUsername("admin1")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> usuarioUseCase.crearAdmin(usuario));

        assertEquals("El username 'admin1' ya existe", ex.getMessage());
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void crearAdmin_sinUsername_debeLanzarExcepcion() {
        usuario.setUsername(null);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> usuarioUseCase.crearAdmin(usuario));

        assertEquals("El username es obligatorio", ex.getMessage());
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void crearAdmin_sinPassword_debeLanzarExcepcion() {
        usuario.setPassword(null);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> usuarioUseCase.crearAdmin(usuario));

        assertEquals("El password es obligatorio", ex.getMessage());
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void crearMesero_conUsernameExistente_debeLanzarExcepcion() {
        when(usuarioRepository.existsByUsername("admin1")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> usuarioUseCase.crearMesero(usuario));

        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void obtenerPorUsername_existente_debeRetornarUsuario() {
        Usuario encontrado = usuario.toBuilder().id(1L).rol(Rol.ADMIN).build();
        when(usuarioRepository.findByUsername("admin1")).thenReturn(Optional.of(encontrado));

        Usuario resultado = usuarioUseCase.obtenerPorUsername("admin1");

        assertEquals("admin1", resultado.getUsername());
        assertEquals(Rol.ADMIN, resultado.getRol());
    }

    @Test
    void obtenerPorUsername_noExistente_debeLanzarExcepcion() {
        when(usuarioRepository.findByUsername("noexiste")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioUseCase.obtenerPorUsername("noexiste"));

        assertEquals("Usuario no encontrado: noexiste", ex.getMessage());
    }

    @Test
    void obtenerPorId_existente_debeRetornarUsuario() {
        Usuario encontrado = usuario.toBuilder().id(1L).rol(Rol.ADMIN).build();
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(encontrado));

        Usuario resultado = usuarioUseCase.obtenerPorId(1L);

        assertEquals(1L, resultado.getId());
    }

    @Test
    void obtenerPorId_noExistente_debeLanzarExcepcion() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> usuarioUseCase.obtenerPorId(99L));
    }

    @Test
    void obtenerTodos_debeRetornarLista() {
        List<Usuario> usuarios = List.of(
                usuario.toBuilder().id(1L).rol(Rol.ADMIN).build(),
                usuario.toBuilder().id(2L).username("mesero1").rol(Rol.MESERO).build()
        );
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        List<Usuario> resultado = usuarioUseCase.obtenerTodos();

        assertEquals(2, resultado.size());
    }
}
