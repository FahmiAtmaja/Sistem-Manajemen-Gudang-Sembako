package id.ac.kampus.sembako.dao;

import id.ac.kampus.sembako.entity.Sembako;
import java.util.List;

public interface SembakoDAO {
    void insert(Sembako s);
    List<Sembako> findAll();
    void update(Sembako s);
    void delete(int id);
}