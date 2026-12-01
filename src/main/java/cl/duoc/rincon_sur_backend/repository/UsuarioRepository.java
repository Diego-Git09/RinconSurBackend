package cl.duoc.rincon_sur_backend.repository;

import cl.duoc.rincon_sur_backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmailIgnoreCase(String email);

}