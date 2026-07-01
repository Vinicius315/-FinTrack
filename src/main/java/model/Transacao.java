package model;

import java.time.LocalDate;

public abstract class Transacao {
    private int id; 
    private String descricao;
    private double valor;
    private LocalDate data;
    
    public Transacao(String descricao, double valor, LocalDate data) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }
    
    public Transacao(int id, String descricao, double valor, LocalDate data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public LocalDate getData() { return data; }
    
    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("[%s] ID: %d | %s - R$ %.2f - Data: %s", getTipo(), id, descricao, valor, data);
    }
}
















