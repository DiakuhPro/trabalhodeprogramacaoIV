
package com.paciente;

import com.basedadosConexao.BD;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;





public class BalPaciente {
    
     public void inserirDadosPacientes (BeanPaciente beanObj){
   
    try {
        String query ="insert into paciente values (null, ?,?,?,?,?,?,?)";
        PreparedStatement ps=BD.con.prepareStatement(query);
        
        ps.setString(1,beanObj.getNome());
        ps.setString(2, beanObj.getCpf());
        ps.setString(3, beanObj.getGenero());
        ps.setString(4, beanObj.getDataNasc());
        ps.setString(5, beanObj.getTelefone());
        ps.setString(6, beanObj.getEndereco());
        ps.setString(7, beanObj.getHistoricoMedico());
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null,"Paciente Cadastrado com Sucesso !");
           
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,""+ e);
    
    }
 }

     
     public List <BeanPaciente> CarregarDadosTabela(){
        
        List <BeanPaciente> list = new ArrayList <BeanPaciente>();
        
        try {
            String query = "select * from paciente";
            PreparedStatement ps = BD.con.prepareStatement(query);
            ResultSet rs= ps.executeQuery();
            
            while(rs.next()){
                int id=rs.getInt("Id");
                String nome = rs.getString("Nome");
                String cpf = rs.getString("Cpf");
                String genero = rs.getString("Genero");
                String dataNasc = rs.getString("DataNasc");
                String telefone = rs.getString("Telefone");
                String endereco = rs.getString("Endereco");
                String historicoMedico = rs.getString("HistoricoMedico");
                
                BeanPaciente bean = new BeanPaciente (id,nome,cpf,genero,dataNasc,telefone,endereco,historicoMedico);
                list.add(bean);        
            }
        
        }catch (Exception e){
             JOptionPane.showMessageDialog(null, ""+e);
        }
            return list;
    }
     
     public void actualizar (BeanPaciente bean){
     
         try {
             String query = "update paciente set nome=?,cpf=?, genero = ?, dataNasc=?, telefone = ?, endereco =?, historicoMedico =? where id=?";
             PreparedStatement ps = BD.con.prepareStatement(query);
             ps.setString(1, bean.getNome());
             ps.setString(2, bean.getCpf());
             ps.setString(3, bean.getGenero());
             ps.setString(4, bean.getDataNasc());
             ps.setString(5, bean.getTelefone());
             ps.setString(6, bean.getEndereco());
             ps.setString(7, bean.getHistoricoMedico());
             ps.setInt(8, bean.getId());
             
             ps.executeUpdate();
             JOptionPane.showMessageDialog(null, "Dados do Paciente alterados com sucesso !");
         } catch (Exception e) {
             
             JOptionPane.showMessageDialog(null,""+ e);
             
         }
     }
     
     public BeanPaciente returnAllDataToTextFields(int id){
     BeanPaciente bean = null;
         try {
             String query = "select * from paciente where Id = " + id;
             PreparedStatement ps= BD.con.prepareStatement(query);
             ResultSet rs= ps.executeQuery();
             
             while (rs.next()){
             int ids = rs.getInt("Id");
             String nome= rs.getString("Nome");
             String cpf= rs.getString("Cpf");
             String genero= rs.getString("genero");
             String dataNasc= rs.getString("DataNasc");
             String telefone= rs.getString("Telefone");
             String endereco= rs.getString("Endereco");
             String historicoMedico= rs.getString("HistoricoMedico");
              
             bean = new BeanPaciente(ids, nome, cpf, genero, dataNasc, telefone, endereco, historicoMedico);
             }
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
             
         }
         
         return bean;
     }
     
     
     public void eliminaRegistros( int id ){
     
         try {
             String query ="Delete from paciente where id=?";
             PreparedStatement ps =BD.con.prepareStatement(query);
             ps.setInt(1, id);
             ps.executeUpdate();
             
             JOptionPane.showMessageDialog(null, "Paciente eliminado com Sucesso !");
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
         }

}
  
 
     
}