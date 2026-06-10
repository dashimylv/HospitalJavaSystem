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
public class TesteAlterarHospital {
    public static void main(String[ ] args) throws Exception
    {
        HospitalDAL dal = new HospitalDAL();
        hospitalDTO hospital = new hospitalDTO();
        hospital.setHosID(1);
        hospital.setHosNome("Javier Souto Maior");
        hospital.setHosEndereco("Rua Java 127 Ap 789");
        dal.alterarHospital(hospital);
        System.out.print("Hospital " + hospital.getHosNome() + " Alterado com sucesso!");
    }
}
