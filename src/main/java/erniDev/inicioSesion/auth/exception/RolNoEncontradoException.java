package erniDev.inicioSesion.auth.exception;

/**
 * Excepción específica para cuando un Rol no es encontrado en la base de datos.
 * Usar excepciones personalizadas (en vez de RuntimeException genérica) permite:
 * - Manejarla de forma diferenciada en el GlobalExceptionHandler.
 * - Que el código sea más legible y explícito sobre qué falló.
 * - Evitar capturar por error otras RuntimeException no relacionadas.
 */
public class RolNoEncontradoException extends RuntimeException {
    public RolNoEncontradoException(Long idRol) {
        super("No se encontró el rol con ID: " + idRol);
    }
}