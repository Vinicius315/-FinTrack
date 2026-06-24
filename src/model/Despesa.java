package model;

import java.time.LocalDate;

public class Despesa extends Transacao {
    
    public Despesa(String descricao, double valor, LocalDate data) {
        super(descricao, valor, data);
    }

    public Despesa(int id, String descricao, double valor, LocalDate data) {
        super(id, descricao, valor, data);
    }
  
    @Override
    public String getTipo() {
        return "DESPESA";
    }
}