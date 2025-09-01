package com.donate.backend.main.main.port.dao.user;


import com.donate.backend.main.main.domain.UsuarioModel;
import com.donate.backend.main.main.port.dao.crud.CrudDao;

public interface UserDao extends CrudDao<UsuarioModel>, ReadByEmailDao, UpdatePasswordDao {
}
