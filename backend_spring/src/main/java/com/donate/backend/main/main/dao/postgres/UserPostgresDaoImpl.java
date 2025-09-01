package com.donate.backend.main.main.dao.postgres;

import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.port.dao.user.UserDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;

public class UserPostgresDaoImpl implements UserDao {

    private static final Logger logger = Logger.getLogger(UserPostgresDaoImpl.class.getName());
    private final Connection connection;

    public UserPostgresDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int add(UsuarioModel entity) {
        String sql = "INSERT INTO usuario (senha, nome, email) VALUES (?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            connection.setAutoCommit(false);

            preparedStatement.setString(1, entity.getSenha());
            preparedStatement.setString(2, entity.getNome());
            preparedStatement.setString(3, entity.getEmail());

            preparedStatement.executeUpdate();

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt(1);
                    entity.setId(id);
                }
            }

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException("Erro ao fazer rollback", ex);
            }
            throw new RuntimeException("Erro ao adicionar usuário", e);
        }

        return entity.getId();
    }

    @Override
    public void remove(int id) { }

    @Override
    public UsuarioModel readByID(int id) { return null; }

    @Override
    public List<UsuarioModel> readAll() { return null; }

    @Override
    public void updateInformation(int id, UsuarioModel entity) { }

    @Override
    public UsuarioModel readByEmail(String email) { return null; }

    @Override
    public boolean updatePassword(int id, String newPassword) { return false; }
}
