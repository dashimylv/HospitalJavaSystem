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
public class TesteSelecionarHospitalPorID {
    public static void main(String[ ] args) throws Exception
{
        HospitalDAL dal = new HospitalDAL();
        hospitalDTO hospital = dal.selecionarHospitalPorID(1);
        System.out.println("Codigo: " + hospital.getHosID());
        System.out.println("Nome Hospital: " + hospital.getHosNome());
        System.out.println("Endereço: " + hospital.getHosEndereco());
}
}
