package erniDev.inicioSesion.auth.exception;

public class UsuarioNoEncontradoException extends RuntimeException {
    public UsuarioNoEncontradoException(Long idUsuario) {
        super("No se encontró el usuario con ID: " + idUsuario);
    }

    public UsuarioNoEncontradoException(String correo) {
        super("No se encontró el usuario con correo: " + correo);
    }
}