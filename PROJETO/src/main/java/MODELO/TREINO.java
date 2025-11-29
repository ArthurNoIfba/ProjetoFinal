/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author Arthur Fernandes
 */
public class TREINO {
    private int cod_treino;
    private int id_aluno;
    private String tipo_treino;
    private String exercicios;
    
    public TREINO(int id_aluno, String tipo_treino, String exercicios) {
        this.id_aluno = id_aluno;
        this.tipo_treino = tipo_treino;
        this.exercicios = exercicios;
    }

    
    public int getCod_treino() { return cod_treino; }
    public void setCod_treino(int cod_treino) { this.cod_treino = cod_treino; }
    public int getId_aluno() { return id_aluno; }
    public void setId_aluno(int id_aluno) { this.id_aluno = id_aluno; }
    public String getTipo_treino() { return tipo_treino; }
    public void setTipo_treino(String tipo_treino) { this.tipo_treino = tipo_treino; }
    public String getExercicios() { return exercicios; }
    public void setExercicios(String exercicios) { this.exercicios = exercicios; }    
}
