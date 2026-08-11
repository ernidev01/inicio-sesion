package erniDev.inicioSesion.auth.mapper;

import erniDev.inicioSesion.auth.dto.IniciarSesionDto;
import erniDev.inicioSesion.auth.dto.ListarUsuarioDto;
import erniDev.inicioSesion.auth.entity.Usuario;

public class UsuarioMapper {
    public static ListarUsuarioDto convertirUsuarioDto(Usuario usuario){
        ListarUsuarioDto usuarioDto = new ListarUsuarioDto();
        usuarioDto.setIdUsuario(usuario.getIdUsuario());
        usuarioDto.setNombre(usuario.getNombre());
        usuarioDto.setCorreo(usuario.getCorreo());
        usuarioDto.setFechaCreacion(usuario.getFechaCreacion());
        usuarioDto.setRol(usuario.getRol().getNombre());
        usuarioDto.setActivo(usuario.isActivo());
        return usuarioDto;
    }

    public static IniciarSesionDto iniciarSesionDto (Usuario usuario){
        var iniciarSesionDto = new IniciarSesionDto();
        iniciarSesionDto.setCorreo(usuario.getCorreo());
        iniciarSesionDto.setPassword(usuario.getPassword());
        return iniciarSesionDto;
    }

//    public static Usuario convertirUsuarioDtoEntity (ListarUsuarioDto usuarioDto){
//        var usuario = new Usuario();
//        usuario.setIdUsuario(usuarioDto.getIdUsuario());
//        usuario.setNombre(usuarioDto.getNombre());
//        usuario.setCorreo(usuarioDto.getCorreo());
//        usuario.setFechaCreacion(usuarioDto.getFechaCreacion());
//        usuario.setActivo(usuario.isActivo());
//
//        usuario.setRol(usuarioDto.getRol());
//        return usuario;
//    }
}
