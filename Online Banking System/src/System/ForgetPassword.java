package System;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class ForgetPassword extends javax.swing.JFrame {

    /**
     * Creates new form ForgetPassword
     */
    public ForgetPassword()
    {
        initComponents();
        Forphonenumber.setBackground(new java.awt.Color(0,0,0,1));
        Foridnumber.setBackground(new java.awt.Color(0,0,0,1));
        Forcardnumber.setBackground(new java.awt.Color(0,0,0,1));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Forphonenumber = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        BtnLogin = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        Forcardnumber = new javax.swing.JTextField();
        Foridnumber = new javax.swing.JTextField();
        Ephonenum = new javax.swing.JLabel();
        Eid = new javax.swing.JLabel();
        Ecard = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Online Banking");
        setMinimumSize(new java.awt.Dimension(920, 440));
        setUndecorated(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/online-banking.png"))); // NOI18N
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 500, 240));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Welcome to \"BankName\"");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 26, 500, 60));

        jLabel4.setText("Created by Nasser");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 110, -1));

        jPanel2.setBackground(new java.awt.Color(25, 118, 211));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, 40, 29));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("forget password");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 420, 41));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(199, 226, 255));
        jLabel5.setText("Phone Number");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 341, -1));

        Forphonenumber.setFont(Forphonenumber.getFont().deriveFont(Forphonenumber.getFont().getSize()+2f));
        Forphonenumber.setForeground(new java.awt.Color(255, 255, 255));
        Forphonenumber.setBorder(null);
        Forphonenumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ForphonenumberActionPerformed(evt);
            }
        });
        Forphonenumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                ForphonenumberKeyReleased(evt);
            }
        });
        jPanel2.add(Forphonenumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, 240, 30));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("__________________________________________");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 280, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(199, 226, 255));
        jLabel8.setText("Card Number");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 341, -1));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("_________________________________________");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 280, 30));

        BtnLogin.setBackground(new java.awt.Color(255, 255, 255));
        BtnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnLogin.setForeground(new java.awt.Color(25, 118, 211));
        BtnLogin.setText("Confirm");
        BtnLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnLoginMouseClicked(evt);
            }
        });
        BtnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLoginActionPerformed(evt);
            }
        });
        jPanel2.add(BtnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 341, 40));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("login");
        jLabel13.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel13MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 420, 50, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(199, 226, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("Back to ");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 420, 50, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(199, 226, 255));
        jLabel11.setText("ID Number");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, 341, -1));

        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("_________________________________________");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 290, 30));

        Forcardnumber.setFont(Forcardnumber.getFont().deriveFont(Forcardnumber.getFont().getSize()+2f));
        Forcardnumber.setForeground(new java.awt.Color(255, 255, 255));
        Forcardnumber.setText("xxxx-xxxx-xxxx-xxxx");
        Forcardnumber.setBorder(null);
        Forcardnumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ForcardnumberActionPerformed(evt);
            }
        });
        Forcardnumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                ForcardnumberKeyReleased(evt);
            }
        });
        jPanel2.add(Forcardnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, 240, 30));

        Foridnumber.setFont(Foridnumber.getFont().deriveFont(Foridnumber.getFont().getSize()+2f));
        Foridnumber.setForeground(new java.awt.Color(255, 255, 255));
        Foridnumber.setBorder(null);
        Foridnumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ForidnumberActionPerformed(evt);
            }
        });
        Foridnumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                ForidnumberKeyReleased(evt);
            }
        });
        jPanel2.add(Foridnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 240, 30));

        Ephonenum.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ephonenum.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Ephonenum, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, 40, 30));

        Eid.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Eid.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Eid, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 220, 40, 30));

        Ecard.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ecard.setForeground(new java.awt.Color(255, 0, 0));
        Ecard.setText("Error");
        jPanel2.add(Ecard, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 300, 40, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 0, 420, 440));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        setSize(new java.awt.Dimension(916, 438));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel2MouseClicked

    private void ForphonenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ForphonenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ForphonenumberActionPerformed

    private void BtnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLoginActionPerformed
        
    }//GEN-LAST:event_BtnLoginActionPerformed

    private void jLabel13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel13MouseClicked
        dispose();
        Login l = new Login();
        l.setVisible(true);
    }//GEN-LAST:event_jLabel13MouseClicked

    private void BtnLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLoginMouseClicked
        String Phonenum = Forphonenumber.getText();
        String Idnum = Foridnumber.getText();
        String Cardnum = Forcardnumber.getText();
        if(Phonenum.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a phone number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if(Idnum.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter an ID number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if(Cardnum.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a card number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if(Ephonenum.getText() == "Error" || Eid.getText() == "Error" || Ecard.getText() == "Error")
        {
            JOptionPane.showMessageDialog(this, "Please fix the Errors", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            try {
                Data f = new Data(Phonenum,Idnum,Cardnum);
                if(f.CheckForgetpassword() == true)
                {
                    dispose();
                    ChangePassword cp = new ChangePassword();
                    cp.setVisible(true);
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Wrong information", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } 
            catch (Exception ex) 
            {
                Logger.getLogger(ForgetPassword.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_BtnLoginMouseClicked

    private void ForcardnumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ForcardnumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ForcardnumberActionPerformed

    private void ForidnumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ForidnumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ForidnumberActionPerformed

    private void ForphonenumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ForphonenumberKeyReleased
        String PATTERN="[0-9]{11}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(Forphonenumber.getText());
        if(!match.matches())
        {
            Ephonenum.setText("Error");
        }
        else
        {
            Ephonenum.setText(null);
        }
    }//GEN-LAST:event_ForphonenumberKeyReleased

    private void ForidnumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ForidnumberKeyReleased
        String PATTERN="[0-9]{14}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(Foridnumber.getText());
        if(!match.matches())
        {
            Eid.setText("Error");
        }
        else
        {
            Eid.setText(null);
        }
    }//GEN-LAST:event_ForidnumberKeyReleased

    private void ForcardnumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ForcardnumberKeyReleased
        String PATTERN="[0-9,-]{19}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(Forcardnumber.getText());
        if(!match.matches())
        {
            Ecard.setText("Error");
        }
        else
        {
            Ecard.setText(null);
        }
    }//GEN-LAST:event_ForcardnumberKeyReleased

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
            java.util.logging.Logger.getLogger(ForgetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ForgetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ForgetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ForgetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ForgetPassword().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnLogin;
    private javax.swing.JLabel Ecard;
    private javax.swing.JLabel Eid;
    private javax.swing.JLabel Ephonenum;
    private javax.swing.JTextField Forcardnumber;
    private javax.swing.JTextField Foridnumber;
    private javax.swing.JTextField Forphonenumber;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
