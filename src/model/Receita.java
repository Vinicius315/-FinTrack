package model;

import java.time.LocalDate;

public class Receita extends Transacao {
    
    public Receita(String descricao, double valor, LocalDate data) {
        super(descricao, valor, data);
    }

    public Receita(int id, String descricao, double valor, LocalDate data) {
        super(id, descricao, valor, data);
    }
    
    @Override
    public String getTipo() {
        return "RECEITA";
    }
}