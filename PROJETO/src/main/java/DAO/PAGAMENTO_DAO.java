/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author Arthur Fernandes
 */
import MODELO.PAGAMENTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class PAGAMENTO_DAO {

    public void cadastrarPagamento(PAGAMENTO OBJPAGAMENTO) {
        try {
            Connection conn = new CONEXAO_DAO().conectaBD();
            String sql = "INSERT INTO pagamentos (id_aluno, valor, data_vencimento, status_pagamento) VALUES (?, ?, ?, ?)";

            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setInt(1, OBJPAGAMENTO.getId_aluno());
            pstm.setDouble(2, OBJPAGAMENTO.getValor());
            pstm.setString(3, OBJPAGAMENTO.getData_vencimento());
            pstm.setString(4, OBJPAGAMENTO.getStatus_pagamento());

            pstm.execute();
            pstm.close();
            JOptionPane.showMessageDialog(null, "Pagamento cadastrado com sucesso!");

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar pagamento: " + erro.getMessage());
        }
    }
}
