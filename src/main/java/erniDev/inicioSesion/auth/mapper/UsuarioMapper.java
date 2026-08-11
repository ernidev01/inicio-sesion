package erniDev.inicioSesion.auth.mapper;

import erniDev.inicioSesion.auth.dto.ListarUsuarioDto;
import erniDev.inicioSesion.auth.dto.UsuarioDto;
import erniDev.inicioSesion.auth.entity.Rol;
import erniDev.inicioSesion.auth.entity.Usuario;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Convierte entre la entidad Usuario y sus DTOs correspondientes:
 * - UsuarioDto: DTO de entrada, usado al crear/modificar (trae idRol y password)
 * - ListarUsuarioDto: DTO de salida, usado al mostrar/listar (sin password)
 * <p>
 * Se declara como @Component para poder inyectarlo por constructor
 * en UsuarioServiceImpl, igual que se hizo con RolMapper.
 */
@Component
public class UsuarioMapper {

    /**
     * Convierte una entidad Usuario en un ListarUsuarioDto,
     * pensado para mostrar el usuario en un listado (sin exponer el password).
     */
    public ListarUsuarioDto convertirListarUsuarioDto(Usuario usuario) {
        ListarUsuarioDto dto = new ListarUsuarioDto();
        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setNombre(usuario.getNombre());
        dto.setCorreo(usuario.getCorreo());
        dto.setFechaCreacion(usuario.getFechaCreacion());
        dto.setActivo(usuario.isActivo());
        dto.setRol(usuario.getRol().getNombre()); // solo el nombre del rol, no el objeto completo
        return dto;
    }

    /**
     * Convierte un UsuarioDto (datos de creación) en una nueva entidad Usuario.
     * <p>
     * Recibe el Rol ya resuelto como entidad (no solo el idRol) porque este
     * mapper NO debe depender de RolRepository — buscar el Rol por su ID es
     * responsabilidad del service, que sí tiene acceso a los repositorios.
     * Esto mantiene al mapper enfocado únicamente en transformar datos.
     * <p>
     * IMPORTANTE: el password que llega en el dto debe venir YA encriptado.
     * La encriptación (BCryptPasswordEncoder) se hace en el service,
     * ANTES de llamar a este método — el mapper no es responsable de eso.
     */
    public Usuario convertirEntidad(UsuarioDto dto, Rol rol) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setCorreo(dto.getCorreo());
        usuario.setPassword(dto.getPassword()); // ya encriptado por el service
        usuario.setActivo(true);                // todo usuario nuevo se crea activo por defecto
        usuario.setFechaCreacion(LocalDateTime.now()); // asignado por el backend, no por el cliente
        usuario.setRol(rol);
        return usuario;
    }

    /**
     * Actualiza los datos de una entidad Usuario EXISTENTE con los valores
     * de un UsuarioDto (para el caso de modificarUsuario).
     * <p>
     * A diferencia de convertirEntidad, este método NO crea una entidad nueva:
     * recibe la entidad ya cargada desde la base de datos (conservando su
     * idUsuario y fechaCreacion originales) y solo actualiza los campos editables.
     * <p>
     * No actualiza el password aquí a propósito: cambiar la contraseña debería
     * ser una acción separada (con su propio endpoint y validaciones, como pedir
     * la contraseña actual), no parte de una edición general de datos del perfil.
     * Si en algún momento SÍ quieres permitir cambiar el password desde aquí,
     * avísame y lo agregamos con su respectiva encriptación en el service.
     */
    public void actualizarEntidad(Usuario usuario, UsuarioDto dto, Rol rol) {
        usuario.setNombre(dto.getNombre());
        usuario.setCorreo(dto.getCorreo());
        usuario.setRol(rol);
    }
}