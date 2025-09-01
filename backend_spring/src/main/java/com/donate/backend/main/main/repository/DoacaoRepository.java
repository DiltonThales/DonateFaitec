package com.donate.backend.main.main.repository;

import com.donate.backend.main.main.domain.DoacaoModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class DoacaoRepository {

    private final JdbcTemplate jdbcTemplate;

    public DoacaoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<DoacaoModel> rowMapper = (rs, rowNum) -> {
        DoacaoModel doacao = new DoacaoModel();
        doacao.setId(rs.getInt("id"));
        doacao.setQuantidadeMl(rs.getInt("quantidade_ml"));
        doacao.setDataDoacao(rs.getTimestamp("data_doacao").toLocalDateTime());
        doacao.setStatus(rs.getString("status"));
        doacao.setDataCriacao(rs.getTimestamp("data_criacao").toLocalDateTime());

        // ✅ REMOVI o carregamento de relacionamentos para evitar o erro
        // Os relacionamentos serão carregados separadamente se necessário

        return doacao;
    };

    public List<DoacaoModel> findAll() {
        String sql = "SELECT * FROM doacao";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public List<DoacaoModel> findByUsuarioId(int idUsuario) {
        String sql = "SELECT * FROM doacao WHERE usuario_id = ?";
        return jdbcTemplate.query(sql, rowMapper, idUsuario);
    }

    public Optional<DoacaoModel> findById(int id) {
        String sql = "SELECT * FROM doacao WHERE id = ?";
        try {
            DoacaoModel doacao = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.ofNullable(doacao);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public DoacaoModel save(DoacaoModel doacao) {
        if (doacao.getId() == 0) {
            String sql = "INSERT INTO doacao (usuario_id, banco_leite_id, quantidade_ml, data_doacao, status, data_criacao) " +
                    "VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
            int id = jdbcTemplate.queryForObject(sql, int.class,
                    doacao.getUsuario().getId(),
                    doacao.getBancoDeLeite().getId(),
                    doacao.getQuantidadeMl(),
                    java.sql.Timestamp.valueOf(doacao.getDataDoacao()),
                    doacao.getStatus(),
                    java.sql.Timestamp.valueOf(doacao.getDataCriacao()));
            doacao.setId(id);
        } else {
            String sql = "UPDATE doacao SET usuario_id = ?, banco_leite_id = ?, quantidade_ml = ?, " +
                    "data_doacao = ?, status = ? WHERE id = ?";
            jdbcTemplate.update(sql,
                    doacao.getUsuario().getId(),
                    doacao.getBancoDeLeite().getId(),
                    doacao.getQuantidadeMl(),
                    java.sql.Timestamp.valueOf(doacao.getDataDoacao()),
                    doacao.getStatus(),
                    doacao.getId());
        }
        return doacao;
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM doacao WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}