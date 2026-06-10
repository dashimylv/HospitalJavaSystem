/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.udf.DAL;

import br.edu.udf.DTO.hospitalDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class HospitalDAL extends ConexaoMySQL {
    //Método para incluir um hospital na tabela hospital
    public void incluirHospital(hospitalDTO hospital) throws Exception
    {
        //Prepara a conexão com o MySQL
        abrirBD();
        SQL = "INSERT INTO hospital (hosNome, hosEndereco) VALUES (?, ?)";
        ps = con.prepareStatement(SQL);
        //Busca os valores da classe ClienteDTO
        ps.setString(1, hospital.getHosNome());
        ps.setString(2, hospital.getHosEndereco());
        ps.execute();
        fecharBD();
    }
    public hospitalDTO selecionarHospitalPorID(Integer hosID) throws Exception
    {
        abrirBD();
        SQL = "SELECT * FROM hospital WHERE hosID = ?";
        ps = con.prepareStatement(SQL);
        ps.setInt(1, hosID);
        rs = ps.executeQuery();
        hospitalDTO hospital = new hospitalDTO();
        if(rs.next())
        {
            hospital.setHosID(rs.getInt("HosID"));
            hospital.setHosNome(rs.getString("HosNome"));
            hospital.setHosEndereco(rs.getString("HosEndereco"));
            fecharBD();
        }
        return hospital;
    }
    public List selecionarListaHospital() throws Exception
    {
        abrirBD();
        SQL = "SELECT * FROM hospital ORDER BY HosNome";
        ps = con.prepareStatement(SQL);
        rs = ps.executeQuery();
        List listaHospital = new ArrayList();
        while(rs.next())
        {
        hospitalDTO hospital = new hospitalDTO();
        hospital.setHosID(rs.getInt("HosID"));
        hospital.setHosNome(rs.getString("HosNome"));
        hospital.setHosEndereco(rs.getString("HosEndereco"));
        listaHospital.add(hospital);
        }
        fecharBD();
        return listaHospital;
    }
    public void alterarHospital(hospitalDTO hospital) throws Exception
    {
        abrirBD();
        SQL = "UPDATE hospital SET HosNome = ?, HosEndereco = ? WHERE HosID =?";
        ps = con.prepareStatement(SQL);
        ps.setString(1, hospital.getHosNome());
        ps.setString(2, hospital.getHosEndereco());
        ps.setLong(3, hospital.getHosID());
        ps.execute();
        fecharBD();
    }
    public void excluirHospital(Integer HosID) throws Exception
    {
        abrirBD();
        SQL = "DELETE FROM hospital WHERE HosID = ?";
        ps = con.prepareStatement(SQL);
        ps.setInt(1, HosID);
        ps.execute();
        fecharBD();
    }

    public hospitalDTO selecionarHopsitalPorID(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
