package erniDev.inicioSesion.auth.service;

import erniDev.inicioSesion.auth.dto.RolDto;

import java.util.List;

public interface RolService {
    List<RolDto> listarRoles();
    RolDto buscarRol(Long idRol);
    RolDto guardarRol(RolDto rolDto);
}
