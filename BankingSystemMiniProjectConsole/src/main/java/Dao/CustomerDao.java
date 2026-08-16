/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Bean.CustomerBean;
import Helper.Helper;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

/**
 *
 * @author ADMIN
 */
public class CustomerDao {
   Connection con;
   
    public CustomerDao() throws Exception {
        Helper ob = new Helper();
        
           this.con = ob.Connection();
    }//Instance Block
    
    
    public Vector <CustomerBean> getCustomer() throws Exception{
        
        String query = "select * from customer";
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
        Vector list = new Vector();
        
        try{
            st = con.createStatement();
            result = st.executeQuery(query);
            
            while(result.next()){
                CustomerBean bean = new CustomerBean();
                bean.setCustomerid(result.getInt("customer_id"));
                bean.setFirstname(result.getString("first_name"));
                bean.setLastname(result.getString("last_name"));
                bean.setCity(result.getString("city"));
                bean.setState(result.getString("state"));
                bean.setCountry(result.getString("country"));
                bean.setAddress(result.getString("address"));
                bean.setEmail(result.getString("email"));
                bean.setContactno(result.getString("contact_no"));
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
    
    
    public CustomerBean getCustomerById(int custoId) throws Exception {

        String query = "select * from customer where customer_id = "+custoId;
        //System.out.println(query);
        Statement st = null;
        ResultSet result = null;
       Vector list = new Vector();

        try {

            st = con.createStatement();
            result = st.executeQuery(query);
            CustomerBean bean = new CustomerBean();
            while (result.next()) {
                bean.setCustomerid(result.getInt("customer_id"));
                bean.setFirstname(result.getString("first_name"));
                bean.setLastname(result.getString("last_name"));
                bean.setCity(result.getString("city"));
                bean.setState(result.getString("state"));
                bean.setCountry(result.getString("country"));
                bean.setAddress(result.getString("address"));
                bean.setEmail(result.getString("email"));
                bean.setContactno(result.getString("contact_no"));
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
    
   
    
    public int addCustomer(String firstName, String lastName, String city, String state, String country, String address, String email, String contactno,String remarks) throws Exception{
            
        String query = "insert into customer (first_name,last_name,city,state,country,address,email,contact_no,remarks) Values+('"+firstName+"','"+lastName+"','"+city+"','"+state+"','"+country+"','"+address+"','"+email+"','"+contactno+"','"+remarks+"')";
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
    
    
    public int updateCustomer(int CustomerId, String firstName, String lastName, String city, String state, String country, String address, String email, String contactno, String remarks) throws Exception{
            
        String query = "update customer set first_name ='"+firstName+"',last_name ='"+lastName+"',city ='"+city+"',state ='"+state+"',country ='"+country+"',address ='"+address+"',email ='"+email+"',contact_no ='"+contactno+"',remarks ='"+remarks+"' where customer_id="+CustomerId;
            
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
    
    
    public int deleteCustomer(int customerId) throws Exception{
            
        String query = "Delete from customer where customer_id=" +customerId;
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
