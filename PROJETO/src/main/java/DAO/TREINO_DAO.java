/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author Arthur Fernandes
 */
import MODELO.TREINO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class TREINO_DAO {
    public void CadastrarTreino(TREINO OBJTREINO) {
        try {
            Connection conn = new CONEXAO_DAO().conectaBD();
            String sql = "INSERT INTO treino (id_aluno, tipo_treino, exercicios) VALUES (?, ?, ?)";
            
            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setInt(1, OBJTREINO.getId_aluno());
            pstm.setString(2, OBJTREINO.getTipo_treino());
            pstm.setString(3, OBJTREINO.getExercicios());
            
            pstm.execute();
            pstm.close();
            JOptionPane.showMessageDialog(null, "Treino cadastrado com sucesso!");
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar treino: " + erro.getMessage());
        }
    }
}