package com.donate.backend.main.main.controller;

import com.donate.backend.main.main.domain.CidadeModel;
import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.dto.AtualizarLocalizacaoDto;
import com.donate.backend.main.main.dto.AtualizarPerfilDto;
import com.donate.backend.main.main.dto.UsuarioDto;
import com.donate.backend.main.main.service.CidadeService;
import com.donate.backend.main.main.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final CidadeService cidadeService;

    public UsuarioController(UsuarioService usuarioService, CidadeService cidadeService) {
        this.usuarioService = usuarioService;
        this.cidadeService = cidadeService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioModel>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioModel> buscarPorId(@PathVariable int id) { // ✅ MUDE para int
        return usuarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email")
    public ResponseEntity<UsuarioModel> buscarPorEmail(@RequestParam String email) {
        return usuarioService.buscarPorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("cadastro")
    public ResponseEntity<UsuarioModel> salvar(@RequestBody UsuarioDto usuarioDto) {
        CidadeModel cidade = cidadeService.buscarPorId(usuarioDto.getIdCidade().intValue()) // ✅ CONVERTE Long para int
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada"));

        UsuarioModel usuario = new UsuarioModel();
        usuario.setNome(usuarioDto.getNome());
        usuario.setTelefone(usuarioDto.getTelefone());
        usuario.setSenha(usuarioDto.getSenha());
        usuario.setEmail(usuarioDto.getEmail());
        usuario.setCpf(usuarioDto.getCpf());
        usuario.setDoadora(usuarioDto.getDoadora());
        usuario.setReceptora(usuarioDto.getReceptora());
        usuario.setProfissional(usuarioDto.getProfissional());
        usuario.setLatitude(usuarioDto.getLatitude());
        usuario.setLongitude(usuarioDto.getLongitude());
        usuario.setCidade(cidade);

        UsuarioModel novoUsuario = usuarioService.salvar(usuario);
        return ResponseEntity.ok(novoUsuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) { // ✅ MUDE para int
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/localizacao")
    public ResponseEntity<Void> atualizarLocalizacao(
            @PathVariable int id, // ✅ MUDE para int
            @RequestBody AtualizarLocalizacaoDto dto) {
        usuarioService.atualizarLocalizacao(id, dto.getLatitude(), dto.getLongitude());
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/perfil")
    public ResponseEntity<Void> atualizarPerfil(
            @PathVariable int id, // ✅ MUDE para int
            @RequestBody AtualizarPerfilDto dto) {
        usuarioService.atualizarPerfil(id, dto);
        return ResponseEntity.noContent().build();
    }
}