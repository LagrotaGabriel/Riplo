package br.com.ripplo.infrastructure.security.user.services;

import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.adapters.output.repository.jpa.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioJpaRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<UsuarioEntity> usuario = usuarioRepository.findByEmail(email);

        if (usuario.isPresent()) {
            return new LoginUser(
                    usuario.get().getId(),
                    usuario.get().getEmail(),
                    usuario.get().getPassword()
            );
        }
        throw new UsernameNotFoundException("User not found");
    }
}