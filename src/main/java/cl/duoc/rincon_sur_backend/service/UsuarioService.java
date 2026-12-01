package cl.duoc.rincon_sur_backend.service;

import cl.duoc.rincon_sur_backend.dto.RegistroUsuarioRequest;
import cl.duoc.rincon_sur_backend.model.RolUsuario;
import cl.duoc.rincon_sur_backend.model.Usuario;
import cl.duoc.rincon_sur_backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registrar(RegistroUsuarioRequest solicitud){
        String email = solicitud.getEmail().trim().toLowerCase(Locale.ROOT);
        if (usuarioRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }
        Usuario nuevoUsuario = new Usuario(
            null,
            solicitud.getNombre().trim(),
            email,
            passwordEncoder.encode(solicitud.getContrasena()),
            RolUsuario.TRABAJADOR
        );
        usuarioRepository.save(nuevoUsuario);
    }

}
