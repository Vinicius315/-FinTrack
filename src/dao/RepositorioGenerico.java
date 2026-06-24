package dao;
import java.util.ArrayList;
import java.util.List;

public class RepositorioGenerico<T> {
    private List<T> registros = new ArrayList<>();

    public void adicionar(T elemento) {
        registros.add(elemento);
    }

    public void remover(T elemento) {
        registros.remove(elemento);
    }

    public List<T> listarTodos() {
        return new ArrayList<>(registros);
    }

    public void adicionarVarios(List<? extends T> lista) {
        registros.addAll(lista);
    }
}