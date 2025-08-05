package System;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
public class PremiumL extends javax.swing.JFrame 
{
    public PremiumL() 
    {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        text1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        mo = new javax.swing.JComboBox<>();
        inte = new javax.swing.JLabel();
        min = new javax.swing.JLabel();
        seven = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(920, 440));
        setUndecorated(true);

        jPanel3.setBackground(new java.awt.Color(25, 118, 211));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setText("Created by Nasser");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 110, -1));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        text1.setBackground(new java.awt.Color(25, 118, 211));
        text1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        text1.setForeground(new java.awt.Color(25, 118, 211));
        text1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text1.setText("Premium");
        jPanel4.add(text1, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 0, 840, 64));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/back.png"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("X");
        jLabel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 0, 40, 29));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 70));

        mo.setBackground(new java.awt.Color(255, 255, 255));
        mo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mo.setForeground(new java.awt.Color(25, 118, 211));
        mo.setMaximumRowCount(3);
        mo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "3 years", "5 years", "7 years", "10 years" }));
        mo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moActionPerformed(evt);
            }
        });
        jPanel3.add(mo, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 200, -1));

        inte.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        inte.setForeground(new java.awt.Color(255, 255, 255));
        inte.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        inte.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel3.add(inte, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 150, 140, 20));

        min.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        min.setForeground(new java.awt.Color(255, 255, 255));
        min.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        min.setToolTipText("");
        min.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel3.add(min, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 170, 250, 20));

        seven.setBackground(new java.awt.Color(255, 255, 255));
        seven.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        seven.setForeground(new java.awt.Color(25, 118, 211));
        seven.setText("Confirm");
        seven.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        seven.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sevenMouseClicked(evt);
            }
        });
        seven.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sevenActionPerformed(evt);
            }
        });
        jPanel3.add(seven, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 340, 270, 40));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Loan Duration");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 180, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 914, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(906, 433));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        dispose();
        Loans mm = new Loans();
        mm.setVisible(true);
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel3MouseClicked

    private void moActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_moActionPerformed
        if(mo.getSelectedItem()=="3 years")
        {
            inte.setText("Payment rate : 16%");
            min.setText("Amount : 5,000,000");
        }
        else if(mo.getSelectedItem()=="5 years")
        {
            inte.setText("Payment rate : 16.5%");
            min.setText("Amount : 5,000,000");
        }
        else if(mo.getSelectedItem()=="7 years")
        {
            inte.setText("Payment rate : 16.75%");
            min.setText("Amount : 5,000,000");
        }
        else if(mo.getSelectedItem()=="10 years")
        {
            inte.setText("Payment rate : 17%");
            min.setText("Amount : 5,000,000");
        }
        else
        {
            min.setText("");
            inte.setText("");
        }
    }//GEN-LAST:event_moActionPerformed

    private void sevenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sevenMouseClicked
        float per = 0;
        int month = 1, times = 1, am = 5000000, years = 0;
        if(mo.getSelectedItem() == "3 years")
        {
            years = 3;
            per = 16f;
            times = years * 12;
            per = (((am*per)/100) * years) + (am/times);
        }
        else if(mo.getSelectedItem() == "5 years")
        {
            years = 5;
            per = 16.5f;
            times = years * 12;
            per = ((((am*per)/100) * years) + am) / times;
        }
        else if(mo.getSelectedItem() == "7 years")
        {
            years = 7;
            per = 16.75f;
            times = years * 12;
            per = ((((am*per)/100) * years) + am) / times;
        }
        else if(mo.getSelectedItem() == "10 years")
        {
            years = 10;
            per = 17f;
            times = years * 12;
            per = ((((am*per)/100) * years) + am) / times;
        }
        if(mo.getSelectedItem()=="Select")
        {
            JOptionPane.showMessageDialog(this, "Please select a Duration", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            try
            {
                Data d = new Data();
                d.CurrentAccount();
                if(!d.Checkloan(d.uname) == true)
                {
                    JOptionPane.showMessageDialog(this, "You can't have more than 1 loan", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else if(d.money < 0)
                {
                    JOptionPane.showMessageDialog(this, "You have to pay your debt first", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else
                {
                    d.writeloan(d.uname, am, per, times, month);
                    JOptionPane.showMessageDialog(this, "Your loan has been done successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    d.Deposit(am);
                    d.Refresh();
                }
            }
            catch (Exception ex)
            {
                Logger.getLogger(RegThree.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_sevenMouseClicked

    private void sevenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sevenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sevenActionPerformed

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
            java.util.logging.Logger.getLogger(PremiumL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PremiumL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PremiumL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PremiumL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PremiumL().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel inte;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel min;
    private javax.swing.JComboBox<String> mo;
    private javax.swing.JButton seven;
    private javax.swing.JLabel text1;
    // End of variables declaration//GEN-END:variables
}
