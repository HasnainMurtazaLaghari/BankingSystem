/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Frame;

import Bean.AccountBean;
import Bean.CustomerBean;
import CustomerDao.AccountDao;
import CustomerDao.CustomerDao;
import java.awt.event.ActionEvent;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author ADMIN
 */
public class accountFrame extends javax.swing.JFrame {

    /**
     * Creates new form accountFrame
     */
    public accountFrame() {
        initComponents();
        ACCOUNTTYPECB.addItem("ONLINE");
        ACCOUNTTYPECB.addItem("CHEQUE");
        ACCOUNTTYPECB.addItem("DEMND DRAFT");
        ACCOUNTTYPECB.addItem("PAY ORDER");
        getCustomer();
    }
    
    public void actionPerformed(ActionEvent e){
        
        if(e.getSource()==ADDBUTTON)
            //addRecord();
        
        if(e.getSource()==ADDBUTTON){
            //hide();
            dispose();
        }
        
        if(e.getSource()==ADDBUTTON)
            clear();
    }
    
    private void clear(){
        
        //facultyComboBox.setItem("");
        ACCOUNTIDTF.setText("");
        ACCOUNTNOTF.setText("");
        PINCODETF.setText("");
        AMOUNTTF.setText("");
        REMARKSTA.setText("");
    }
    
    
    private void addRecord(){
       
        String accountNum = ACCOUNTNOTF.getText();
        String pinCode = PINCODETF.getText();
        String amount = AMOUNTTF.getText();
        String remarks = REMARKSTA.getText();
    
        try{           
            AccountDao dao = new AccountDao();
            int rows = dao.addAccount(accountNum,pinCode,amount,remarks);   
            if(rows >= 1)                
                JOptionPane.showMessageDialog(this, rows+ " Record Insert ");
                clear();
                getCustomer();
        }catch (Exception e){

            JOptionPane.showMessageDialog(this, "Error"+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    private void updateRecord(){
        
            AccountBean bean = (AccountBean)ACCOUNTLIST.getSelectedValue();
              
            
            if(bean==null) return;
            
            try{
                AccountDao dao = new AccountDao(); 
                int rows = dao.updateAccount(bean.getAccountid(),ACCOUNTNOTF.getText(),PINCODETF.getText(),AMOUNTTF.getText(),REMARKSTA.getText());
                
                    if(rows >= 1)
                        
                        JOptionPane.showMessageDialog(this, rows+"Record Insert ");
                    clear();
                    getCustomer();
            }catch(Exception e){
                
                JOptionPane.showMessageDialog(this,"Error"+e.getMessage());
                e.printStackTrace();
            }
    }
    
    
    private void deleteRecord() throws Exception{
        
            AccountBean bean = (AccountBean)ACCOUNTLIST.getSelectedValue();
            AccountDao dao = new AccountDao();
            if(bean==null)return;
            
            try{
                
                int rows = dao.deleteAccount(bean.getAccountid());
                
                    if(rows >= 1)
                        
                        JOptionPane.showMessageDialog(this, rows+" Delete ");
                        clear();
                        getCustomer();
            }catch (Exception e){
                
                JOptionPane.showMessageDialog(this, "Error"+e.getMessage());
                e.printStackTrace();
            }
    }
    
    
    private void getCustomer(){
        
        try{
            CustomerDao dao = new CustomerDao();
            
            Vector list = dao.getCustomer();
            CUSTOMERNAMECB.removeAllItems();
            
            for(int i = 0; i < list.size(); i++){
                  
                CustomerBean bean = (CustomerBean) list.elementAt(i);
                CUSTOMERNAMECB.addItem(bean);
            }            
        }catch(Exception e){
            
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(this,"Error"+e.getMessage());
        }
    }
    
    
    private void getAccount()throws Exception{
        
        CustomerBean bean = (CustomerBean)CUSTOMERNAMECB.getSelectedItem();
        AccountDao dao = new AccountDao();
        if(bean==null)return;
        
        try{
            
            Vector list = dao.getAccount(bean.getCustomerid());
            ACCOUNTLIST.setListData(list);  
        }catch (Exception e){
            
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error"+e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        CUSTOMERNAMECB = new javax.swing.JComboBox();
        jLabel3 = new javax.swing.JLabel();
        ACCOUNTIDTF = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        ACCOUNTNOTF = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        PINCODETF = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        ACCOUNTTYPECB = new javax.swing.JComboBox();
        jLabel7 = new javax.swing.JLabel();
        AMOUNTTF = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        REMARKSTA = new javax.swing.JTextArea();
        DELETEBUTTON = new javax.swing.JButton();
        UPDATEBUTTON = new javax.swing.JButton();
        ADDBUTTON = new javax.swing.JButton();
        BACKBUTTON = new javax.swing.JButton();
        CLEARBUTTON = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        ACCOUNTLIST = new javax.swing.JList();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("ACCOUNT");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 20, 190, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 51));
        jLabel2.setText("CUSTOMER NAME");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 110, -1, -1));

        CUSTOMERNAMECB.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        CUSTOMERNAMECB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CUSTOMERNAMECBActionPerformed(evt);
            }
        });
        getContentPane().add(CUSTOMERNAMECB, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 420, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 0, 0));
        jLabel3.setText("ACCOUNT ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, -1, -1));

        ACCOUNTIDTF.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ACCOUNTIDTF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ACCOUNTIDTFActionPerformed(evt);
            }
        });
        getContentPane().add(ACCOUNTIDTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 170, 170, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 0, 0));
        jLabel4.setText("ACCOUNT NO");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, -1, -1));

        ACCOUNTNOTF.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(ACCOUNTNOTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 230, 420, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 0, 0));
        jLabel5.setText("PIN CODE");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 290, -1, -1));

        PINCODETF.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PINCODETF.setForeground(new java.awt.Color(102, 0, 51));
        PINCODETF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PINCODETFActionPerformed(evt);
            }
        });
        getContentPane().add(PINCODETF, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 420, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 0, 0));
        jLabel6.setText("ACCOUNT TYPE");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 350, -1, -1));

        ACCOUNTTYPECB.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ACCOUNTTYPECB.setForeground(new java.awt.Color(0, 0, 0));
        ACCOUNTTYPECB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ACCOUNTTYPECBActionPerformed(evt);
            }
        });
        getContentPane().add(ACCOUNTTYPECB, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 350, 420, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 0, 0));
        jLabel7.setText("AMOUNT");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, -1, -1));

        AMOUNTTF.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(AMOUNTTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 410, 420, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 0, 0));
        jLabel8.setText("REMARKS");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 460, -1, -1));

        REMARKSTA.setColumns(20);
        REMARKSTA.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        REMARKSTA.setRows(5);
        jScrollPane1.setViewportView(REMARKSTA);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 490, 420, -1));

        DELETEBUTTON.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        DELETEBUTTON.setText("DELETE");
        DELETEBUTTON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETEBUTTONActionPerformed(evt);
            }
        });
        getContentPane().add(DELETEBUTTON, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 590, -1, -1));

        UPDATEBUTTON.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        UPDATEBUTTON.setText("UPDATE");
        UPDATEBUTTON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATEBUTTONActionPerformed(evt);
            }
        });
        getContentPane().add(UPDATEBUTTON, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 590, -1, -1));

        ADDBUTTON.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ADDBUTTON.setText("ADD");
        ADDBUTTON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDBUTTONActionPerformed(evt);
            }
        });
        getContentPane().add(ADDBUTTON, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 590, 60, -1));

        BACKBUTTON.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BACKBUTTON.setText("BACK");
        BACKBUTTON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BACKBUTTONActionPerformed(evt);
            }
        });
        getContentPane().add(BACKBUTTON, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 590, 70, -1));

        CLEARBUTTON.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        CLEARBUTTON.setText("CLEAR");
        CLEARBUTTON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CLEARBUTTONActionPerformed(evt);
            }
        });
        getContentPane().add(CLEARBUTTON, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 590, 70, -1));

        ACCOUNTLIST.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ACCOUNTLIST.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                ACCOUNTLISTValueChanged(evt);
            }
        });
        jScrollPane2.setViewportView(ACCOUNTLIST);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 110, 190, 460));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 0, 0));
        jLabel9.setText("ACCOUNT NO");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 80, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ACCOUNTIDTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ACCOUNTIDTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ACCOUNTIDTFActionPerformed

    private void ADDBUTTONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDBUTTONActionPerformed
        addRecord();
    }//GEN-LAST:event_ADDBUTTONActionPerformed

    private void CLEARBUTTONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CLEARBUTTONActionPerformed
        clear();
    }//GEN-LAST:event_CLEARBUTTONActionPerformed

    private void UPDATEBUTTONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATEBUTTONActionPerformed
        updateRecord();
    }//GEN-LAST:event_UPDATEBUTTONActionPerformed

    private void CUSTOMERNAMECBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CUSTOMERNAMECBActionPerformed
        try {
            getAccount();
        } catch (Exception ex) {
            //Logger.getLogger(accountFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_CUSTOMERNAMECBActionPerformed

    private void ACCOUNTTYPECBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ACCOUNTTYPECBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ACCOUNTTYPECBActionPerformed

    private void ACCOUNTLISTValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_ACCOUNTLISTValueChanged
       AccountBean bean = (AccountBean)ACCOUNTLIST.getSelectedValue();
        if(bean==null)return;{
            
            ACCOUNTIDTF.setText(""+bean.getAccountid());
            ACCOUNTNOTF.setText(""+bean.getAccountno());
            PINCODETF.setText(""+bean.getPincode());
            AMOUNTTF.setText(""+bean.getAmount());
            REMARKSTA.setText(""+bean.getRemarks());
        }        
    }//GEN-LAST:event_ACCOUNTLISTValueChanged

    private void PINCODETFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PINCODETFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PINCODETFActionPerformed

    private void DELETEBUTTONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEBUTTONActionPerformed
        try {
            deleteRecord();
        } catch (Exception ex) {
           // Logger.getLogger(accountFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_DELETEBUTTONActionPerformed

    private void BACKBUTTONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BACKBUTTONActionPerformed
        mainFrame main = new mainFrame();    
        if(BACKBUTTON==evt.getSource()){
            this.dispose();
            main.show();
        }
    }//GEN-LAST:event_BACKBUTTONActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(accountFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(accountFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(accountFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(accountFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new accountFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ACCOUNTIDTF;
    private javax.swing.JList ACCOUNTLIST;
    private javax.swing.JTextField ACCOUNTNOTF;
    private javax.swing.JComboBox ACCOUNTTYPECB;
    private javax.swing.JButton ADDBUTTON;
    private javax.swing.JTextField AMOUNTTF;
    private javax.swing.JButton BACKBUTTON;
    private javax.swing.JButton CLEARBUTTON;
    private javax.swing.JComboBox CUSTOMERNAMECB;
    private javax.swing.JButton DELETEBUTTON;
    private javax.swing.JTextField PINCODETF;
    private javax.swing.JTextArea REMARKSTA;
    private javax.swing.JButton UPDATEBUTTON;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
