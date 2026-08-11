package erniDev.inicioSesion.auth.controller;

import erniDev.inicioSesion.auth.dto.IniciarSesionDto;
import erniDev.inicioSesion.auth.dto.ListarUsuarioDto;
import erniDev.inicioSesion.auth.dto.UsuarioDto;
import erniDev.inicioSesion.auth.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de Usuarios y autenticación.
 * <p>
 * Responsabilidad: recibir las peticiones HTTP, delegar la lógica de negocio
 * a UsuarioService, y devolver la respuesta con el código de estado adecuado.
 * <p>
 * Ruta base: /api/usuarios
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Inyección por constructor (Spring la detecta automáticamente
    // al haber un único constructor, sin necesidad de @Autowired)
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * POST /api/usuarios/login
     * <p>
     * Valida las credenciales (correo + password) y retorna si el acceso
     * fue exitoso o no. Por ahora no retorna token (login simple con boolean).
     * <p>
     * Nota: se usa 200 OK tanto para acceso concedido como denegado, ya que
     * la petición en sí se procesó correctamente; el resultado del login
     * (true/false) va en el body. Esto es más simple para el frontend que
     * decidir entre 200 y 401 según el resultado.
     *
     * @param iniciarSesionDto credenciales recibidas en el body (correo, password)
     * @return 200 OK con { "acceso": true } o { "acceso": false }
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Boolean>> iniciarSesion(@RequestBody IniciarSesionDto iniciarSesionDto) {
        boolean acceso = usuarioService.iniciarSesion(iniciarSesionDto);
        return ResponseEntity.ok(Map.of("acceso", acceso));
    }

    /**
     * GET /api/usuarios
     * <p>
     * Retorna la lista completa de usuarios, en formato resumido
     * (sin exponer el password).
     *
     * @return 200 OK con la lista de usuarios (puede venir vacía)
     */
    @GetMapping
    public ResponseEntity<List<ListarUsuarioDto>> listarUsuarios() {
        List<ListarUsuarioDto> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * GET /api/usuarios/{idUsuario}
     * <p>
     * Busca un usuario específico por su ID.
     * Si no existe, el service lanza UsuarioNoEncontradoException,
     * que el GlobalExceptionHandler convierte automáticamente en 404.
     *
     * @param idUsuario ID del usuario a buscar, tomado de la URL
     * @return 200 OK con el usuario encontrado
     */
    @GetMapping("/{idUsuario}")
    public ResponseEntity<ListarUsuarioDto> buscarUsuario(@PathVariable Long idUsuario) {
        ListarUsuarioDto usuario = usuarioService.buscarUsuario(idUsuario);
        return ResponseEntity.ok(usuario);
    }

    /**
     * POST /api/usuarios
     * <p>
     * Registra (crea) un nuevo usuario. El password se encripta en el service
     * antes de guardarse; nunca se almacena en texto plano.
     *
     * @param usuarioDto  datos del usuario a crear (nombre, correo, password, idRol)
     * @param uriBuilder  utilidad de Spring para construir la URL del recurso creado
     * @return 201 Created, con:
     *         - header "Location" apuntando a la URL del nuevo usuario (ej. /api/usuarios/5)
     *         - el usuario ya guardado en el body (sin password, vía ListarUsuarioDto)
     */
    @PostMapping
    public ResponseEntity<ListarUsuarioDto> registrarUsuario(@RequestBody UsuarioDto usuarioDto,
                                                             UriComponentsBuilder uriBuilder) {
        ListarUsuarioDto usuarioCreado = usuarioService.registrarUsuario(usuarioDto);

        var location = uriBuilder.path("/api/usuarios/{idUsuario}")
                .buildAndExpand(usuarioCreado.getIdUsuario())
                .toUri();

        return ResponseEntity.created(location).body(usuarioCreado);
    }

    /**
     * PUT /api/usuarios/{idUsuario}
     * <p>
     * Modifica los datos editables de un usuario existente (nombre, correo, rol).
     * El password NO se cambia con este endpoint (ver UsuarioMapper.actualizarEntidad).
     *
     * @param idUsuario  ID del usuario a modificar, tomado de la URL
     * @param usuarioDto nuevos datos del usuario, tomados del body
     * @return 200 OK con el usuario ya actualizado
     */
    @PutMapping("/{idUsuario}")
    public ResponseEntity<ListarUsuarioDto> modificarUsuario(@PathVariable Long idUsuario,
                                                             @RequestBody UsuarioDto usuarioDto) {
        ListarUsuarioDto usuarioActualizado = usuarioService.modificarUsuario(idUsuario, usuarioDto);
        return ResponseEntity.ok(usuarioActualizado);
    }

    /**
     * PATCH /api/usuarios/{idUsuario}/desactivar
     * <p>
     * Baja lógica: desactiva el usuario (activo = false) sin eliminarlo.
     * Se usa PATCH (no PUT) porque es una modificación parcial de un solo campo,
     * y un verbo de acción en la URL (/desactivar) porque no encaja como una
     * actualización genérica de recurso.
     *
     * @param idUsuario ID del usuario a desactivar, tomado de la URL
     * @return 204 No Content: la operación fue exitosa, sin contenido que devolver
     */
    @PatchMapping("/{idUsuario}/desactivar")
    public ResponseEntity<Void> desactivarUsuario(@PathVariable Long idUsuario) {
        usuarioService.desactivarUsuario(idUsuario);
        return ResponseEntity.noContent().build();
    }

    /**
     * DELETE /api/usuarios/{idUsuario}
     * <p>
     * Elimina un usuario de forma permanente (baja física).
     * Pensado para cuando el administrador decide borrarlo definitivamente,
     * en vez de solo desactivarlo.
     *
     * @param idUsuario ID del usuario a eliminar, tomado de la URL
     * @return 204 No Content: la eliminación fue exitosa
     */
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long idUsuario) {
        usuarioService.eliminarUsuario(idUsuario);
        return ResponseEntity.noContent().build();
    }
}