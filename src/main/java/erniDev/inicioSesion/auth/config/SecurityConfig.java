package erniDev.inicioSesion.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    /**
     * Bean para encriptar y verificar contraseñas con el algoritmo BCrypt.
     * Se usa tanto para encriptar el password al registrar un usuario
     * como para compararlo (matches) al iniciar sesión.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}