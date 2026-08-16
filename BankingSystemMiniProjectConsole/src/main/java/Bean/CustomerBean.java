/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bean;

/**
 *
 * @author ADMIN
 */
public class CustomerBean {
    
    private int customerid;
    private String firstname;
    private String lastname;
    private String city;
    private String state;
    private String country;
    private String address;
    private String email;
    private String contactno;
    private String remarks;

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContactno(String contactno) {
        this.contactno = contactno;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public int getCustomerid() {
        return customerid;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getCountry() {
        return country;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getContactno() {
        return contactno;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return firstname;
    }
   
}
