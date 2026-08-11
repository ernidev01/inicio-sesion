package erniDev.inicioSesion.auth.service;

import erniDev.inicioSesion.auth.dto.RolDto;

import java.util.List;

public interface RolService {

    List<RolDto> listarRoles();

    RolDto buscarRol(Long idRol);

    RolDto modificarRol(Long idRol, RolDto rolDto);

    RolDto registrarRol(RolDto rolDto);

    void eliminarRol(Long idRol);
}