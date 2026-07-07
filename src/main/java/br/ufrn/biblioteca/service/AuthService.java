package br.ufrn.biblioteca.service;

import br.ufrn.biblioteca.dto.LoginRequestDTO;
import br.ufrn.biblioteca.dto.LoginResponseDTO;
import br.ufrn.biblioteca.entity.Usuario;
import br.ufrn.biblioteca.exception.InvalidCredentialsException;
import br.ufrn.biblioteca.repository.UsuarioRepository;
import br.ufrn.biblioteca.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, JwtTokenProvider jwtTokenProvider, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByUsername(dto.getUsername())
            .orElseThrow(() -> new InvalidCredentialsException("Credenciais inválidas"));

        if (!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            throw new InvalidCredentialsException("Credenciais inválidas");
        }

        String token = jwtTokenProvider.generateToken(usuario.getUsername(), usuario.getRole());
        return new LoginResponseDTO(token);
    }
}