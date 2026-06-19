
package com.basedadosConexao;

import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.DriverManager;

public class BD {
   
    public static Connection con =null;
    
     public static void loadConnection (){
     
         String url ="jdbc:mysql://localhost:3306/softwareclinica";
         String user ="root";
         String senha ="";
         
         
        try {
        
           con = DriverManager.getConnection(url,user,senha);
           
             if (con!=null){
             //JOptionPane.showMessageDialog(null,"conexão estabelecida ");
                    }
   
        }catch (Exception e){
        
            JOptionPane.showMessageDialog(null,"Ocorreu um erro no âmbito da conexão com banco de dados! "+e);
            
        }
     }
    
}
