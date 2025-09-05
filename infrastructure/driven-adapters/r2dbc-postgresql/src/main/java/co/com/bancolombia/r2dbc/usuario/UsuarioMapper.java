package co.com.bancolombia.r2dbc.usuario;

import co.com.bancolombia.model.usuario.Usuario;

public class UsuarioMapper {

   public static UsuarioEntity toUsuarioEntity(Usuario usuario){
       return UsuarioEntity.builder()
               .documentoIdentidad(usuario.getDocumentoIdentidad())
               .nombre(usuario.getNombre())
               .apellido(usuario.getApellido())
               .email(usuario.getEmail())
               .telefono(usuario.getTelefono())
               .rolId(usuario.getRolId())
               .salarioBase(usuario.getSalarioBase())
               .password(usuario.getPassword())
               .build();
   }
   public static Usuario toUsuario(UsuarioEntity usuarioEntity){
       return Usuario.builder()
               .id(usuarioEntity.getId())
               .documentoIdentidad(usuarioEntity.getDocumentoIdentidad())
               .nombre(usuarioEntity.getNombre())
               .apellido(usuarioEntity.getApellido())
               .email(usuarioEntity.getEmail())
               .telefono(usuarioEntity.getTelefono())
               .rolId(usuarioEntity.getRolId())
               .salarioBase(usuarioEntity.getSalarioBase())
               .password(usuarioEntity.getPassword())
               .build();
   }

}
