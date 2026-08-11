package erniDev.inicioSesion.auth.mapper;

import erniDev.inicioSesion.auth.dto.RolDto;
import erniDev.inicioSesion.auth.entity.Rol;

// Clase encargada de convertir (mapear) entre la entidad Rol y su DTO correspondiente
public class RolMapper {

    // Convierte una entidad Rol en un RolDto
    // (útil para no exponer directamente la entidad de base de datos hacia el cliente/API)
    public static RolDto convertirRolDto(Rol rol) {
        RolDto rolDto = new RolDto();
        rolDto.setIdRol(rol.getIdRol());
        rolDto.setNombre(rol.getNombre());
        return rolDto;
    }

    // Convierte un RolDto de vuelta a la entidad Rol
    // (útil, por ejemplo, al recibir datos del cliente y necesitar persistirlos en la BD)
    public static Rol convertirEntidad(RolDto rolDto){
        Rol rol = new Rol();
        rol.setIdRol(rolDto.getIdRol());
        rol.setNombre(rolDto.getNombre());
        return  rol;
    }
}
