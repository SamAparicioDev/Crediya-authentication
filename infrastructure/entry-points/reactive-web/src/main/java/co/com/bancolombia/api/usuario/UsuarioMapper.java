package co.com.bancolombia.api.usuario;

import co.com.bancolombia.model.usuario.Usuario;

public class UsuarioMapper {
    public static Usuario toUsuario(UsuarioDTO usuarioDTO) {
        return Usuario.builder()
                .documentoIdentidad(usuarioDTO.getDocumentoIdentidad())
                .nombre(usuarioDTO.getNombre())
                .apellido(usuarioDTO.getApellido())
                .email(usuarioDTO.getEmail())
                .salarioBase(usuarioDTO.getSalarioBase())
                .rolId(usuarioDTO.getRolId())
                .telefono(usuarioDTO.getTelefono())
                .password(usuarioDTO.getPassword())
                .build();
    }

    public static UsuarioResponse toUsuarioResponse(Usuario usuario) {
        return UsuarioResponse.builder()
                .documentoIdentidad(usuario.getDocumentoIdentidad())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .salarioBase(usuario.getSalarioBase())
                .rolId(usuario.getRolId())
                .telefono(usuario.getTelefono())
                .id(usuario.getId())
                .build();
    }

}
