package co.com.bancolombia.model.auth;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AuthModelTest {
    @Test
    void validarDatosAuthTest(){
        Auth auth = new Auth("email@mail.com","password");
        Assertions.assertEquals("email@mail.com", auth.getEmail());
        Assertions.assertEquals("password", auth.getPassword());
    }
}
