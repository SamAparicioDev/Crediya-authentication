package co.com.bancolombia.security;

import co.com.bancolombia.model.rol.gateways.RolRepository;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomUserDetails implements ReactiveUserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return usuarioRepository.findByEmail(username)
                .switchIfEmpty(Mono.error(new UsernameNotFoundException("Usuario no encontrado: " + username)))
                .flatMap(usuario ->
                        rolRepository.findById(usuario.getRolId())
                                .switchIfEmpty(Mono.error(new RuntimeException("Rol no encontrado: " + usuario.getRolId())))
                                .map(rol -> new User(
                                        usuario.getEmail(),
                                        usuario.getPassword(),
                                        List.of(new SimpleGrantedAuthority("ROLE_" + rol.getNombre()))
                                )));
    }
}