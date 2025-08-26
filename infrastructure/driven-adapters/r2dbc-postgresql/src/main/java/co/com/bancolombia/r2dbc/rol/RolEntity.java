package co.com.bancolombia.r2dbc.rol;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "rol")
@Data
@NoArgsConstructor
public class RolEntity {
    @Id
    private Long id;
    private String nombre;
    private String descripcion;
}
