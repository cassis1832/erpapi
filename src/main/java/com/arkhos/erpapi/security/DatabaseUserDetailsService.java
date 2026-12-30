package com.arkhos.erpapi.security;

import com.arkhos.erpapi.models.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public DatabaseUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new UsernameNotFoundException("Usuário sem senha cadastrada");
        }

        return User.withUsername(usuario.getEmail())
                .password(usuario.getSenha())
                .authorities(authoritiesFrom(usuario.getRoles()))
                .build();
    }

    private Collection<? extends GrantedAuthority> authoritiesFrom(String roles) {
        if (roles == null || roles.isBlank()) {
            return java.util.List.of();
        }

        return Arrays.stream(roles.split("[,;\\s]+"))
                .filter(role -> !role.isBlank())
                .map(role -> role.trim().toUpperCase(Locale.ROOT))
                .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                .map(SimpleGrantedAuthority::new)
                .toList();
    }
}
