package co.com.bancolombia.api.usuario;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class UsuarioDTO {
    private String nombre;
    private String apellido;
    private String email;
    private Long documentoIdentidad;
    private String telefono;
    private Long rolId;
    private Double salarioBase;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
}