/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bean;

/**
 *
 * @author ADMIN
 */
public class AccountBean {
    
   private int customerid;
   private int accountid;
   private String accountno;
   private String pincode;
   private String dateofcreate;
   private String accounttype;
   private int amount;
   private String remarks;

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public void setAccountid(int accountid) {
        this.accountid = accountid;
    }

    public void setAccountno(String accountno) {
        this.accountno = accountno;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public void setDateofcreate(String dateofcreate) {
        this.dateofcreate = dateofcreate;
    }

    public void setAccounttype(String accounttype) {
        this.accounttype = accounttype;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public int getCustomerid() {
        return customerid;
    }

    public int getAccountid() {
        return accountid;
    }

    public String getAccountno() {
        return accountno;
    }

    public String getPincode() {
        return pincode;
    }

    public String getDateofcreate() {
        return dateofcreate;
    }

    public String getAccounttype() {
        return accounttype;
    }

    public int getAmount() {
        return amount;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return accountno;
    }
   
    
   
}
