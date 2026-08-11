package erniDev.inicioSesion.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

// Mapea esta clase a la tabla "usuarios" en la base de datos
@Table(name = "usuarios")
// Constructor con todos los campos como parámetros
@AllArgsConstructor
// Constructor vacío, requerido por JPA
@NoArgsConstructor
// Genera getters, setters, toString(), equals() y hashCode() automáticamente
@Data
// Marca la clase como entidad JPA (tabla en base de datos)
@Entity
public class Usuario {

    // Clave primaria, autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    private String nombre;

    private String correo;

    // ⚠️ Ojo: guardar la contraseña en texto plano es un riesgo de seguridad.
    // Debería almacenarse encriptada/hasheada (ej. con BCrypt) antes de persistirla.
    private String password;

    // Indica si el usuario está activo o deshabilitado (baja lógica)
    private boolean activo;

    // Fecha y hora en la que se creó el usuario
    private LocalDateTime fechaCreacion ;

    // Relación muchos-a-uno: muchos usuarios pueden tener el mismo rol
    @ManyToOne
    // Especifica la columna de la tabla "usuarios" que actúa como llave foránea hacia "roles"
    @JoinColumn(name = "rol_id")
    private Rol rol;
}