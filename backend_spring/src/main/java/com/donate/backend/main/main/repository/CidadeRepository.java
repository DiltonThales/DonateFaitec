package com.donate.backend.main.main.repository;

import com.donate.backend.main.main.domain.CidadeModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CidadeRepository {

    private final JdbcTemplate jdbcTemplate;

    public CidadeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<CidadeModel> rowMapper = (rs, rowNum) -> {
        CidadeModel cidade = new CidadeModel();
        cidade.setId(rs.getInt("id"));
        cidade.setNome(rs.getString("nome"));
        cidade.setEstado(rs.getString("estado"));
        return cidade;
    };

    public List<CidadeModel> findAll() {
        String sql = "SELECT * FROM cidade";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<CidadeModel> findById(int id) { // ✅ MUDEI para int
        String sql = "SELECT * FROM cidade WHERE id = ?";
        try {
            CidadeModel cidade = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.ofNullable(cidade);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public CidadeModel save(CidadeModel cidade) {
        if (cidade.getId() == 0) {
            String sql = "INSERT INTO cidade (nome, estado) VALUES (?, ?) RETURNING id";
            int id = jdbcTemplate.queryForObject(sql, Integer.class, cidade.getNome(), cidade.getEstado());
            cidade.setId(id);
        } else {
            String sql = "UPDATE cidade SET nome = ?, estado = ? WHERE id = ?";
            jdbcTemplate.update(sql, cidade.getNome(), cidade.getEstado(), cidade.getId());
        }
        return cidade;
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM cidade WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}