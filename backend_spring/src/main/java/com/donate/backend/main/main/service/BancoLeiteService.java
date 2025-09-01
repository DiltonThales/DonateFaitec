package com.donate.backend.main.main.service;

import com.donate.backend.main.main.domain.BancoLeiteModel;
import com.donate.backend.main.main.repository.BancoLeiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class BancoLeiteService {

    private final BancoLeiteRepository bancoLeiteRepository;

    public BancoLeiteService(BancoLeiteRepository bancoLeiteRepository) {
        this.bancoLeiteRepository = bancoLeiteRepository;
    }

    public Map<String, Object> buscarBancoMaisProximo(double latitude, double longitude) {
        return bancoLeiteRepository.buscarMaisProximo(latitude, longitude);
    }

    public List<BancoLeiteModel> listarTodos() {
        return bancoLeiteRepository.findAll();
    }

    public Optional<BancoLeiteModel> findById(int id) {
        return bancoLeiteRepository.findById(id);
    }
}