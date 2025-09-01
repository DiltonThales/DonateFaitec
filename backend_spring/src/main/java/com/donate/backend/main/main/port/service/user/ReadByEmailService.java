package com.donate.backend.main.main.port.service.user;


import com.donate.backend.main.main.domain.UsuarioModel;

public interface ReadByEmailService {
    UsuarioModel findByEmail(final String email);
}
