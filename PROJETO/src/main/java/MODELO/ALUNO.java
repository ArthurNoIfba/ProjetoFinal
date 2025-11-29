/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author Arthur Fernandes
 */
public class ALUNO {
    private int cod_aluno;

    private String nome_aluno;
    private int idade_aluno;
    private String cpf_aluno;
    private String sexo_aluno;
    private String info_aluno;
    
    public ALUNO(String nome_aluno, int idade_aluno, String cpf_aluno, String sexo_aluno, String info_aluno) {
        this.nome_aluno = nome_aluno;
        this.idade_aluno = idade_aluno;
        this.cpf_aluno = cpf_aluno;
        this.sexo_aluno = sexo_aluno;
        this.info_aluno = info_aluno;
    }
    public int getCod_aluno() { return cod_aluno; }
    public void setCod_aluno(int cod_aluno) { this.cod_aluno = cod_aluno; }
    public String getNome_aluno() { return nome_aluno; }
    public void setNome_aluno(String nome_aluno) { this.nome_aluno = nome_aluno; }
    public int getIdade_aluno() { return idade_aluno; }
    public void setIdade_aluno(int idade_aluno) { this.idade_aluno = idade_aluno; }
    public String getCpf_aluno() { return cpf_aluno; }
    public void setCpf_aluno(String cpf_aluno) { this.cpf_aluno = cpf_aluno; }
    public String getSexo_aluno() { return sexo_aluno; }
    public void setSexo_aluno(String sexo_aluno) { this.sexo_aluno = sexo_aluno; }
    public String getInfo_aluno() { return info_aluno; }
    public void setInfo_aluno(String info_aluno) { this.info_aluno = info_aluno; }
}