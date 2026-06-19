
package com.login;

import com.basedadosConexao.BD;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;


public class Bal {
    
    public void inserirDadosUsuario (Bean beanObj){
    
    try {
        String query ="insert into usuario values (null, ?,?,?,?)";
        PreparedStatement ps=BD.con.prepareStatement(query);
        
        ps.setString(1,beanObj.getNome());
        ps.setString(2, beanObj.getNomeUsuario());
        ps.setString(3, beanObj.getSenha());
        ps.setString(4, beanObj.getPerfil());
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null,"Conta Criada com Sucesso, Siga para Login");
           
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,""+ e);
    
    }
 }
    
}
