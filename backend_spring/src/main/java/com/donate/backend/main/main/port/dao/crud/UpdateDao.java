package com.donate.backend.main.main.port.dao.crud;

public interface UpdateDao<T> {
    void updateInformation(final int id, final T entity);
}
