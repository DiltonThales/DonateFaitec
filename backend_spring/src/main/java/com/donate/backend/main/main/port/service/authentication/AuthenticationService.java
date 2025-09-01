package com.donate.backend.main.main.port.service.authentication;


import com.donate.backend.main.main.domain.UsuarioModel;

public interface AuthenticationService {
    UsuarioModel authentication(final String email, final String password);
}
