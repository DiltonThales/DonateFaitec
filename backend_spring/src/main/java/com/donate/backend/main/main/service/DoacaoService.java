package com.donate.backend.main.main.service;

import com.donate.backend.main.main.domain.DoacaoModel;
import com.donate.backend.main.main.repository.DoacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DoacaoService {

    private final DoacaoRepository doacaoRepository;

    public DoacaoService(DoacaoRepository doacaoRepository) {
        this.doacaoRepository = doacaoRepository;
    }

    public List<DoacaoModel> buscarTodos() {
        return doacaoRepository.findAll();
    }

    public List<DoacaoModel> buscarPorUsuarioId(int idUsuario) { // ✅ MUDE para int
        return doacaoRepository.findByUsuarioId(idUsuario);
    }

    public Optional<DoacaoModel> buscarPorId(int id) { // ✅ MUDE para int
        return doacaoRepository.findById(id);
    }

    public DoacaoModel salvar(DoacaoModel doacao) {
        return doacaoRepository.save(doacao);
    }

    public void excluir(int id) { // ✅ MUDE para int
        doacaoRepository.deleteById(id);
    }

    public void atualizarStatus(int id, String novoStatus) { // ✅ MUDE para int
        Optional<DoacaoModel> optional = doacaoRepository.findById(id);
        if (optional.isPresent()) {
            DoacaoModel doacao = optional.get();
            doacao.setStatus(novoStatus);
            doacaoRepository.save(doacao);
        }
    }

    public void reagendar(int id, LocalDateTime novaDataHora) { // ✅ MUDE para int
        Optional<DoacaoModel> optional = doacaoRepository.findById(id);
        if (optional.isPresent()) {
            DoacaoModel doacao = optional.get();
            doacao.setDataDoacao(novaDataHora);
            doacao.setStatus("reagendado");
            doacaoRepository.save(doacao);
        }
    }
}