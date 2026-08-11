package erniDev.inicioSesion.auth.service;

import erniDev.inicioSesion.auth.dto.IniciarSesionDto;
import erniDev.inicioSesion.auth.dto.ListarUsuarioDto;
import erniDev.inicioSesion.auth.dto.UsuarioDto;

import java.util.List;

public interface UsuarioService {

    // Valida las credenciales (correo + password).
    // Retorna true si el acceso es correcto, false en caso contrario.
    boolean iniciarSesion(IniciarSesionDto iniciarSesionDto);

    // Registra (crea) un nuevo usuario y retorna el usuario ya guardado
    // (incluyendo el idUsuario generado, fechaCreacion, etc.)
    ListarUsuarioDto registrarUsuario(UsuarioDto usuarioDto);

    // Retorna la lista completa de usuarios (esta sí retorna varios)
    List<ListarUsuarioDto> listarUsuarios();

    // Modifica un usuario existente y retorna el usuario ya actualizado
    ListarUsuarioDto modificarUsuario(Long idUsuario, UsuarioDto usuarioDto);

    // Busca y retorna un usuario específico por su ID
    ListarUsuarioDto buscarUsuario(Long idUsuario);

    // Baja lógica: desactiva el usuario sin eliminarlo
    void desactivarUsuario(Long idUsuario);

    // Baja física: elimina el usuario definitivamente
    void eliminarUsuario(Long idUsuario);
}