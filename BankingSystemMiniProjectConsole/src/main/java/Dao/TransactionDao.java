/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Bean.TransactionBean;
import Helper.Helper;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

/**
 *
 * @author ADMIN
 */
public class TransactionDao {
    
     private Connection con;

    public TransactionDao() {
        Helper ob = new Helper();
        try {
            this.con = ob.Connection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    public Vector getTransaction() throws Exception {
//        String query = "select * from transaction";
//        //System.out.println(query);
//        Statement st = null;
//        ResultSet result = null;
//        Vector list = new Vector();
//        try {
//            st = con.createStatement();
//            result = st.executeQuery(query);
//
//            while (result.next()) {
//                TransactionBean bean = new TransactionBean();
//                bean.setAccountId(result.getInt("account_id"));
//                bean.setTransactionId(result.getInt("transaction_id"));
//                bean.setTransactionType(result.getString("transaction_type"));
//                bean.setAmountType(result.getString("amount_type"));
//                bean.setDateofTransfer(result.getString("date_of_transfer"));
//                bean.setAmount(result.getInt("amount"));
//                bean.setRemarks(result.getString("remarks"));
//                list.add(bean);
//            }
//        } finally {
//            if (result != null) result.close();
//            if (st != null) st.close();
//        }
//
//        return list;
//    }

   
//    public Vector getTransactionByTransID(int transId)throws Exception{        
//        String query = "select * from transaction where transaction_id = "+transId;
//        //System.out.println(query);
//        Statement st = null;
//        ResultSet result = null;
//        Vector list = new Vector();
//        
//        try{
//            
//            st = con.createStatement();
//            result = st.executeQuery(query);
//            
//            while(result.next()){
//             
//                TransactionBean bean = new TransactionBean();
//                bean.setAccountId(result.getInt("account_id"));
//                bean.setTransactionId(result.getInt("transaction_id"));
//                bean.setTransactionType(result.getString("transaction_type"));
//                bean.setAmountType(result.getString("amount_type"));
//                bean.setDateofTransfer(result.getString("date_of_transfer"));
//                bean.setAmount(result.getInt("amount"));
//                bean.setRemarks(result.getString("remarks"));
//                list.add(bean);
//            } 
//        }finally{
//            
//            if(result !=null)
//                result.close();
//            if(st !=null)
//                st.close();
//        }
//        
//        return list;
//    }
    
    public int Inserttransaction(int accId,String transType,String amountType,String date,int amount,String remarks)throws Exception{
        
        String query = "insert into transaction(account_id,transaction_type,amount_type,date_of_transfer,amount,remarks)values("+accId+",'"+transType+"','"+amountType+"','"+date+"',"+amount+",'"+remarks+"')";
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
    
//    public int InserttransactionAfterGettingAccount(int accNum,String transType,String amountType,String date,int amount,String remarks)throws Exception{
//        String getAccountQuery = "select * from account where account_no=" + accNum;
//        Statement st = null;
//        int accountId = -1; 
//        try{
//            st = con.createStatement();
//            try (ResultSet acc_rows = st.executeQuery(getAccountQuery)) {
//                if (acc_rows.next()) {
//                    accountId = acc_rows.getInt("account_id");
//                }
//            }
//            String query = "insert into transaction(account_id,transaction_type,amount_type,date_of_transfer,amount,remarks)values("+accountId+",'"+transType+"','"+amountType+"','"+date+"',"+amount+",'"+remarks+"')";
//            int rows = st.executeUpdate(query);
//            return rows;
//        }finally{
//            if(st!=null)
//                st.close();
//        }
//    }
    
    
//      public Vector getTransactionByAccId(int accId)throws Exception{        
//        String query = "select * from transaction where account_id = "+accId;
//        //System.out.println(query);
//        Statement st = null;
//        ResultSet result = null;
//        Vector list = new Vector();
//        
//        try{
//            
//            st = con.createStatement();
//            result = st.executeQuery(query);
//            
//            while(result.next()){
//             
//                TransactionBean bean = new TransactionBean();
//                bean.setAccountId(result.getInt("account_id"));
//                bean.setTransactionId(result.getInt("transaction_id"));
//                bean.setTransactionType(result.getString("transaction_type"));
//                bean.setAmountType(result.getString("amount_type"));
//                bean.setDateofTransfer(result.getString("date_of_transfer"));
//                bean.setAmount(result.getInt("amount"));
//                bean.setRemarks(result.getString("remarks"));
//                list.add(bean);
//            } 
//        }finally{
//            
//            if(result !=null)
//                result.close();
//            if(st !=null)
//                st.close();
//        }
//        
//        return list;
//    }
    
   
}

