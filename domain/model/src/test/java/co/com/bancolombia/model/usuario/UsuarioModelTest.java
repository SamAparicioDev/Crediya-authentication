package co.com.bancolombia.model.usuario;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioModelTest {
    @Test
    void validarUsuarioDatosTest() {
        Usuario usuario = new Usuario(1L, "Jhon", "Papa", "jhonpa@mail.com", 1234567890L, "3001234567", 2L, 2500000.0, "password");
        Assertions.assertEquals(1L, usuario.getId());
        Assertions.assertEquals(1L, usuario.getId());
        Assertions.assertEquals("Jhon", usuario.getNombre());
        Assertions.assertEquals("Papa", usuario.getApellido());
        Assertions.assertEquals("jhonpa@mail.com", usuario.getEmail());
        Assertions.assertEquals("password", usuario.getPassword());
        Assertions.assertEquals("3001234567", usuario.getTelefono());
        Assertions.assertEquals(2L, usuario.getRolId());
        Assertions.assertEquals(2500000.0, usuario.getSalarioBase());
    }

}
