
package com.medico;

import com.basedadosConexao.BD;
import com.medico.BeanMedico;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


public class BalMedico {
    
    public void inserirDadosPacientes (BeanMedico beanObj){
   
    try {
        String query ="insert into medico values (null, ?,?,?,?,?,?)";
        PreparedStatement ps=BD.con.prepareStatement(query);
        
        ps.setString(1,beanObj.getNome());
        ps.setString(2, beanObj.getCrm());
        ps.setString(3, beanObj.getGenero());
        ps.setString(4, beanObj.getEspecialidade());
        ps.setString(5, beanObj.getTelefone());
        ps.setString(6, beanObj.getEmail());
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null,"Médico Cadastrado com Sucesso !");
           
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,""+ e);
    
    }
 }
    
    public List <BeanMedico> CarregarDadosTabela(){
        
        List <BeanMedico> list = new ArrayList <BeanMedico>();
        
        try {
            String query = "select * from medico";
            PreparedStatement ps = BD.con.prepareStatement(query);
            ResultSet rs= ps.executeQuery();
            
            while(rs.next()){
                int id=rs.getInt("Id");
                String nome = rs.getString("Nome");
                String crm = rs.getString("Crm");
                String genero = rs.getString("Genero");
                String especialidade = rs.getString("Especialidade");
                String telefone = rs.getString("Telefone");
                String email = rs.getString("Email");
                
                BeanMedico bean = new BeanMedico (id,nome,crm,genero,especialidade,telefone,email);
                list.add(bean);        
            }
        
        }catch (Exception e){
             JOptionPane.showMessageDialog(null, ""+e);
        }
            return list;
    }
    
    public void eliminaRegistros( int id ){
     
         try {
             String query ="Delete from medico where id=?";
             PreparedStatement ps =BD.con.prepareStatement(query);
             ps.setInt(1, id);
             ps.executeUpdate();
             
             JOptionPane.showMessageDialog(null, "Médico eliminado com Sucesso !");
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
         }
     }
    
    public void actualizar (BeanMedico bean){
     
         try {
             String query = "update medico set nome=?,crm=?, genero = ?, especialidade=?, telefone = ?, email =? where id=?";
             PreparedStatement ps = BD.con.prepareStatement(query);
             ps.setString(1, bean.getNome());
             ps.setString(2, bean.getCrm());
             ps.setString(3, bean.getGenero());
             ps.setString(4, bean.getEspecialidade());
             ps.setString(5, bean.getTelefone());
             ps.setString(6, bean.getEmail());
             ps.setInt(7, bean.getId());
             
             ps.executeUpdate();
             JOptionPane.showMessageDialog(null, "Dados do Médico alterados com sucesso !");
         } catch (Exception e) {
             
             JOptionPane.showMessageDialog(null,""+ e);
             
         }
     }
     
     public BeanMedico returnAllDataToTextFields(int id){
            
         BeanMedico bean = null;
         try {
             String query = "select * from medico where Id = " + id;
             PreparedStatement ps= BD.con.prepareStatement(query);
             ResultSet rs= ps.executeQuery();
             
             while (rs.next()){
             int ids = rs.getInt("Id");
             String nome= rs.getString("Nome");
             String crm= rs.getString("Crm");
             String genero= rs.getString("genero");
             String especialidade= rs.getString("Especialidade");
             String telefone= rs.getString("Telefone");
             String email= rs.getString("Email");
              
             bean = new BeanMedico(ids, nome, crm, genero, especialidade, telefone, email);
             }
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null, ""+e);
             
         }
         
         return bean;
     }
}
