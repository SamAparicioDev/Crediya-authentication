package co.com.bancolombia.security;

import co.com.bancolombia.model.auth.Auth;
import co.com.bancolombia.model.auth.gateways.AuthRepository;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class LoginAuthAdapter implements AuthRepository {
    private final JwtUtils jwtUtils;
    private final ReactiveAuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    @Override
    public Mono<String> login(Auth auth) {
        return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        auth.getEmail(), auth.getPassword()
                )
        ).flatMap(authentication -> {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            return usuarioRepository.findByEmail(userDetails.getUsername())
                    .map(usuario -> {
                        List<String> roles = userDetails.getAuthorities()
                                .stream()
                                .map(GrantedAuthority::getAuthority)
                                .toList();

                        return jwtUtils.generateToken(
                                usuario.getEmail(),
                                roles,
                                usuario.getDocumentoIdentidad()
                        );
                    });
        });
    }

    @Override
    public boolean validateToken(String token) {
        return false;
    }
}
