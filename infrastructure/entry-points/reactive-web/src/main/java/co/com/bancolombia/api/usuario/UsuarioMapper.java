package co.com.bancolombia.api.usuario;

import co.com.bancolombia.model.usuario.Usuario;

public class UsuarioMapper {

    public static Usuario toUsuario(UsuarioDTO request){
        return Usuario.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .documentoIdentidad(request.getDocumentoIdentidad())
                .telefono(request.getTelefono())
                .rolId(request.getRolId())
                .salarioBase(request.getSalarioBase())
                .build();
    }

    public static UsuarioDTO toUsuarioDTO(Usuario usuario){
        return UsuarioDTO.builder()
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .documentoIdentidad(usuario.getDocumentoIdentidad())
                .telefono(usuario.getTelefono())
                .rolId(usuario.getRolId())
                .salarioBase(usuario.getSalarioBase()).build();
    }
}
