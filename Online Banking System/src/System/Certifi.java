package System;
public class Certifi extends javax.swing.JFrame {
    public Certifi()
    {
        initComponents();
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
        Plus = new javax.swing.JButton();
        Premium = new javax.swing.JButton();
        Prime = new javax.swing.JButton();
        Regular = new javax.swing.JButton();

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
        text.setText("Certificates");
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

        Plus.setBackground(new java.awt.Color(255, 255, 255));
        Plus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Plus.setForeground(new java.awt.Color(25, 118, 211));
        Plus.setText("Plus");
        Plus.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Plus.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PlusMouseClicked(evt);
            }
        });
        Plus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlusActionPerformed(evt);
            }
        });
        jPanel2.add(Plus, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 270, 270, 40));

        Premium.setBackground(new java.awt.Color(255, 255, 255));
        Premium.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Premium.setForeground(new java.awt.Color(25, 118, 211));
        Premium.setText("Premium");
        Premium.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Premium.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PremiumMouseClicked(evt);
            }
        });
        Premium.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PremiumActionPerformed(evt);
            }
        });
        jPanel2.add(Premium, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 270, 270, 40));

        Prime.setBackground(new java.awt.Color(255, 255, 255));
        Prime.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Prime.setForeground(new java.awt.Color(25, 118, 211));
        Prime.setText("Prime");
        Prime.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Prime.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PrimeMouseClicked(evt);
            }
        });
        Prime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrimeActionPerformed(evt);
            }
        });
        jPanel2.add(Prime, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, 270, 40));

        Regular.setBackground(new java.awt.Color(255, 255, 255));
        Regular.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Regular.setForeground(new java.awt.Color(25, 118, 211));
        Regular.setText("Regular");
        Regular.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Regular.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RegularMouseClicked(evt);
            }
        });
        Regular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegularActionPerformed(evt);
            }
        });
        jPanel2.add(Regular, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 170, 270, 40));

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
        MainMenu mm = new MainMenu();
        mm.setVisible(true);
    }//GEN-LAST:event_jLabel1MouseClicked

    private void PlusMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PlusMouseClicked
        dispose();
        PLusC sc = new PLusC();
        sc.setVisible(true);
    }//GEN-LAST:event_PlusMouseClicked

    private void PlusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PlusActionPerformed

    private void PremiumMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PremiumMouseClicked
        dispose();
        PremiumC PC = new PremiumC();
        PC.setVisible(true);
    }//GEN-LAST:event_PremiumMouseClicked

    private void PremiumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PremiumActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PremiumActionPerformed

    private void PrimeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrimeMouseClicked
        dispose();
        PrimeC pc = new PrimeC();
        pc.setVisible(true);
    }//GEN-LAST:event_PrimeMouseClicked

    private void PrimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrimeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PrimeActionPerformed

    private void RegularMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RegularMouseClicked
        dispose();
        RegularC RC = new RegularC();
        RC.setVisible(true);
    }//GEN-LAST:event_RegularMouseClicked

    private void RegularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegularActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RegularActionPerformed

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel3MouseClicked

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
            java.util.logging.Logger.getLogger(Certifi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Certifi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Certifi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Certifi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Certifi().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Plus;
    private javax.swing.JButton Premium;
    private javax.swing.JButton Prime;
    private javax.swing.JButton Regular;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel text;
    // End of variables declaration//GEN-END:variables
}
