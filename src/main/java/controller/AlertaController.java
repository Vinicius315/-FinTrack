package controller;

import java.time.LocalDate;
import java.util.List;
import dao.TransacaoDAO;
import model.Despesa;
import model.Receita;
import model.Transacao;
import exception.SaldoInsuficiente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AlertaController {

    @FXML
    private TextField txtDescricao;
    @FXML
    private TextField txtValor;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private DatePicker dpData;
    @FXML
    private Button btnSalvar;
    @FXML
    private Button btnRemover;
    @FXML
    private Label lblSaldo;

    @FXML
    private TableView<Transacao> tabelaTransacoes;
    @FXML
    private TableColumn<Transacao, LocalDate> colData;
    @FXML
    private TableColumn<Transacao, String> colDescricao;
    @FXML
    private TableColumn<Transacao, Double> colValor;
    @FXML
    private TableColumn<Transacao, String> colTipo;

    private TransacaoDAO transacaoDAO = new TransacaoDAO();
    private ObservableList<Transacao> obsTransacoes;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("RECEITA", "DESPESA");
        dpData.setValue(LocalDate.now());

        // 2. Mapear as colunas da tabela com os atributos da classe Transacao
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        // 3. Carregar os dados iniciais do MySQL para a tabela
        atualizarTela();
    }

    @FXML
    private void handleBotaoSalvar() {
        try {
            if (txtDescricao.getText().trim().isEmpty() || txtValor.getText().trim().isEmpty() || cbTipo.getValue() == null) {
                System.out.println("Erro: Preencha todos os campos obrigatórios.");
                return;
            }

            String descricao = txtDescricao.getText();
            double valor = Double.parseDouble(txtValor.getText());
            String tipo = cbTipo.getValue();
            LocalDate data = dpData.getValue();

            if (valor < 0) {
                System.out.println("Erro: O valor não pode ser negativo.");
                return;
            }

            // Regra de Negócio: Validar Saldo Insuficiente para Despesas
            if ("DESPESA".equals(tipo)) {
                double saldoAtual = calcularSaldoAtual();
                if (valor > saldoAtual) {
                    throw new SaldoInsuficiente("Saldo insuficiente! Você não pode gastar mais do que possui.");
                }
            }

            Transacao transacao;
            if ("RECEITA".equals(tipo)) {
                transacao = new Receita(descricao, valor, data);
            } else {
                transacao = new Despesa(descricao, valor, data);
            }

            // Salvar no Banco via JDBC
            transacaoDAO.salvar(transacao);
            
            // Atualizar os componentes visuais
            atualizarTela();
            limparFormulario();
            System.out.println("Transação cadastrada com sucesso!");

        } catch (NumberFormatException e) {
            System.out.println("Erro: O valor digitado deve ser um número válido.");
        } catch (SaldoInsuficiente e) {
            System.out.println("Erro de Negócio: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    @FXML
    private void handleBotaoRemover() {
        Transacao selecionada = tabelaTransacoes.getSelectionModel().getSelectedItem();
        
        if (selecionada == null) {
            System.out.println("Aviso: Selecione uma transação na tabela para remover.");
            return;
        }

        try {
            transacaoDAO.remover(selecionada.getId());
            
            System.out.println("Transação removida do banco com sucesso: " + selecionada.getDescricao());
            
            tabelaTransacoes.getSelectionModel().clearSelection();
            
            atualizarTela();
            
        } catch (Exception e) {
            System.out.println("Erro ao remover do banco de dados: " + e.getMessage());
        }
    }

    private void atualizarTela() {
        // Buscar dados atualizados do MySQL
        List<Transacao> listaDoBanco = transacaoDAO.buscarTodos();
        obsTransacoes = FXCollections.observableArrayList(listaDoBanco);
        
        // Injetar os dados na tabela do JavaFX
        tabelaTransacoes.setItems(obsTransacoes);

        // Atualizar o placar de Saldo Atual na Interface
        double saldo = calcularSaldoAtual();
        lblSaldo.setText(String.format("R$ %.2f", saldo));
        if (saldo >= 0) {
            lblSaldo.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        } else {
            lblSaldo.setStyle("-fx-text-fill: #c0392b; -fx-font-weight: bold;");
        }
    }

    private double calcularSaldoAtual() {
        double receitas = 0;
        double despesas = 0;
        if (obsTransacoes != null) {
            for (Transacao t : obsTransacoes) {
                if ("RECEITA".equals(t.getTipo())) {
                    receitas += t.getValor();
                } else if ("DESPESA".equals(t.getTipo())) {
                    despesas += t.getValor();
                }
            }
        }
        return receitas - despesas;
    }

    private void limparFormulario() {
        txtDescricao.clear();
        txtValor.clear();
        cbTipo.getSelectionModel().clearSelection();
        dpData.setValue(LocalDate.now());
    }
}