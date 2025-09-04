package br.com.ripplo.infrastructure.security.user.services;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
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

            if (StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL.equals(usuario.get().getStatusConta())) {
                // TODO LANÇAR EXCEPTION CUSTOMIZADA. IMPLEMENTAR LOGS
                throw new IllegalArgumentException("O usuário não verificou o e-mail.");
            }

            return new LoginUser(
                    usuario.get().getId(),
                    usuario.get().getEmail(),
                    usuario.get().getSenha()
            );
        }
        throw new UsernameNotFoundException("User not found");
    }
}