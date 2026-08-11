package erniDev.inicioSesion.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Entity le indica a JPA/Hibernate que esta clase representa una tabla en la base de datos
@Entity
// Genera automáticamente un constructor con todos los atributos como parámetros
// (útil, por ejemplo, para pruebas o para crear instancias completas rápidamente)
@AllArgsConstructor
// Genera un constructor vacío (sin argumentos), requerido por JPA para
// poder instanciar la entidad al mapear resultados de la base de datos
@NoArgsConstructor
// Genera automáticamente los getters, setters, toString(), equals() y hashCode()
@Data
// Especifica el nombre de la tabla en la base de datos a la que se mapea esta entidad
@Table(name = "roles")
public class Rol {

    // @Id marca este campo como la clave primaria de la tabla
    @Id
    // Indica que el valor del ID se genera automáticamente en la base de datos
    // usando la estrategia IDENTITY (autoincremental), típica en MySQL/PostgreSQL
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRol;

    // Columna que almacena el nombre del rol (ej: "ADMIN", "USER", etc.)
    // Al no tener anotaciones extra, JPA la mapea por defecto a una columna
    // llamada "nombre" con tipo VARCHAR
    private String nombre;
}