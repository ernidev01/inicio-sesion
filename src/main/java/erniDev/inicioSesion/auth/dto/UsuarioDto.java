package erniDev.inicioSesion.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioDto {
    private Long idUsuario;      // null al crear, requerido al modificar
    private String nombre;
    private String correo;
    private String password;     // se encripta antes de guardar en el service
    private Long idRol;          // referencia al rol, no el objeto completo
}