package co.com.bancolombia.r2dbc.rol;

import co.com.bancolombia.model.rol.Rol;

public class RolMapper {

    public static Rol toRol(RolEntity entity) {
        return Rol.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public static RolEntity toRolEntity(Rol rol) {
        return RolEntity.builder()
                .id(rol.getId())
                .nombre(rol.getNombre())
                .descripcion(rol.getDescripcion())
                .build();
    }
}