package dao;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Receita;
import model.Despesa;
import model.Transacao;

public class FinTrackTest {

    private RepositorioGenerico<Transacao> repositorio;

    @BeforeEach
    public void setUp() {
        repositorio = new RepositorioGenerico<>();
    }

    @AfterEach
    public void tearDown() {
        repositorio = null;
    }

    @Test
    public void testInsercaoECalculoDeSaldo() {
        Transacao r1 = new Receita("Salário", 3000.0, LocalDate.now());
        Transacao d1 = new Despesa("Aluguel", 1200.0, LocalDate.now());

        // Testando os métodos do seu RepositorioGenerico (Generics)
        repositorio.adicionar(r1);
        repositorio.adicionar(d1);

        List<Transacao> lista = repositorio.listarTodos();
        
        assertEquals(2, lista.size(), "O repositório deve conter 2 transações.");
        
        double saldo = 0;
        for (Transacao t : lista) {
            if ("RECEITA".equals(t.getTipo())) {
                saldo += t.getValor();
            } else {
                saldo -= t.getValor();
            }
        }
        
        assertEquals(1800.0, saldo, 0.001, "O saldo calculado deve ser exatamente 1800.00");
    }

    @Test
    public void testRemocaoDeTransacao() {
        Transacao r1 = new Receita("Freelance", 500.0, LocalDate.now());
        repositorio.adicionar(r1);
        
        repositorio.remover(r1);
        
        assertTrue(repositorio.listarTodos().isEmpty(), "O repositório deve ficar vazio após a remoção.");
    }
}