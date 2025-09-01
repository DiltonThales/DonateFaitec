package com.donate.backend.main.main.repository;

import com.donate.backend.main.main.domain.BancoLeiteModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class BancoLeiteRepository {

    private final JdbcTemplate jdbcTemplate;

    public BancoLeiteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<BancoLeiteModel> rowMapper = (rs, rowNum) -> {
        BancoLeiteModel banco = new BancoLeiteModel();
        banco.setId(rs.getInt("id"));
        banco.setNome(rs.getString("nome"));
        banco.setEndereco(rs.getString("endereco"));
        banco.setTelefone(rs.getString("telefone"));
        banco.setLatitude(rs.getDouble("latitude"));
        banco.setLongitude(rs.getDouble("longitude"));
        return banco;
    };

    public Map<String, Object> buscarMaisProximo(double latitude, double longitude) {
        String sql = "SELECT *, (6371 * acos(cos(radians(?)) * cos(radians(latitude)) * " +
                "cos(radians(longitude) - radians(?)) + sin(radians(?)) * sin(radians(latitude)))) AS distancia " +
                "FROM bancos_de_leite ORDER BY distancia ASC LIMIT 1";
        return jdbcTemplate.queryForMap(sql, latitude, longitude, latitude);
    }

    public List<BancoLeiteModel> findAll() {
        String sql = "SELECT * FROM bancos_de_leite";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<BancoLeiteModel> findById(int id) { // ✅ int
        String sql = "SELECT * FROM bancos_de_leite WHERE id = ?";
        try {
            BancoLeiteModel banco = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.ofNullable(banco);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}