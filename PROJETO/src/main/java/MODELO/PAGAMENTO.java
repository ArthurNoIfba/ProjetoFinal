/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author Arthur Fernandes
 */
import java.util.Date;

public class PAGAMENTO {

    private int cod_pagamento;
    private int id_aluno;
    private double valor;
    private String data_vencimento;
    private String status_pagamento;
    
    public PAGAMENTO(int id_aluno, double valor, String data_vencimento, String status_pagamento) {
        this.id_aluno = id_aluno;
        this.valor = valor;
        this.data_vencimento = data_vencimento;
        this.status_pagamento = status_pagamento;
    }
    

    public int getCod_pagamento() {
        return cod_pagamento;
    }

    public void setCod_pagamento(int cod_pagamento) {
        this.cod_pagamento = cod_pagamento;
    }

    public int getId_aluno() {
        return id_aluno;
    }

    public void setId_aluno(int id_aluno) {
        this.id_aluno = id_aluno;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData_vencimento() {
        return data_vencimento;
    }

    public void setData_vencimento(String data_vencimento) {
        this.data_vencimento = data_vencimento;
    }

    public String getStatus_pagamento() {
        return status_pagamento;
    }

    public void setStatus_pagamento(String status_pagamento) {
        this.status_pagamento = status_pagamento;
    }
}
