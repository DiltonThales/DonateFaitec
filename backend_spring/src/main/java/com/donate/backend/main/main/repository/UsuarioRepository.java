package com.donate.backend.main.main.repository;

import com.donate.backend.main.main.domain.UsuarioModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public UsuarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<UsuarioModel> rowMapper = (rs, rowNum) -> {
        UsuarioModel usuario = new UsuarioModel();
        usuario.setId(rs.getInt("id"));
        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        usuario.setTelefone(rs.getString("telefone"));
        usuario.setCpf(rs.getString("cpf"));
        usuario.setDoadora(rs.getBoolean("doadora"));
        usuario.setReceptora(rs.getBoolean("receptora"));
        usuario.setProfissional(rs.getBoolean("profissional"));
        usuario.setLatitude(rs.getDouble("latitude"));
        usuario.setLongitude(rs.getDouble("longitude"));
        usuario.setDataCriacao(rs.getTimestamp("data_criacao").toLocalDateTime());
        return usuario;
    };

    public List<UsuarioModel> findAll() {
        String sql = "SELECT * FROM usuario";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<UsuarioModel> findById(int id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try {
            UsuarioModel usuario = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.ofNullable(usuario);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<UsuarioModel> findByEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        try {
            UsuarioModel usuario = jdbcTemplate.queryForObject(sql, rowMapper, email);
            return Optional.ofNullable(usuario);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<UsuarioModel> findByEmailOrCpf(String email, String cpf) {
        String sql = "SELECT * FROM usuario WHERE email = ? OR cpf = ?";
        try {
            UsuarioModel usuario = jdbcTemplate.queryForObject(sql, rowMapper, email, cpf);
            return Optional.ofNullable(usuario);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public UsuarioModel save(UsuarioModel usuario) {
        if (usuario.getId() == 0) { // ✅ Use 0 em vez de null
            String sql = "INSERT INTO usuario (nome, email, senha, telefone, cpf, doadora, receptora, " +
                    "profissional, latitude, longitude, data_criacao, cidade_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
            int id = jdbcTemplate.queryForObject(sql, int.class,
                    usuario.getNome(), usuario.getEmail(), usuario.getSenha(),
                    usuario.getTelefone(), usuario.getCpf(), usuario.getDoadora(),
                    usuario.getReceptora(), usuario.getProfissional(),
                    usuario.getLatitude(), usuario.getLongitude(),
                    java.sql.Timestamp.valueOf(usuario.getDataCriacao()),
                    usuario.getCidade().getId());
            usuario.setId(id);
        } else {
            // resto do código...
        }
        return usuario;
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public void updateLocation(int id, Double latitude, Double longitude) {
        String sql = "UPDATE usuario SET latitude = ?, longitude = ? WHERE id = ?";
        jdbcTemplate.update(sql, latitude, longitude, id);
    }

    public void updateProfile(int id, String nome, String telefone, String senha) {
        if (senha != null && !senha.isEmpty()) {
            String sql = "UPDATE usuario SET nome = ?, telefone = ?, senha = ? WHERE id = ?";
            jdbcTemplate.update(sql, nome, telefone, senha, id);
        } else {
            String sql = "UPDATE usuario SET nome = ?, telefone = ? WHERE id = ?";
            jdbcTemplate.update(sql, nome, telefone, id);
        }
    }
}