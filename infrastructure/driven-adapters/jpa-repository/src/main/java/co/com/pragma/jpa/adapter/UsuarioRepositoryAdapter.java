package co.com.pragma.jpa.adapter;

import co.com.pragma.jpa.entity.UsuarioEntity;
import co.com.pragma.jpa.repository.UsuarioDataRepository;
import co.com.pragma.model.usuario.Rol;
import co.com.pragma.model.usuario.Usuario;
import co.com.pragma.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioDataRepository dataRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity entity = toEntity(usuario);
        entity.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return toModel(dataRepository.save(entity));
    }

    @Override
    public Optional<Usuario> findByUsername(String username) {
        return dataRepository.findByUsername(username).map(this::toModelWithPassword);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return dataRepository.findById(id).map(this::toModel);
    }

    @Override
    public List<Usuario> findAll() {
        return dataRepository.findAll().stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    public boolean existsByUsername(String username) {
        return dataRepository.existsByUsername(username);
    }

    private UsuarioEntity toEntity(Usuario usuario) {
        return UsuarioEntity.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .rol(UsuarioEntity.RolEntity.valueOf(usuario.getRol().name()))
                .build();
    }

    private Usuario toModel(UsuarioEntity entity) {
        return Usuario.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .email(entity.getEmail())
                .rol(Rol.valueOf(entity.getRol().name()))
                .build();
    }

    private Usuario toModelWithPassword(UsuarioEntity entity) {
        return Usuario.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .email(entity.getEmail())
                .rol(Rol.valueOf(entity.getRol().name()))
                .build();
    }
}
