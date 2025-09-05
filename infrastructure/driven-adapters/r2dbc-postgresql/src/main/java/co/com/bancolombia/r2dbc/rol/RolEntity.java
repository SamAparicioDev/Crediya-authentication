package co.com.bancolombia.r2dbc.rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("rol")
@Data
@NoArgsConstructor
@Builder(toBuilder = true)
@AllArgsConstructor
public class RolEntity {
    @Id
    private Long id;
    private String nombre;
    private String descripcion;
}
