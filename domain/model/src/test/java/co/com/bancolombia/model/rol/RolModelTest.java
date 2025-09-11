package co.com.bancolombia.model.rol;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RolModelTest {
    @Test
    void validarDatosRolTest(){
        Rol rol = new Rol(1L,"ADMIN","Administrador del sistema");
        Assertions.assertEquals(1L, rol.getId());
        Assertions.assertEquals("ADMIN", rol.getNombre());
        Assertions.assertEquals("Administrador del sistema", rol.getDescripcion());
    }
}
