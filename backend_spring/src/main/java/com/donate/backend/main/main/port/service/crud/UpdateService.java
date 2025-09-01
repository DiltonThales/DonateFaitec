package com.donate.backend.main.main.port.service.crud;

public interface UpdateService<T> {
    void  update(final int id, final T entity);
}
