/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Bean.AccountBean;
import Helper.Helper;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

/**
 *
 * @author ADMIN
 */
public class AccountDao {
    Connection con;
    public AccountDao() throws Exception {
        Helper ob = new Helper();
        
           this.con = ob.Connection();
    }//Instance Block
    
    
    public Vector getAccount() throws Exception{
        
        String query = "select * from account";
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
        Vector list = new Vector();
        
        try{
            st = con.createStatement();
            result = st.executeQuery(query);
            
            while(result.next()){
                AccountBean bean = new AccountBean();
                bean.setCustomerid(result.getInt("customer_id"));
                bean.setAccountid(result.getInt("account_id"));
                bean.setAccountno(result.getString("account_no"));
                bean.setPincode(result.getString("pin_code"));
                bean.setDateofcreate(result.getString("date_of_create"));
                bean.setAccounttype(result.getString("account_type"));
                bean.setAmount(result.getInt("amount"));
                bean.setRemarks(result.getString("remarks"));
                list.add(bean);
            }
            
        }finally{
            if(result!=null)
                result.close();
            if(st!=null)
                st.close();
        }
        return list;
    }

    public  AccountBean getAccountById(int accId) throws Exception {

        String query = "select * from account where account_id = "+accId;
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
       Vector list = new Vector();

        try {

            st = con.createStatement();
            result = st.executeQuery(query);
            AccountBean bean = new AccountBean();
            while (result.next()) {
                
                bean.setCustomerid(result.getInt("customer_id"));
                bean.setAccountid(result.getInt("account_id"));
                bean.setAccountno(result.getString("account_no"));
                bean.setPincode(result.getString("pin_code"));
                bean.setDateofcreate(result.getString("date_of_create"));
                bean.setAccounttype(result.getString("account_type"));
                bean.setAmount(result.getInt("amount"));
                bean.setRemarks(result.getString("remarks"));
                list.add(bean);
            }
            
            return bean;
        } finally {

            if (result != null)
                result.close();
            if (st != null)
                st.close();
        }  
    }
    
    
    public Vector getAccountByCustomerId(int custoId) throws Exception {

        String query = "select * from account where customer_id = "+custoId;
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
       Vector list = new Vector();

        try {

            st = con.createStatement();
            result = st.executeQuery(query);
            
            while (result.next()) {
                AccountBean bean = new AccountBean();
                bean.setCustomerid(result.getInt("customer_id"));
                bean.setAccountid(result.getInt("account_id"));
                bean.setAccountno(result.getString("account_no"));
                bean.setPincode(result.getString("pin_code"));
                bean.setDateofcreate(result.getString("date_of_create"));
                bean.setAccounttype(result.getString("account_type"));
                bean.setAmount(result.getInt("amount"));
                bean.setRemarks(result.getString("remarks"));
                list.add(bean);
            }
       
        } finally {

            if (result != null)
                result.close();
            if (st != null)
                st.close();
        }
        return list;
    }
    
    public int addAccount(String accountNum, String pinCode,String date,String accountType,int amount, String remarks) throws Exception{
            
        String query = "insert into account (account_no,pin_code,date_of_create,account_type,amount,remarks) Values+('"+accountNum+"','"+pinCode+"','"+date+"','"+accountType+"','"+amount+"','"+remarks+"')";
        //System.out.println(query);
        Statement st = null;
            
        try{ 
                
            st = con.createStatement();
            int rows = st.executeUpdate(query);
                
            return rows;
        }finally{
                
            if(st!=null)
                st.close();
        }
    }
    
    
    public int updateAccount(int AccountId, String accountNum, String pinCode,String date,String accountType,int amount, String remarks) throws Exception{
            
        String query = "update account set account_no ='"+accountNum+"',pin_Code ='"+pinCode+"',date_of_create ='"+date+"',account_type ='"+accountType+"',amount ='"+amount+"',remarks ='"+remarks+"' where account_id="+AccountId;
            
        //System.out.println(query);
            
        Statement st = null;
            
        try{
                    
            st=con.createStatement();
            int rows = st.executeUpdate(query);
            return rows;
        }finally{
            if(st!=null)
                st.close();
        }
    }
    
    
    public int deleteAccount(int accountId) throws Exception{
            
        String query = "Delete from account where account_id=" +accountId;
        //System.out.println(query);
        Statement st = null;
            
        try{
                
            st=con.createStatement();
            int rows = st.executeUpdate(query);
            return rows;
        }finally{
                
            if(st!=null)
                st.close();
        }
    }
    
    
    public AccountBean getAccountByAcc(String accNo) throws Exception{
        
        String query = "select * from account where account_no="+accNo;
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
        
        try{
            st = con.createStatement();
            result = st.executeQuery(query);
            AccountBean bean = new AccountBean();
            while(result.next()){
                
                bean.setAccountid(result.getInt("account_id"));
                bean.setAccountno(result.getString("account_no"));
                bean.setPincode(result.getString("pin_code"));
                bean.setDateofcreate(result.getString("date_of_create"));
                bean.setAccounttype(result.getString("account_type"));
                bean.setAmount(result.getInt("amount"));
                bean.setRemarks(result.getString("remarks"));
                
            }
            return bean;
        }finally{
            if(result!=null)
                result.close();
            if(st!=null)
                st.close();
        }
    }
    
    public int updateTransact(int accId,int amount) throws SQLException{
        String query = "update account set amount ="+amount+" where account_id="+accId;
        //System.out.println(query);
        Statement st = null;
        try{
                    
            st=con.createStatement();
            int rows = st.executeUpdate(query);
            return rows;
        }finally{
            if(st!=null)
                st.close();
        }
    } 
}
