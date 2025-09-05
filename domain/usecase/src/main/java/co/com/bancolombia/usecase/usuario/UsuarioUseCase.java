package co.com.bancolombia.usecase.usuario;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import co.com.bancolombia.usecase.usuario.exceptions.CampoMalformadoException;
import co.com.bancolombia.usecase.usuario.exceptions.CampoVacioUsuarioException;
import co.com.bancolombia.usecase.usuario.exceptions.EmailExistenteUsuarioException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public Mono<Usuario> guardarUsuario(Usuario usuario) {
        return validarUsuario(usuario)
                .flatMap(valid -> usuarioRepository.saveUser(usuario));
    }
    public Flux<Usuario> listarUsuarios() {
        return usuarioRepository.findAllUsers();
    }

    public Mono<Usuario> obtenerUsuarioPorDocumento(Long documento) {
        return usuarioRepository.findByDocumento(documento);
    }

    public Mono<Usuario> validarUsuario(Usuario usuario) {
       if(usuario.getNombre() == null || usuario.getNombre().isEmpty() || usuario.getNombre().isBlank()){
           throw new CampoVacioUsuarioException("El campo nombre no puede estar vacio");
       }
        if(usuario.getApellido() == null ||usuario.getApellido().isEmpty() || usuario.getApellido().isBlank()){
            throw new CampoVacioUsuarioException("El campo apellido no puede estar vacio");
        }
        if(usuario.getEmail() == null ||usuario.getEmail().isEmpty() || usuario.getEmail().isBlank()){
            throw new CampoVacioUsuarioException("El campo email no puede estar vacio");
        }
        if(usuario.getDocumentoIdentidad() == null){
            throw new CampoVacioUsuarioException("El campo documento de identidad no puede estar vacio");
        }
        if(usuario.getTelefono() == null){
            throw new CampoVacioUsuarioException("El campo telefono no puede estar vacio");
        }
        if(usuario.getRolId() == null){
            throw new CampoVacioUsuarioException("El campo rolId no puede estar vacio");
        }
        if(usuario.getSalarioBase() == null){
            throw new CampoVacioUsuarioException("El campo salario base no puede estar vacio");
        }
        if(usuario.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\\\.[A-Za-z]{2,6}$")){
            throw new CampoMalformadoException("El campo email no tiene el formato correcto");
        }

        if(usuario.getSalarioBase() < 0 || usuario.getSalarioBase() > 15000000){
            throw new CampoMalformadoException("El salario base debe estar entre 0 y 15.000.000");
        }
        return usuarioRepository.existsByEmail(usuario.getEmail())
                .flatMap(existe -> {
                    if (existe) {
                        return Mono.error(new EmailExistenteUsuarioException(
                                "El usuario con email " + usuario.getEmail() + " ya existe."));
                    }
                    return Mono.just(usuario);
                });
       }
}
