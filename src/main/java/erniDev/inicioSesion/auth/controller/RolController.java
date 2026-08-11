package erniDev.inicioSesion.auth.controller;

import erniDev.inicioSesion.auth.dto.RolDto;
import erniDev.inicioSesion.auth.service.RolService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolController {
    private final RolService rolService;

    // Inyección por constructor (Spring la detecta automáticamente
    // al haber un único constructor, sin necesidad de @Autowired)
    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    /**
     * GET /api/roles
     * Retorna la lista completa de roles.
     */
    @GetMapping
    public ResponseEntity<List<RolDto>> listarRoles() {
        List<RolDto> roles = rolService.listarRoles();
        return ResponseEntity.ok(roles);
    }

    /**
     * GET /api/roles/{idRol}
     * Busca y retorna un rol específico por su ID.
     */
    @GetMapping("/{idRol}")
    public ResponseEntity<RolDto> buscarRol(@PathVariable Long idRol) {
        RolDto rol = rolService.buscarRol(idRol);
        return ResponseEntity.ok(rol);
    }

    /**
     * POST /api/roles
     * Crea un nuevo rol a partir de los datos recibidos en el body.
     * Retorna 201 Created junto con el rol ya guardado (con su ID generado).
     */
    @PostMapping
    public ResponseEntity<RolDto> registrarRol(@RequestBody RolDto rolDto) {
        RolDto rolCreado = rolService.registrarRol(rolDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(rolCreado);
    }

    /**
     * PUT /api/roles/{idRol}
     * Modifica un rol existente, identificado por el ID en la URL.
     * El body solo necesita traer los datos a actualizar (ej. nombre).
     */
    @PutMapping("/{idRol}")
    public ResponseEntity<RolDto> modificarRol(@PathVariable Long idRol, @RequestBody RolDto rolDto) {
        RolDto rolActualizado = rolService.modificarRol(idRol, rolDto);
        return ResponseEntity.ok(rolActualizado);
    }

    /**
     * DELETE /api/roles/{idRol}
     * Elimina un rol de forma permanente.
     * Retorna 204 No Content si la eliminación fue exitosa.
     */
    @DeleteMapping("/{idRol}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Long idRol) {
        rolService.eliminarRol(idRol);
        return ResponseEntity.noContent().build();
    }
}
