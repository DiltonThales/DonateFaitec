package com.donate.backend.main.main.port.dao.user;


import com.donate.backend.main.main.domain.UsuarioModel;

public interface ReadByEmailDao {
    UsuarioModel readByEmail(final String email);
}

