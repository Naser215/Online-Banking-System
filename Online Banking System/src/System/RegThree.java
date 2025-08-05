package System;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class RegThree extends javax.swing.JFrame 
{

    public RegThree()
    {
        initComponents();
        Amount.setBackground(new java.awt.Color(0,0,0,1));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        text = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        mo = new javax.swing.JComboBox<>();
        inte = new javax.swing.JLabel();
        note3 = new javax.swing.JLabel();
        note1 = new javax.swing.JLabel();
        min = new javax.swing.JLabel();
        note2 = new javax.swing.JLabel();
        seven = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        Amount = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Online Banking");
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
        text.setText("Three Regular");
        jPanel1.add(text, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 0, 850, 64));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/back.png"))); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 0, 40, 29));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 70));

        mo.setBackground(new java.awt.Color(255, 255, 255));
        mo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mo.setForeground(new java.awt.Color(25, 118, 211));
        mo.setMaximumRowCount(3);
        mo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "Monthely", "Quartely", "Semi-annually" }));
        mo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moActionPerformed(evt);
            }
        });
        jPanel2.add(mo, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 200, -1));

        inte.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        inte.setForeground(new java.awt.Color(255, 255, 255));
        inte.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        inte.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(inte, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 150, 140, 20));

        note3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        note3.setForeground(new java.awt.Color(255, 255, 255));
        note3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        note3.setToolTipText("");
        note3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(note3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 240, 330, 30));

        note1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        note1.setForeground(new java.awt.Color(255, 255, 255));
        note1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        note1.setToolTipText("");
        note1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(note1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 200, 330, 30));

        min.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        min.setForeground(new java.awt.Color(255, 255, 255));
        min.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        min.setToolTipText("");
        min.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(min, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 170, 250, 20));

        note2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        note2.setForeground(new java.awt.Color(255, 255, 255));
        note2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        note2.setToolTipText("");
        note2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(note2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 220, 330, 30));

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
        jPanel2.add(seven, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 370, 270, 40));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(199, 226, 255));
        jLabel7.setText("Amount");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 290, 341, -1));

        Amount.setFont(Amount.getFont().deriveFont(Amount.getFont().getSize()+2f));
        Amount.setForeground(new java.awt.Color(255, 255, 255));
        Amount.setBorder(null);
        Amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AmountActionPerformed(evt);
            }
        });
        Amount.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                AmountKeyReleased(evt);
            }
        });
        jPanel2.add(Amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 310, 240, 30));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("__________________________________________");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 320, 280, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Interest payment frequency");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 180, -1));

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

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        dispose();
        RegularC mm = new RegularC();
        mm.setVisible(true);
    }//GEN-LAST:event_jLabel1MouseClicked

    private void moActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_moActionPerformed
        if(mo.getSelectedItem()=="Monthely")
        {
            inte.setText("Interest rate : 9.50%");
            min.setText("Minimum Booking EGP 1,000");
            note1.setText("Note that you can't break your certificates before ");
            note2.setText("6 months and if you didn't complete the 3 years ");
            note3.setText("we will take 70% of your intersts");
        }
        else if(mo.getSelectedItem()=="Quartely")
        {
            inte.setText("Interest rate : 9.75%");
            min.setText("Minimum Booking EGP 1,000");
            note1.setText("Note that you can't break your certificates before ");
            note2.setText("6 months and if you didn't complete the 3 years ");
            note3.setText("we will take 70% of your intersts");
        }
        else if(mo.getSelectedItem()=="Semi-annually")
        {
            inte.setText("Interest rate : 10%");
            min.setText("Minimum Booking EGP 1,000");
            note1.setText("Note that you can't break your certificates before ");
            note2.setText("6 months and if you didn't complete the 3 years ");
            note3.setText("we will take 70% of your intersts");
        }
        else
        {
            min.setText("");
            inte.setText("");
            note1.setText("");
            note2.setText("");
            note3.setText("");
        }
    }//GEN-LAST:event_moActionPerformed

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel3MouseClicked

    private void sevenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sevenMouseClicked
        float per = 0;
        int month=1, times=1;
        if(mo.getSelectedItem()=="Monthely")
        {
            per = 9.50f;
            month = 1;
            times = (12*3)/month;
        }
        else if(mo.getSelectedItem()=="Quartely")
        {
            per = 9.75f;
            month = 3;
            times = (12*3)/month;
        }
        else if(mo.getSelectedItem()=="Semi-annually")
        {
            per = 10f;
            month = 6;
            times = (12*3)/month;
        }
        String PATTERN="[0-9]{1,100}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(Amount.getText());
        if(mo.getSelectedItem()=="Select")
       {
           JOptionPane.showMessageDialog(this, "Please select a frequency", "Error", JOptionPane.ERROR_MESSAGE);
       }
       else if(!match.matches())
        {
            JOptionPane.showMessageDialog(this, "You should enter a number", "Error", JOptionPane.ERROR_MESSAGE);
        }
       else
       {
            Data d = new Data();
            int am = Integer.parseInt(Amount.getText());
            per = (((am*per)/100)*3)/times;
            try 
            {
                d.CurrentAccount();
            } 
            catch (Exception ex)
            {
                Logger.getLogger(RegThree.class.getName()).log(Level.SEVERE, null, ex);
            }
            if (am<1000)
            {
                JOptionPane.showMessageDialog(this, "You can't enter a number less than 1000", "Error", JOptionPane.ERROR_MESSAGE);
            }
            else if (am>d.money)
            {
                JOptionPane.showMessageDialog(this, "You don't have enough money", "Error", JOptionPane.ERROR_MESSAGE);
            }
             else
            {
                try {
                    if(!d.Checkcert(d.uname) == true)
                    {
                        JOptionPane.showMessageDialog(this, "You can't have more than 1 certificates", "Error", JOptionPane.ERROR_MESSAGE);       
                    } 
                    else
                    {
                        d.writecert(d.uname, am, per, times, month);
                        JOptionPane.showMessageDialog(this, "Your certificate has been done successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                        d.Withdraw(am);
                        d.Refresh();

                    }
                } catch (Exception ex) 
                {
                    Logger.getLogger(RegThree.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
       }   
    }//GEN-LAST:event_sevenMouseClicked

    private void sevenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sevenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sevenActionPerformed

    private void AmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AmountActionPerformed

    private void AmountKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AmountKeyReleased

    }//GEN-LAST:event_AmountKeyReleased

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
            java.util.logging.Logger.getLogger(RegThree.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegThree.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegThree.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegThree.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegThree().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Amount;
    private javax.swing.JLabel inte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel min;
    private javax.swing.JComboBox<String> mo;
    private javax.swing.JLabel note1;
    private javax.swing.JLabel note2;
    private javax.swing.JLabel note3;
    private javax.swing.JButton seven;
    private javax.swing.JLabel text;
    // End of variables declaration//GEN-END:variables
}
