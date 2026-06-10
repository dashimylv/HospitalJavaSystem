/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.udf.DTO;

/**
 *
 * @author DELL
 */
public class hospitalDTO {
    private long hosID;
    private String hosNome;
    private String hosEndereco;

    public long getHosID() {
        return hosID;
    }

    public void setHosID(long hosID) {
        this.hosID = hosID;
    }

    public String getHosNome() {
        return hosNome;
    }

    public void setHosNome(String hosNome) {
        this.hosNome = hosNome;
    }

    public String getHosEndereco() {
        return hosEndereco;
    }

    public void setHosEndereco(String hosEndereco) {
        this.hosEndereco = hosEndereco;
    }
}
