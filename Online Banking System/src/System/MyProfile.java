package System;

import java.io.File;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class MyProfile extends javax.swing.JFrame 
{
    public MyProfile()
    {
        try
        {
            
            DecimalFormat x = new DecimalFormat("###,###,###,###,###,###,###.##");
            initComponents();
            Data d = new Data();
            d.CurrentAccount();
            text.setText("Welcome : " + d.fname);
            money.setText(x.format(d.money));
            if(!d.Checkloan(d.uname) == false)
            {
                amountl.setText("");
                monthelyl.setText("");
                periodl.setText("");
                nextl.setText("");
            }
            else
            {
                amountl.setText("Amount : " + x.format(d.loan));
                monthelyl.setText("Monthely payment : " + x.format(d.per));
                periodl.setText("Period left : " + (d.times + 1) + " month");
                nextl.setText("Next payment time : " + d.datee);
            }
            if(!d.Checkcert(d.uname) == false)
            {
                amountl2.setText("");
                monthelyl2.setText("");
                periodl2.setText("");
                nextl2.setText("");
                Break.setVisible(false);
            }
            else
            {
                amountl2.setText("Amount : " + x.format(d.cert));
                monthelyl2.setText("Monthely payment : " + x.format(d.per));
                periodl2.setText("Period left : " + (d.times + 1) + " month");
                nextl2.setText("Next payment time : " + d.datee);
            }
        }
        catch (Exception ex)
        {
            Logger.getLogger(MyProfile.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        text = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        money = new javax.swing.JLabel();
        BtnLogin = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        amountl = new javax.swing.JLabel();
        nextl = new javax.swing.JLabel();
        monthelyl = new javax.swing.JLabel();
        periodl = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        amountl2 = new javax.swing.JLabel();
        nextl2 = new javax.swing.JLabel();
        monthelyl2 = new javax.swing.JLabel();
        periodl2 = new javax.swing.JLabel();
        Break = new javax.swing.JButton();
        BtnLogin2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Onilne Banking");
        setMinimumSize(new java.awt.Dimension(920, 440));
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(25, 118, 211));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setText("Created by Nasser");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 110, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        text.setBackground(new java.awt.Color(25, 118, 211));
        text.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        text.setForeground(new java.awt.Color(25, 118, 211));
        text.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text.setText("Welcome : name");
        jPanel1.add(text, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 0, 850, 64));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 0, 30, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/back.png"))); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        money.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        money.setForeground(new java.awt.Color(25, 118, 211));
        money.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jPanel1.add(money, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 30, 130, 40));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 70));

        BtnLogin.setBackground(new java.awt.Color(255, 255, 255));
        BtnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnLogin.setForeground(new java.awt.Color(25, 118, 211));
        BtnLogin.setText("Logout");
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
        jPanel2.add(BtnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 380, 190, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("your loans");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 130, 40));

        amountl.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        amountl.setForeground(new java.awt.Color(255, 255, 255));
        amountl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        amountl.setText("Amount :");
        jPanel2.add(amountl, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 30));

        nextl.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        nextl.setForeground(new java.awt.Color(255, 255, 255));
        nextl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nextl.setText("Next payment time :");
        jPanel2.add(nextl, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 250, 30));

        monthelyl.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        monthelyl.setForeground(new java.awt.Color(255, 255, 255));
        monthelyl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        monthelyl.setText("Monthely payment :");
        jPanel2.add(monthelyl, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 230, 30));

        periodl.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        periodl.setForeground(new java.awt.Color(255, 255, 255));
        periodl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        periodl.setText("Period left :");
        jPanel2.add(periodl, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 200, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("your certificates");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 100, 170, 40));

        amountl2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        amountl2.setForeground(new java.awt.Color(255, 255, 255));
        amountl2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        amountl2.setText("Amount :");
        jPanel2.add(amountl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 160, 130, 30));

        nextl2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        nextl2.setForeground(new java.awt.Color(255, 255, 255));
        nextl2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nextl2.setText("Next payment time :");
        jPanel2.add(nextl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 280, 250, 30));

        monthelyl2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        monthelyl2.setForeground(new java.awt.Color(255, 255, 255));
        monthelyl2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        monthelyl2.setText("Monthely payment :");
        jPanel2.add(monthelyl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, 230, 30));

        periodl2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        periodl2.setForeground(new java.awt.Color(255, 255, 255));
        periodl2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        periodl2.setText("Period left :");
        jPanel2.add(periodl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 240, 200, 30));

        Break.setBackground(new java.awt.Color(255, 255, 255));
        Break.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Break.setForeground(new java.awt.Color(25, 118, 211));
        Break.setText("Break");
        Break.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Break.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BreakMouseClicked(evt);
            }
        });
        Break.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BreakActionPerformed(evt);
            }
        });
        jPanel2.add(Break, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 340, 150, 40));

        BtnLogin2.setBackground(new java.awt.Color(255, 255, 255));
        BtnLogin2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnLogin2.setForeground(new java.awt.Color(25, 118, 211));
        BtnLogin2.setText("Exchange rates");
        BtnLogin2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnLogin2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnLogin2MouseClicked(evt);
            }
        });
        BtnLogin2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLogin2ActionPerformed(evt);
            }
        });
        jPanel2.add(BtnLogin2, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 200, 220, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(920, 440));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        dispose();
        MainMenu mm = new MainMenu();
        mm.setVisible(true);
    }//GEN-LAST:event_jLabel1MouseClicked

    private void BtnLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLoginMouseClicked
        dispose();
        Login l = new Login();
        l.setVisible(true);
    }//GEN-LAST:event_BtnLoginMouseClicked

    private void BtnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLoginActionPerformed

    }//GEN-LAST:event_BtnLoginActionPerformed

    private void BreakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BreakActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BreakActionPerformed

    private void BreakMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BreakMouseClicked
        try {
            Data d = new Data();
            d.CurrentAccount();
            int x = d.checkbreak(d.uname);
            if(x >= 6)
            {
                JOptionPane.showMessageDialog(this, "your certificate has been breaked successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                d.breakcert(d.uname);
                File o = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
                File n = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editcert.txt");
                o.delete();
                n.renameTo(o);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "you will be able to break tihs certificate after " + (6 - x) + " months", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            Logger.getLogger(MyProfile.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_BreakMouseClicked

    private void BtnLogin2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLogin2MouseClicked
        dispose();
        Exchange e = new Exchange();
        e.setVisible(true);
    }//GEN-LAST:event_BtnLogin2MouseClicked

    private void BtnLogin2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLogin2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnLogin2ActionPerformed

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
            java.util.logging.Logger.getLogger(MyProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MyProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MyProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MyProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MyProfile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Break;
    private javax.swing.JButton BtnLogin;
    private javax.swing.JButton BtnLogin2;
    private javax.swing.JLabel amountl;
    private javax.swing.JLabel amountl2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel money;
    private javax.swing.JLabel monthelyl;
    private javax.swing.JLabel monthelyl2;
    private javax.swing.JLabel nextl;
    private javax.swing.JLabel nextl2;
    private javax.swing.JLabel periodl;
    private javax.swing.JLabel periodl2;
    private javax.swing.JLabel text;
    // End of variables declaration//GEN-END:variables
}
