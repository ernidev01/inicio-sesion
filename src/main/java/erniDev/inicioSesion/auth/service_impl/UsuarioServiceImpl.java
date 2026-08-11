package erniDev.inicioSesion.auth.service_impl;

import erniDev.inicioSesion.auth.dto.IniciarSesionDto;
import erniDev.inicioSesion.auth.dto.ListarUsuarioDto;
import erniDev.inicioSesion.auth.dto.UsuarioDto;
import erniDev.inicioSesion.auth.entity.Rol;
import erniDev.inicioSesion.auth.entity.Usuario;
import erniDev.inicioSesion.auth.exception.RolNoEncontradoException;
import erniDev.inicioSesion.auth.exception.UsuarioNoEncontradoException;
import erniDev.inicioSesion.auth.mapper.UsuarioMapper;
import erniDev.inicioSesion.auth.repository.RolRepository;
import erniDev.inicioSesion.auth.repository.UsuarioRepository;
import erniDev.inicioSesion.auth.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de UsuarioService.
 * Contiene la lógica de negocio para el login y el CRUD de Usuarios,
 * delegando el acceso a datos a los repositorios (JPA) y la conversión
 * entidad <-> DTO a UsuarioMapper.
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    // Inyección por constructor: Spring la detecta automáticamente
    // al haber un único constructor, sin necesidad de @Autowired.
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              RolRepository rolRepository,
                              UsuarioMapper usuarioMapper,
                              PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.usuarioMapper = usuarioMapper;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Valida las credenciales de acceso.
     * 1) Busca el usuario por correo (si no existe, se considera acceso inválido).
     * 2) Verifica que el usuario esté activo.
     * 3) Compara el password recibido (texto plano) contra el hash guardado,
     *    usando passwordEncoder.matches() — NUNCA se comparan strings directamente,
     *    ya que el password guardado está encriptado con BCrypt.
     */
    @Override
    public boolean iniciarSesion(IniciarSesionDto iniciarSesionDto) {
        return usuarioRepository.findByCorreo(iniciarSesionDto.getCorreo())
                .filter(Usuario::isActivo) // si no está activo, no se permite el acceso
                .map(usuario -> passwordEncoder.matches(iniciarSesionDto.getPassword(), usuario.getPassword()))
                .orElse(false); // usuario no encontrado o inactivo -> acceso denegado
    }

    /**
     * Registra un nuevo usuario.
     * 1) Busca el Rol indicado (falla con 404 si no existe).
     * 2) Encripta el password ANTES de armar la entidad (nunca se guarda en texto plano).
     * 3) Convierte el DTO a entidad, guarda, y retorna el usuario ya creado.
     */
    @Override
    public ListarUsuarioDto registrarUsuario(UsuarioDto usuarioDto) {
        Rol rol = rolRepository.findById(usuarioDto.getIdRol())
                .orElseThrow(() -> new RolNoEncontradoException(usuarioDto.getIdRol()));

        // Encripta el password recibido antes de pasarlo al mapper
        String passwordEncriptado = passwordEncoder.encode(usuarioDto.getPassword());
        usuarioDto.setPassword(passwordEncriptado);

        Usuario usuario = usuarioMapper.convertirEntidad(usuarioDto, rol);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return usuarioMapper.convertirListarUsuarioDto(usuarioGuardado);
    }

    /**
     * Retorna todos los usuarios en formato resumido (sin password),
     * listos para mostrarse en una tabla/listado.
     */
    @Override
    public List<ListarUsuarioDto> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuarioMapper::convertirListarUsuarioDto)
                .toList();
    }

    /**
     * Modifica los datos editables de un usuario existente (nombre, correo, rol).
     * El password NO se modifica aquí (ver nota en UsuarioMapper.actualizarEntidad).
     * 1) Busca el usuario a modificar (falla con 404 si no existe).
     * 2) Busca el nuevo Rol indicado (falla con 404 si no existe).
     * 3) Actualiza la entidad existente (conserva idUsuario y fechaCreacion originales).
     */
    @Override
    public ListarUsuarioDto modificarUsuario(Long idUsuario, UsuarioDto usuarioDto) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException(idUsuario));

        Rol rol = rolRepository.findById(usuarioDto.getIdRol())
                .orElseThrow(() -> new RolNoEncontradoException(usuarioDto.getIdRol()));

        usuarioMapper.actualizarEntidad(usuario, usuarioDto, rol);
        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        return usuarioMapper.convertirListarUsuarioDto(usuarioActualizado);
    }

    /**
     * Busca un usuario específico por su ID.
     * Lanza excepción (-> 404) si no existe, en vez de retornar null.
     */
    @Override
    public ListarUsuarioDto buscarUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException(idUsuario));
        return usuarioMapper.convertirListarUsuarioDto(usuario);
    }

    /**
     * Baja lógica: marca el usuario como inactivo (activo = false)
     * sin eliminar sus datos de la base de datos.
     * Un usuario inactivo no podrá iniciar sesión (ver iniciarSesion()).
     */
    @Override
    public void desactivarUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException(idUsuario));

        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    /**
     * Baja física: elimina el usuario de forma permanente de la base de datos.
     * Pensado para cuando el administrador decide borrarlo definitivamente
     * (en vez de solo desactivarlo).
     */
    @Override
    public void eliminarUsuario(Long idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new UsuarioNoEncontradoException(idUsuario);
        }
        usuarioRepository.deleteById(idUsuario);
    }
}