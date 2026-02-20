package org.example.zadanie1.repository;

import java.util.List;

public interface IRepository<T> extends AutoCloseable {
    boolean create(T obj);
    T read(long id);
    boolean update(T obj);
    boolean delete(long id);
    List<T> findAll();
}
