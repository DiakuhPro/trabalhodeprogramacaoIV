
package com.consulta;

import com.basedadosConexao.BD;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


public class BalConsulta {
 
     public void inserirDadosConsultas (BeanConsulta beanObj){
    
    try {
        String query ="insert into consulta values (null, ?,?,?,?,?,?)";
        PreparedStatement ps=BD.con.prepareStatement(query);
        
        ps.setString(1,beanObj.getNomePaciente());
        ps.setString(2,beanObj.getNomeMedico());
        ps.setString(3, beanObj.getDataConsulta());
        ps.setString(4, beanObj.getDataAgendamento());
        ps.setString(5, beanObj.getEstado());
        ps.setString(6, beanObj.getObservacao());
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null,"Consulta Realizada com Sucesso !");
           
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,""+ e);
    
    }
 }
     
      public List <BeanConsulta> CarregarDadosTabela(){
        
        List <BeanConsulta> list = new ArrayList <BeanConsulta>();
        
        try {
            String query = "select * from consulta";
            PreparedStatement ps = BD.con.prepareStatement(query);
            ResultSet rs= ps.executeQuery();
            
            while(rs.next()){
                int id=rs.getInt("Id");
                String nomePaciente = rs.getString("NomePaciente");
                String nomeMedico = rs.getString("NomeMedico");
                String dataConsulta = rs.getString("DataConsulta");
                String dataAgendamento = rs.getString("DataAgendamento");
                String estado = rs.getString("Estado");
                String observacao = rs.getString("Observacao");
       
                BeanConsulta bean = new BeanConsulta (id,nomePaciente,nomeMedico,dataConsulta,dataAgendamento,estado,observacao);
                list.add(bean);   
            }
        
        }catch (Exception e){
             JOptionPane.showMessageDialog(null, ""+e);
        }
            return list;
    }
      
      public void actualizar (BeanConsulta bean){
     
         try {
             String query = "update consulta set nomePaciente=?,nomeMedico=?, dataConsulta = ?, dataAgendamento=?, estado = ?, observacao =? where id=?";
             PreparedStatement ps = BD.con.prepareStatement(query);
             ps.setString(1, bean.getNomePaciente());
             ps.setString(2, bean.getNomeMedico());
             ps.setString(3, bean.getDataConsulta());
             ps.setString(4, bean.getDataAgendamento());
             ps.setString(5, bean.getEstado());
             ps.setString(6, bean.getObservacao());
             ps.setInt(7, bean.getId());
             
             ps.executeUpdate();
             JOptionPane.showMessageDialog(null, "Agendamento alterados com sucesso !");
         } catch (Exception e) {
             
             JOptionPane.showMessageDialog(null,""+ e);
             
         }
     }
     
     public BeanConsulta returnAllDataToTextFields(int id){
            
         BeanConsulta bean = null;
         try {
             String query = "select * from consulta where Id = " + id;
             PreparedStatement ps= BD.con.prepareStatement(query);
             ResultSet rs= ps.executeQuery();
             
             while (rs.next()){
             int ids = rs.getInt("Id");
             String nomePaciente= rs.getString("NomePaciente");
             String nomeMedico= rs.getString("NomeMedico");
             String dataConsulta= rs.getString("DataConsulta");
             String dataAgendamento= rs.getString("DataAgendamento");
             String estado= rs.getString("Estado");
             String observacao= rs.getString("Observacao");
              
             bean = new BeanConsulta(ids, nomePaciente, nomeMedico, dataConsulta, dataAgendamento, estado, observacao);
             }
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
             
         }
         
         return bean;
     }
     
     
     public void eliminaRegistros( int id ){
     
         try {
             String query ="Delete from consulta where id=?";
             PreparedStatement ps =BD.con.prepareStatement(query);
             ps.setInt(1, id);
             ps.executeUpdate();
             
             JOptionPane.showMessageDialog(null, "Paciente eliminado com Sucesso !");
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
         }
     }

}
