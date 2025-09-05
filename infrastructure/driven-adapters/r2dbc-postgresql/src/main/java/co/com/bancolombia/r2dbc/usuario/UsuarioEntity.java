package co.com.bancolombia.r2dbc.usuario;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("usuario")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder(toBuilder = true)
public class UsuarioEntity {
    @Id
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    @Column("documento_identidad")
    private Long documentoIdentidad;
    private String telefono;
    @Column("rol_id")
    private Long rolId;
    @Column("salario_base")
    private Double salarioBase;
    private String password;
}
