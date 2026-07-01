package dao;
import java.util.List;

public interface DAO<T> {
    void salvar(T entidade);
    List<T> buscarTodos();
    void remover(int id);
}