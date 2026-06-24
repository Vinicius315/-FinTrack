package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import factory.Conexao;
import model.Transacao;
import model.Receita;
import model.Despesa;
import model.TipoTransacao;

public class TransacaoDAO implements DAO<Transacao> {

    @Override
    public void salvar(Transacao transacao) {
        String sql = "INSERT INTO transacoes (descricao, valor, tipo, data_transacao) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, transacao.getDescricao());
            stmt.setDouble(2, transacao.getValor());
            stmt.setString(3, transacao.getTipo()); // Mantive a chamada direta do seu Model
            stmt.setDate(4, java.sql.Date.valueOf(transacao.getData())); 
            
            stmt.executeUpdate();
            System.out.println("Transação registrada com sucesso no Banco de Dados!");
            
        } catch (SQLException e) {
            System.err.println("Erro técnico ao salvar a transação no banco: " + e.getMessage());
        }
    }

    @Override
    public List<Transacao> buscarTodos() {
        List<Transacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM transacoes ORDER BY data_transacao DESC";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String descricao = rs.getString("descricao");
                double valor = rs.getDouble("valor");
                String tipoStr = rs.getString("tipo");
                java.time.LocalDate data = rs.getDate("data_transacao").toLocalDate(); 

                Transacao transacao;
                if (TipoTransacao.RECEITA.name().equals(tipoStr)) {
                    transacao = new Receita(id, descricao, valor, data);
                } else {
                    transacao = new Despesa(id, descricao, valor, data);
                }
                
                lista.add(transacao);
            }

        } catch (SQLException e) {
            System.err.println("Erro técnico ao listar as transações do banco: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public void remover(int id) {
        String sql = "DELETE FROM transacoes WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int lines = stmt.executeUpdate();
            
            if (lines > 0) {
                System.out.println("Transação com ID " + id + " removida permanentemente!");
            } else {
                System.out.println("Nenhuma transação encontrada com o ID " + id);
            }

        } catch (SQLException e) {
            System.err.println("Erro técnico ao deletar a transação do banco: " + e.getMessage());
        }
    }
}