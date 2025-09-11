package co.com.bancolombia.config;

import co.com.bancolombia.model.auth.gateways.AuthRepository;
import co.com.bancolombia.model.rol.gateways.RolRepository;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import auth.AuthUseCase;
import co.com.bancolombia.usecase.usuario.RolUseCase;
import co.com.bancolombia.usecase.usuario.UsuarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import java.util.logging.Logger;
@Configuration
@ComponentScan(basePackages = "co.com.bancolombia.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

        @Bean
        public UsuarioUseCase usuarioUseCase(UsuarioRepository usuarioRepository){
            return new UsuarioUseCase(usuarioRepository);
        }

        @Bean
    public AuthUseCase authUseCase(AuthRepository authRepository, UsuarioRepository usuarioRepository){
            return new AuthUseCase(authRepository, usuarioRepository);
        }

        @Bean
        public RolUseCase rolUseCase(RolRepository rolRepository){
            return new RolUseCase(rolRepository);
        }

        @Bean
        public Logger logger() {
            return Logger.getLogger("AuthUseCaseLogger");
        }
}
