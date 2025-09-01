package com.donate.backend.main.main.service;

import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.dto.AtualizarPerfilDto;
import com.donate.backend.main.main.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioModel usuario = usuarioRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        return new org.springframework.security.core.userdetails.User(
                usuario.getEmail(),
                usuario.getSenha(),
                new ArrayList<>()
        );
    }

    public List<UsuarioModel> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<UsuarioModel> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public UsuarioModel salvar(UsuarioModel usuario) {
        if (usuario.getDataCriacao() == null) {
            usuario.setDataCriacao(LocalDateTime.now());
        }
        String senhaCriptografada = passwordEncoder.encode(usuario.getSenha());
        usuario.setSenha(senhaCriptografada);
        return usuarioRepository.save(usuario);
    }

    public void deletar(int id) {
        usuarioRepository.deleteById(id);
    }

    public Optional<UsuarioModel> buscarPorId(int id) {
        return usuarioRepository.findById(id);
    }

    public Optional<UsuarioModel> buscarPorEmailOuCpf(String email, String cpf) {
        return usuarioRepository.findByEmailOrCpf(email, cpf);
    }

    public void atualizarLocalizacao(int id, Double latitude, Double intitude) {
        usuarioRepository.updateLocation(id, latitude, intitude);
    }

    public void atualizarPerfil(int id, AtualizarPerfilDto dto) {
        Optional<UsuarioModel> optionalUsuario = usuarioRepository.findById(id);
        if (optionalUsuario.isEmpty()) {
            throw new RuntimeException("Usuário não encontrado");
        }

        UsuarioModel usuario = optionalUsuario.get();
        String novaSenha = null;

        if (dto.getNovaSenha() != null && !dto.getNovaSenha().isBlank()) {
            if (dto.getSenhaAntiga() == null || dto.getSenhaAntiga().isBlank()) {
                throw new RuntimeException("Senha antiga é necessária para trocar a senha");
            }

            if (!passwordEncoder.matches(dto.getSenhaAntiga(), usuario.getSenha())) {
                throw new RuntimeException("Senha antiga incorreta");
            }

            novaSenha = passwordEncoder.encode(dto.getNovaSenha());
        }

        usuarioRepository.updateProfile(id, dto.getNome(), dto.getTelefone(), novaSenha);
    }
}