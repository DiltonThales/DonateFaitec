package com.donate.backend.main.main.port.dao.crud;

public interface CreateDao<T> {
    int add(final T entity);
}
