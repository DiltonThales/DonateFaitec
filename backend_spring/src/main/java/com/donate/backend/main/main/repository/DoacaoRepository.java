package com.donate.backend.main.main.repository;

import com.donate.backend.main.main.domain.DoacaoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoacaoRepository extends JpaRepository<DoacaoModel, Long> {
    List<DoacaoModel> findByUsuarioId(Long idUsuario);
}
