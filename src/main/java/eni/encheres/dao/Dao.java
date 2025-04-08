package eni.encheres.dao;

import java.util.List;

public interface Dao<T> {
    T read(long id);
    List<T> findAll();
}
