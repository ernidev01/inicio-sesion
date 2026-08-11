package erniDev.inicioSesion.auth.repository;

import erniDev.inicioSesion.auth.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import erniDev.inicioSesion.auth.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos para la entidad Rol.
 * <p>
 * Al extender JpaRepository<Rol, Long>, Spring Data JPA genera automáticamente
 * en tiempo de ejecución la implementación de operaciones CRUD básicas, sin
 * necesidad de escribir código: findAll(), findById(), save(), deleteById(),
 * existsById(), count(), etc. — todas las que ya usas en RolServiceImpl.
 * <p>
 * Parámetros genéricos:
 * - Rol: la entidad que maneja este repositorio
 * - Long: el tipo del ID (idRol) de esa entidad
 */
public interface RolRepository extends JpaRepository<Rol, Long> {
}