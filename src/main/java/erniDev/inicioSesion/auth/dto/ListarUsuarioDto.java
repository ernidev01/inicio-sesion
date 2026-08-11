package erniDev.inicioSesion.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// DTO usado para exponer los datos de un Usuario hacia el cliente/API
// (por ejemplo, en una respuesta al consultar o listar usuarios)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ListarUsuarioDto {
    private Long idUsuario;
    private String nombre;
    private String correo;
    private LocalDateTime fechaCreacion;
    private boolean activo;
    // Aquí el rol se representa como String (probablemente el nombre del rol, ej. "ADMIN")
    // en vez de exponer el objeto Rol completo o su ID
    private String rol;
}
