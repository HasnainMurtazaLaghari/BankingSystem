/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainBanking;

import Bean.AccountBean;
import Bean.CustomerBean;
import Dao.AccountDao;
import Dao.CustomerDao;
import Dao.TransactionDao;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;
import javax.swing.JOptionPane;

/**
 *
 * @author ADMIN
 */
public class BankingSystem {
    
    public static void main(String args []) throws Exception{
        
        Scanner ob = new Scanner(System.in);
        char ch = 'T'; 
         int Selection=0;
        do{
            
            try{
                
                System.out.println("<<<<< WELCOME TO BANKING SYSTEM >>>>> ");
                System.out.println("1.CUSTOMER ");
                System.out.println("2.ACCOUNT ");
                System.out.println("3.DEPOSITE ");
                System.out.println("4.WITHDRAW ");
                System.out.println("5.TRANSFER ");
                System.out.println("6.ABOUT ");
                System.out.println("7.EXIT ");
                System.out.print("ENTER YOUR SELECTION ");
                Selection = ob.nextInt();
                
              //ystem.out.println("seles"+Selection);
                
                if(Selection==1){
                    char ch1 = 'T';
                    do{
                        System.out.println("1.GET ALL CUSTOMER ");
                        System.out.println("2.GET CUSTOMER BY CUSTOMER ID ");
                        System.out.println("3.ADD CUSTOMER ");
                        System.out.println("4.UPDATE CUSTOMER ");
                        System.out.println("5.DELETE CUSTOMER ");
                        System.out.println("6.BACK ");
                        System.out.print("ENTER YOUR SELECTION ");
                        int selection2 = ob.nextInt();
                        
                        if(selection2==1){    
                            
                            try{
                                    CustomerBean bean = new CustomerBean();
                                    CustomerDao Dao=new CustomerDao();  
                                    //Vector  list= Dao.getFaculty();
                                    System.out.println("CUSTOMERID\tFIRSTNAME\tLASTNAME\tCITY\t\tSTATE\t\tCOUNTRY\t\tADDRESS\t\tEMAIL\t\tCONTACTNO\t\tREMARKS");
                                    Vector<CustomerBean>list = Dao.getCustomer();
                                    list.forEach(s->{
                                        System.out.println(s.getCustomerid()+"\t\t"+s.getFirstname()+"\t\t"+s.getLastname()+"\t\t"+s.getCity()+"\t"+s.getState()+"\t"+s.getCountry()+"\t"+s.getAddress()+"\t"+s.getEmail()+"\t"+s.getContactno()+"\t"+s.getRemarks());
                                    });
                                    //System.out.println(list);
                                }catch(Exception e){

                                    e.printStackTrace();

                                    JOptionPane.showMessageDialog(null,"Error"+e.getMessage());
                                }
                        }
                        
                        if(selection2==2){
                            
                            CustomerDao Dao = new CustomerDao();
                            CustomerBean bean = new CustomerBean();
                            System.out.print("ENTER YOUR CUSTOMER ID ");
                            int custoid = ob.nextInt();
                            
                            try{
                                
                                System.out.println("CUSTOMERID\tFIRSTNAME\tLASTNAME\tCITY\t\tSTATE\t\tCOUNTRY\t\tADDRESS\t\tEMAIL\t\tCONTACTNO\t\tREMARKS");
                                bean = Dao.getCustomerById(custoid);
                                System.out.println(bean.getCustomerid()+"\t\t"+bean.getFirstname()+"\t\t"+bean.getLastname()+"\t\t"+bean.getCity()+"\t"+bean.getState()+"\t"+bean.getCountry()+"\t"+bean.getAddress()+"\t"+bean.getEmail()+"\t"+bean.getContactno()+"\t"+bean.getRemarks());
                                //System.out.println("FAC ID NOT FOUND IN DB");
                                //System.out.println("INPUT MISMATCH");
                            }catch(Exception e){
                                e.printStackTrace();
                            }       
                        }
                        
                        if(selection2==3){
                            
                            CustomerDao Dao = new CustomerDao();
                            CustomerBean bean = new CustomerBean();
                            
                            System.out.print("ENTER NEW CUSTOMER NAME ");
                            String custoName = ob.next();
                            System.out.print("ENTER LAST NAME ");
                            String last = ob.next();
                            System.out.print("ENTER CITY NAME ");
                            String city = ob.next();
                            System.out.print("ENTER STATE NAME ");
                            String state = ob.next();
                            System.out.print("ENTER COUNTRY NAME ");
                            String country = ob.next();
                            System.out.print("ENTER YOUR ADDRESS ");
                            String address = ob.next();
                            System.out.print("ENTER YOUR EMAIL ");
                            String email = ob.next();
                            System.out.print("ENTER YOUR CONTACT NO ");
                            String contact = ob.next();
                            System.out.print("ENTER REMARKS ");
                            String remarks = ob.next();
                            try{
                                
                                int rows = Dao.addCustomer(custoName,last,city,state,country,address,email,contact,remarks);
                                System.out.println(custoName+"\t"+last+"\t"+city+"\t"+state+"\t"+country+"\t"+address+"\t"+email+"\t"+contact+"\t"+remarks);
                                System.out.println("RECORD INSERT SECCUSFULLY ");
                            }catch(Exception e){
                                
                                e.printStackTrace();
                            }         
                        }
                        
                        if(selection2==4){
                            
                            CustomerDao Dao = new CustomerDao();
                            CustomerBean bean = new CustomerBean();
                            
                            System.out.print("ENTER CUSTOMER ID WHICH YOU WANT TO UPDATE ");
                            int update = ob.nextInt();
                            
                            System.out.print("ENTER NEW CUSTOMER NAME ");
                            String custoUpdate = ob.next();
                            System.out.print("ENTER LAST NAME ");
                            String lastUpdate = ob.next();
                            System.out.print("ENTER CITY NAME ");
                            String cityUpdate = ob.next();
                            System.out.print("ENTER STATE NAME ");
                            String stateUpdate = ob.next();
                            System.out.print("ENTER COUNTRY NAME ");
                            String countryUpdate = ob.next();
                            System.out.print("ENTER YOUR ADDRESS ");
                            String addressUpdate = ob.next();
                            System.out.print("ENTER YOUR EMAIL ");
                            String emailUpdate = ob.next();
                            System.out.print("ENTER YOUR CONTACT NO ");
                            String contactUpdate = ob.next();
                            System.out.print("ENTER REMARKS ");
                            String remarksUpdate = ob.next();
                            
                            try{
                                
                                int rows = Dao.updateCustomer(update,custoUpdate,lastUpdate,cityUpdate,stateUpdate,countryUpdate,addressUpdate,emailUpdate,contactUpdate,remarksUpdate);
                                System.out.println(update+"\t"+custoUpdate+"\t"+lastUpdate+"\t"+cityUpdate+"\t"+stateUpdate+"\t"+countryUpdate+"\t"+addressUpdate+"\t"+emailUpdate+"\t"+contactUpdate+"\t"+remarksUpdate);
                                System.out.println("RECORD UPDATE SECCUSFULLY ");
                            }catch(Exception e){
                                
                                e.printStackTrace();
                            }        
                        }
                        
                        if(selection2==5){
                            
                           CustomerDao Dao = new CustomerDao();
                           CustomerBean bean = new CustomerBean();
                           
                           System.out.print("ENTER CUSTOMER ID WHICH YOU WANT TO DELETE ");
                           int delete = ob.nextInt();
                           
                            try{
                                
                                int rows = Dao.deleteCustomer(delete);
                                System.out.println(delete);
                                System.out.println("RECORD DELETE SECCUSFULLY ");
                                
                            }catch(Exception e){
                                
                                e.printStackTrace();
                            }       
                        }
                        
                        if(selection2==6){
                            
                            ch1 = 'F';
                        }
                        
                        else{
                            
                            System.out.println("INVALID SELECTION PLEASE SELECT CORRECT SELECTION ");    
                        }
                        
                        
                    }while(ch1=='T');
                }
                
                
                else if(Selection==2){
                    
                    char ch2 = 'T';
                    do{
                        System.out.println("1.GET ALL ACCOUNT ");
                        System.out.println("2.GET ACCOUNT BY ACCOUNT ID ");
                        System.out.println("3.GET ACCOUNT BY CUSTOMER ID ");
                        System.out.println("4.ADD ACCOUNT ");
                        System.out.println("5.UPDATE ACCOUNT ");
                        System.out.println("6.DELETE ACCOUNT ");
                        System.out.println("7.BACK ");
                        System.out.print("ENTER YOUR SELECTION ");
                        int selection3 = ob.nextInt();
                        
                        if(selection3 == 1){
                            
                            try{
                                AccountBean bean = new AccountBean();
                                AccountDao Dao= new AccountDao();  
                                System.out.println("CUSTOMER ID\tACCOUNT ID\tACCOUNT NO\tPIN CODE\tDATE OF CREATE\tAMOUNT TYPE\tAMOUNT\tREMARKS");
                                Vector<AccountBean>list = Dao.getAccount();
                            
                                list.forEach(s->{
                                System.out.println(s.getCustomerid()+"\t"+s.getAccountid()+"\t"+s.getAccountno()+"\t"+s.getPincode()+"\t"+s.getDateofcreate()+"\t"+s.getAccounttype()+"\t"+s.getAmount()+"\t"+s.getRemarks());
                                });
                                //System.out.println(list);
                            }catch(Exception e){
            
                                e.printStackTrace();
                                JOptionPane.showMessageDialog(null,"Error"+e.getMessage());
                            }     
                        }
                        
                        if(selection3 == 2){
                            AccountBean bean = new AccountBean();
                            AccountDao Dao = new AccountDao();
                            System.out.print("ENTER YOUR ACCOUNT ID ");
                            int acc = ob.nextInt();
                            
                            try{
                                System.out.println("CUSTOMER ID\tACCOUNT ID\tACCOUNT NO\tPIN CODE\tDATE OF CREATE\tAMOUNT TYPE\tAMOUNT\tREMARKS");
                                bean = Dao.getAccountById(acc);
                                System.out.println(bean.getCustomerid()+"\t"+bean.getAccountid()+"\t"+bean.getAccountno()+"\t"+bean.getPincode()+"\t"+bean.getDateofcreate()+"\t"+bean.getAccounttype()+"\t"+bean.getAmount()+"\t"+bean.getRemarks());
                            }catch(Exception e){
                                e.printStackTrace();
                            } 
                        }
                        
                        if(selection3 == 3){
                            AccountBean bean = new AccountBean();
                            AccountDao Dao = new AccountDao();
                            System.out.print("ENTER YOUR CUSTOMER ID ");
                            int custoId = ob.nextInt();
                            
                            try{
                                System.out.println("CUSTOMER ID\tACCOUNT ID\tACCOUNT NO\tPIN CODE\tDATE OF CREATE\tAMOUNT TYPE\tAMOUNT\tREMARKS");
                                Vector<AccountBean>list = Dao.getAccountByCustomerId(custoId);
                                list.forEach(s->{
                                System.out.println(s.getCustomerid()+"\t"+s.getAccountid()+"\t"+s.getAccountno()+"\t"+s.getPincode()+"\t"+s.getDateofcreate()+"\t"+s.getAccounttype()+"\t"+s.getAmount()+"\t"+s.getRemarks());
                                });
                            }catch(Exception e){
                                e.printStackTrace();
                            }
                        }
                        
                        if(selection3==4){
                            AccountBean bean = new AccountBean();
                            AccountDao Dao = new AccountDao();
                            System.out.print("ENTER NEW ACCOUNT NUMBER ");
                            String accNum = ob.next();
                            System.out.print("ENTER NEW PIN CODE ");
                            String pinCode = ob.next();
                            System.out.print("ENTER DATE OF CREATE ");
                            String date = ob.next();
                            System.out.print("ENTER ACCOUNT TYPE ");
                            String accType = ob.next();
                            System.out.print("ENTER NEW AMOUNT ");
                            int amount = ob.nextInt();
                            System.out.print("ENTER NEW REMARKS ");
                            String remarks = ob.next();
                            try{
                                
                               int rows = Dao.addAccount(accNum, pinCode,date,accType,amount, remarks);
                               System.out.println(accNum+"\t"+pinCode+"\t"+date+"\t"+accType+"\t"+amount+"\t"+remarks);
                               System.out.println("RECORD ADD SECCUSFULLY ");
                            }catch(Exception e){
                               e.printStackTrace();
                            }
                        }
                        
                        if(selection3 == 5){
                            AccountDao Dao = new AccountDao();
                            System.out.print("ENTER ACCOUNT ID WHICH YOU WANT TO UPDATE ");
                            int accId = ob.nextInt();
                            System.out.print("ENTER NEW ACCOUNT NUMBER ");
                            String accNO = ob.next();
                            System.out.print("ENTER NEW PIN CODE ");
                            String pin = ob.next();
                            System.out.print("ENTER NEW DATE ");
                            String date = ob.next();
                            System.out.print("ENTER NEW ACCOUNT TYPE ");
                            String accT = ob.next();
                            System.out.print("ENTER NEW AMOUNT ");
                            int amount = ob.nextInt();
                            System.out.print("ENTER NEW REMARKS ");
                            String remarks = ob.next();
                            
                            try{
                                int rows = Dao.updateAccount(accId,accNO,pin,date,accT,amount,remarks);
                                System.out.println("RECORD UPDATE SECCUSFULLY ");
                            }catch(Exception e){
                                e.printStackTrace();
                            }
                        }
                        
                        if(selection3 == 6){
                            AccountDao Dao = new AccountDao();
                            
                            System.out.print("ENTER ACCOUNT ID WHICH YOU WANT TO DELETE ");
                           int delete = ob.nextInt();
                           
                            try{
                                
                                int rows = Dao.deleteAccount(delete);
                                System.out.println(delete);
                                System.out.println("RECORD DELETE SECCUSFULLY ");
                                
                            }catch(Exception e){
                                
                                e.printStackTrace();
                            }       
                        }
                        
                        if(selection3 == 7){
                            ch2 = 'F';
                        }
                        
                        else{
                            
                            System.out.println("INVALID SELECTION PLEASE SELECT CORRECT SELECTION ");    
                        }
                        
                    }while(ch2=='T');
                }
                
                else if (Selection == 3) { 
                    
                    System.out.print("PLEASE ENTER ACCOUNT NUMBER: ");
                    String accN = ob.next();
                    System.out.print("PLEASE ENTER PASSWORD: ");
                    String password = ob.next();

                    AccountDao Dao = new AccountDao();
                    AccountBean bean2 = Dao.getAccountByAcc(accN);

                    if (bean2.getAccountno().equals(accN) && bean2.getPincode().equals(password)) {
                        System.out.println("<<<<< WELCOME TO DEPOSITE >>>>>");
                        
                            System.out.print("ENTER AMOUNT WHICH YOU WANT TO DEPOSITE: ");
                            int depositAmount = ob.nextInt();

                            int newBalance = bean2.getAmount() + depositAmount;
                            //System.out.println(newBalance);

                            try {
                                int rows = Dao.updateTransact(bean2.getAccountid(), newBalance);
                                if (rows > 0) {
                                    System.out.println("DEPOSIT SUCCESSFULLY ");
                                } else {
                                    System.out.println("ERROR DEPOSITE BALANCE ");
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } 
                
                else if(Selection == 4){

                    System.out.print("PLEASE ENTER ACCOUNT NUMBER: ");
                    String accN = ob.next();
                    System.out.print("PLEASE ENTER PASSWORD: ");
                    String password = ob.next();

                    AccountDao Dao = new AccountDao();
                    AccountBean bean2 = Dao.getAccountByAcc(accN);

                    if (bean2.getAccountno().equals(accN) && bean2.getPincode().equals(password)) {
                    System.out.println("<<<<< WELCOME TO WITHDRAW >>>>>");

                        System.out.print("ENTER AMOUNT WHICH YOU WANT TO WITHDRAW: ");
                        int wAmount = ob.nextInt();

                        int newBalance = bean2.getAmount() - wAmount;
                        //System.out.println(newBalance);

                        try {
                            int rows = Dao.updateTransact(bean2.getAccountid(), newBalance);
                            if (rows > 0) {
                                System.out.println("WITHDRAW SUCCESSFULLY ");         

                            } else {
                                System.out.println("ERROR WITHDRAW BALANCE ");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                else if(Selection == 5){

                    System.out.print("PLEASE ENTER ACCOUNT NUMBER: ");
                    String accN = ob.next();
                    System.out.print("PLEASE ENTER PASSWORD: ");
                    String password = ob.next();

                    AccountDao Dao = new AccountDao();
                    AccountBean bean2 = Dao.getAccountByAcc(accN);

                    if (bean2.getAccountno().equals(accN) && bean2.getPincode().equals(password)) {
                        System.out.println("<<<<< WELCOME TO TRANSFER >>>>>");                       
                        System.out.print("ENTER RECEIVER ACCOUNT NUMBER ");
                        String receiver = ob.next();
                        AccountBean bean = Dao.getAccountByAcc(receiver);
                        System.out.print("ENTER AMOUNT TYPE ");
                        String amountType = ob.next();
                        System.out.print("ENTER REMARKS ");
                        String remarks = ob.next();
                        System.out.print("ENTER AMOUNT WHICH YOU WANT TO TRANSFER: ");
                        int tAmount = ob.nextInt();

                        int newReceiverBalance = bean.getAmount() + tAmount;    
                        int newBalance = bean2.getAmount() - tAmount;
                        //System.out.println(newBalance);
                        LocalDate currentDate = LocalDate.now();

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        String formattedDate = currentDate.format(formatter);

                        System.out.println(formattedDate);
                        TransactionDao dao = new TransactionDao();
                        try {
                            int rows = Dao.updateTransact(bean2.getAccountid(), newBalance);
                            if (rows > 0) {
                                dao.Inserttransaction(bean2.getAccountid(),"ONLINE", amountType, formattedDate, tAmount, "Transferred to Acc No: " + receiver  + remarks);

                                System.out.println("TRANSFER SUCCESSFULLY ");            
                            } else {
                                System.out.println("ERROR TRANSFER BALANCE ");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            int rows = Dao.updateTransact(bean.getAccountid(), newReceiverBalance);
                            if (rows > 0) {

                                dao.Inserttransaction(bean.getAccountid(), "ONLINE", amountType, formattedDate, tAmount, "Received from Acc No: " + accN + ". " + remarks);
                                System.out.println("RECEIVED SUCCESSFULLY ");                                            
                            } else {
                                System.out.println("ERROR RECEIVE BALANCE ");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }    
                }

                else if(Selection == 6){

                    System.out.println("MY NAME HASNAIN MURTAZA ");
                    System.out.println("MY FATHER NAME GHULAM MURTAZA ");
                    System.out.println("I AM DEVELOP BANKING SYSTEM ");
                    System.out.println("I AM JAVA DEVELOPER ");
                }

                else if(Selection == 7){

                    System.exit(0);
                }
                
                else{
                    System.out.println("INVALID SELECTION PLEASE SELECT CORRECT SELECTION ");
                }
                
            }catch(InputMismatchException e){
                //e.printStackTrace();
                System.out.println("INVALID SELECTION PLEASE SELECT CORRECT SELECTION ");
              
            }catch(Exception e){
                
            }
        //Selection=0;
        }while(ch=='T');
   
    }
}



