package erniDev.inicioSesion.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO usado únicamente para recibir las credenciales del login
@NoArgsConstructor
@AllArgsConstructor
@Data
public class IniciarSesionDto {
    private String correo;
    private String password;
}