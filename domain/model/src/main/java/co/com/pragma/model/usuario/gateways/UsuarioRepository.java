package co.com.pragma.model.usuario.gateways;

import co.com.pragma.model.usuario.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario save(Usuario usuario);
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findById(Long id);
    List<Usuario> findAll();
    boolean existsByUsername(String username);
}
