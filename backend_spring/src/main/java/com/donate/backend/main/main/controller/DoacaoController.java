package com.donate.backend.main.main.controller;

import com.donate.backend.main.main.domain.BancoLeiteModel;
import com.donate.backend.main.main.domain.DoacaoModel;
import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.dto.DoacaoDto;
import com.donate.backend.main.main.service.BancoLeiteService;
import com.donate.backend.main.main.service.DoacaoService;
import com.donate.backend.main.main.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/doacoes")
@CrossOrigin(origins = "*")
public class DoacaoController {

    private final DoacaoService doacaoService;
    private final UsuarioService usuarioService;
    private final BancoLeiteService bancoLeiteService;

    public DoacaoController(DoacaoService doacaoService,
                            UsuarioService usuarioService,
                            BancoLeiteService bancoLeiteService) {
        this.doacaoService = doacaoService;
        this.usuarioService = usuarioService;
        this.bancoLeiteService = bancoLeiteService;
    }

    @GetMapping
    public List<DoacaoModel> buscarTodas() {
        return doacaoService.buscarTodos();
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<DoacaoModel> buscarPorUsuario(@PathVariable int idUsuario) { // ✅ MUDE para int
        return doacaoService.buscarPorUsuarioId(idUsuario);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoacaoModel> buscarPorId(@PathVariable int id) { // ✅ MUDE para int
        Optional<DoacaoModel> doacao = doacaoService.buscarPorId(id);
        return doacao.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DoacaoModel> criar(@RequestBody DoacaoDto dto) {
        DoacaoModel doacao = new DoacaoModel();

        String dataHoraStr = dto.getData_doacao() + "T" + dto.getHora_doacao();
        LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr);
        doacao.setDataDoacao(dataHora);

        doacao.setQuantidadeMl(dto.getQuantidade_ml());
        doacao.setStatus("pendente");

        BancoLeiteModel banco = bancoLeiteService.findById(dto.getId_bancos_de_leite().intValue()) // ✅ CONVERTE Long para int
                .orElseThrow(() -> new RuntimeException("Banco de leite não encontrado"));
        doacao.setBancoDeLeite(banco);

        UsuarioModel usuario = usuarioService.buscarPorId(dto.getId_usuario().intValue()) // ✅ CONVERTE Long para int
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        doacao.setUsuario(usuario);

        DoacaoModel salva = doacaoService.salvar(doacao);
        return ResponseEntity.ok(salva);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> atualizarStatus(@PathVariable int id, @RequestBody String novoStatus) {
        doacaoService.atualizarStatus(id, novoStatus.replace("\"", ""));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/reagendar")
    public ResponseEntity<Void> reagendar(@PathVariable int id, @RequestBody String novaData) {
        doacaoService.reagendar(id, LocalDateTime.parse(novaData.replace("\"", "")));
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable int id) { // ✅ MUDE para int
        doacaoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}