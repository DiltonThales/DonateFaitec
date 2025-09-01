package com.donate.backend.main.main.service;

import com.donate.backend.main.main.domain.CidadeModel;
import com.donate.backend.main.main.repository.CidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CidadeService {

    private final CidadeRepository cidadeRepository;

    public CidadeService(CidadeRepository cidadeRepository) {
        this.cidadeRepository = cidadeRepository;
    }

    public List<CidadeModel> findAll() {
        return cidadeRepository.findAll();
    }

    public Optional<CidadeModel> buscarPorId(int id) { // ✅ MUDE para int
        return cidadeRepository.findById(id);
    }

    public CidadeModel save(CidadeModel cidade) {
        return cidadeRepository.save(cidade);
    }

    public void delete(int id) { // ✅ MUDE para int
        cidadeRepository.deleteById(id);
    }
}