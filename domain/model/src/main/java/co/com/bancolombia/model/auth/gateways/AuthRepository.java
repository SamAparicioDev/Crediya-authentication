package co.com.bancolombia.model.auth.gateways;

import co.com.bancolombia.model.auth.Auth;
import reactor.core.publisher.Mono;


public interface AuthRepository {
    Mono<String> login(Auth auth);
    boolean validateToken(String token);
}
