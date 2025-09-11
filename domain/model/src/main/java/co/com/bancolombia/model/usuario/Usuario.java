package co.com.bancolombia.model.usuario;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Usuario {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private Long documentoIdentidad;
    private String telefono;
    private Long rolId;
    private Double salarioBase;
    private String password;


}
