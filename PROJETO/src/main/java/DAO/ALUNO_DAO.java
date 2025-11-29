/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author Arthur Fernandes
 */
import MODELO.ALUNO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ALUNO_DAO {
    public void Cadastrar(ALUNO OBJALUNO) {
        try {
            Connection conn = new CONEXAO_DAO().conectaBD();
            String sql = "INSERT INTO alunos (nome_aluno, idade_aluno, cpf_aluno, sexo_aluno, info_aluno) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setString(1, OBJALUNO.getNome_aluno());
            pstm.setInt(2, OBJALUNO.getIdade_aluno());
            pstm.setString(3, OBJALUNO.getCpf_aluno());
            pstm.setString(4, OBJALUNO.getSexo_aluno());
            pstm.setString(5, OBJALUNO.getInfo_aluno());
            
            pstm.execute();
            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar aluno: " + erro.getMessage());
        }
    }    
}
