package erniDev.inicioSesion.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO (Data Transfer Object) usado para recibir los datos
// necesarios al crear un nuevo Rol, sin exponer la entidad directamente
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RolDto {

    // ID del rol (ver observación abajo sobre si debería estar aquí)
    private Long idRol;

    // Nombre del rol a crear
    private String Nombre;
}