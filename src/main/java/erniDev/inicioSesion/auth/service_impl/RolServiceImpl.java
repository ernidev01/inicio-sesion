package erniDev.inicioSesion.auth.service_impl;

import erniDev.inicioSesion.auth.dto.RolDto;
import erniDev.inicioSesion.auth.entity.Rol;
import erniDev.inicioSesion.auth.mapper.RolMapper;
import erniDev.inicioSesion.auth.repository.RolRepository;
import erniDev.inicioSesion.auth.service.RolService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de RolService.
 * Contiene la lógica de negocio para el CRUD de Roles,
 * delegando el acceso a datos a RolRepository (JPA)
 * y la conversión entidad <-> DTO a RolMapper.
 */
@Service
public class RolServiceImpl implements RolService {

    // Acceso a la base de datos para la entidad Rol (Spring Data JPA)
    private final RolRepository rolRepository;

    // Convierte entre la entidad Rol y su DTO (RolDto),
    // para no exponer la entidad directamente hacia afuera del service
    private final RolMapper rolMapper;

    /**
     * Inyección de dependencias por constructor.
     * Al haber un único constructor, Spring lo detecta automáticamente
     * y no es necesario anotarlo con @Autowired.
     * Esta forma de inyección es la recomendada porque:
     * - Hace las dependencias explícitas y obligatorias.
     * - Permite declarar los campos como "final" (inmutables).
     * - Facilita las pruebas unitarias (se pueden pasar mocks directamente).
     */
    public RolServiceImpl(RolRepository rolRepository, RolMapper rolMapper) {
        this.rolRepository = rolRepository;
        this.rolMapper = rolMapper;
    }

    /**
     * Obtiene todos los roles almacenados y los convierte a DTO.
     * findAll() trae las entidades desde la BD; luego se mapean una por una
     * con el stream, y toList() arma la lista final de DTOs.
     */
    @Override
    public List<RolDto> listarRoles() {
        return this.rolRepository.findAll().stream()
                .map(rolMapper::convertirRolDto)
                .toList();
    }

    /**
     * Busca un rol por su ID.
     * Si no existe, se lanza una excepción en vez de retornar null,
     * para evitar NullPointerException en quien consuma este método
     * y para mantener el mismo comportamiento que modificarRol/eliminarRol.
     */
    @Override
    public RolDto buscarRol(Long idRol) {
        Rol rol = this.rolRepository.findById(idRol)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        return rolMapper.convertirRolDto(rol);
    }

    /**
     * Modifica el nombre de un rol existente.
     * 1) Se busca el rol por ID (falla si no existe).
     * 2) Se actualiza el campo nombre con el valor recibido en el DTO.
     * 3) Se guarda el cambio (save() actualiza porque la entidad ya tiene ID).
     * 4) Se retorna el rol ya actualizado, convertido a DTO.
     */
    @Override
    public RolDto modificarRol(Long idRol, RolDto rolDto) {
        Rol rol = this.rolRepository.findById(idRol)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        rol.setNombre(rolDto.getNombre());

        Rol rolActualizado = this.rolRepository.save(rol);

        return rolMapper.convertirRolDto(rolActualizado);
    }

    /**
     * Crea un nuevo rol.
     * Se arma una entidad Rol nueva (sin ID, ya que se autogenera),
     * se guarda en la BD y se retorna convertida a DTO,
     * ya con el idRol asignado por la base de datos.
     */
    @Override
    public RolDto registrarRol(RolDto rolDto) {
        Rol rol = new Rol();
        rol.setNombre(rolDto.getNombre());

        Rol rolGuardado = this.rolRepository.save(rol);

        return rolMapper.convertirRolDto(rolGuardado);
    }

    /**
     * Elimina un rol de forma permanente.
     * Antes de eliminar, se valida que el rol exista (existsById),
     * para poder lanzar un error claro en vez de que JPA falle
     * silenciosamente o con una excepción menos descriptiva.
     */
    @Override
    public void eliminarRol(Long idRol) {
        if (!this.rolRepository.existsById(idRol)) {
            throw new RuntimeException("Rol no encontrado");
        }
        this.rolRepository.deleteById(idRol);
    }
}