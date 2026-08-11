package erniDev.inicioSesion.auth.repository;

import erniDev.inicioSesion.auth.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Necesario para buscar el usuario por correo al iniciar sesión
    Optional<Usuario> findByCorreo(String correo);
}