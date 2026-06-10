/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.udf.Testes;

import br.edu.udf.DAL.HospitalDAL;
import br.edu.udf.DTO.hospitalDTO;

/**
 *
 * @author DELL
 */
public class TesteIncluirHospital {
    public static void main(String[] args) throws Exception
    {
        hospitalDTO hospital = new hospitalDTO();
        hospital.setHosNome("Fulano de Tal");
        hospital.setHosEndereco("Rua Java 15");
        HospitalDAL dal = new HospitalDAL();
        dal.incluirHospital(hospital);
        System.out.print("Hospital " + hospital.getHosNome() + " Cadastrado com sucesso!");
    }
}
