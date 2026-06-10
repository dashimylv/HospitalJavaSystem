/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.udf.Testes;

import br.edu.udf.DAL.HospitalDAL;

/**
 *
 * @author DELL
 */
public class TesteExcluirCliente {
    public static void main(String[ ] args) throws Exception
    {
        HospitalDAL dal = new HospitalDAL();
        dal.excluirHospital(1);
        System.out.print("Hospital Excluído com sucesso!");
    }
}
