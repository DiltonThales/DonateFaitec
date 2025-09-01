package com.donate.backend.main.main.port.service.user;


import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.port.service.crud.CrudService;

public interface UserService extends CrudService<UsuarioModel>, ReadByEmailService, UpdatePasswordService {
}
