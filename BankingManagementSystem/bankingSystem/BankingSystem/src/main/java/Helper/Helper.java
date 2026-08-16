/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Helper;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author ADMIN
 */
public class Helper {
    
    
        public Connection getConnection() throws Exception{
         Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            System.out.println("Connect");
            
          Connection con = DriverManager.getConnection("jdbc:ucanaccess://D:\\New folder\\1.JavaHasnain\\2.DataBase\\2.BankingSystem\\BankingManagementSystem\\BankingSystem.accdb");
            System.out.println("Successfully Connected with Database"); 
            
            return con;
        }
}
