package com.donate.backend.main.main.port.service.crud;

public interface CreateService<T> {
    int create(final  T entity);
}
