package model;

import java.time.LocalDate;

public abstract class Transacao {
	private String descricao;
	private double valor;
	private LocalDate data;
	
	public Transacao(String descricao, double valor, LocalDate data) {
		this.descricao=descricao;
		this.valor=valor;
		this.data=data;
	}
	
	 public String getDescricao() {
		 return descricao;
	 }
	 
	 public void setDescricao(String descricao) {
		 this.descricao=descricao;
		
	}
	
	 public double getValor() {
		 return valor;
	 }
	
	 public void setValor(double valor) {
		 this.valor=valor;
	 }
	 
	 public LocalDate getData() {
		 return data;
	 }
	
	 public abstract String getTipo();
	

	    @Override
	    public String toString() {
	        return String.format("[%s] %s - R$ %.2f - Data: %s", getTipo(), descricao, valor, data);
	    }
	
	
	
	
}




















