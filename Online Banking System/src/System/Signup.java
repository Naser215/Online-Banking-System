package System;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class Signup extends javax.swing.JFrame 
{
    public Signup() 
    {
        initComponents();
        SinFirstname.setBackground(new java.awt.Color(0,0,0,1));
        SinLastname.setBackground(new java.awt.Color(0,0,0,1));
        SinUsername.setBackground(new java.awt.Color(0,0,0,1));
        SinPassword.setBackground(new java.awt.Color(0,0,0,1));
        SinConfirm.setBackground(new java.awt.Color(0,0,0,1));
        SinPhone.setBackground(new java.awt.Color(0,0,0,1));
        SinID.setBackground(new java.awt.Color(0,0,0,1));
        SinCard.setBackground(new java.awt.Color(0,0,0,1));
        SinExpiry.setBackground(new java.awt.Color(0,0,0,1));
        SinCVV.setBackground(new java.awt.Color(0,0,0,1));
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel19 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        SinFirstname = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        SinLastname = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        SinUsername = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        SinPassword = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        SinConfirm = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        SinPhone = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        SinID = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        SinCard = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        SinExpiry = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        SinCVV = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        BtnLogin = new javax.swing.JButton();
        Efirstname = new javax.swing.JLabel();
        Ecvv = new javax.swing.JLabel();
        Eusername = new javax.swing.JLabel();
        Ephone = new javax.swing.JLabel();
        Eid = new javax.swing.JLabel();
        Ecard = new javax.swing.JLabel();
        Eexpiry = new javax.swing.JLabel();
        Elastname = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Epassword = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(25, 118, 211));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Online Banking");
        setMinimumSize(new java.awt.Dimension(920, 440));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(920, 440));

        jPanel2.setBackground(new java.awt.Color(25, 118, 211));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setText("Created by Nasser");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 110, -1));

        SinFirstname.setFont(SinFirstname.getFont().deriveFont(SinFirstname.getFont().getSize()+2f));
        SinFirstname.setForeground(new java.awt.Color(255, 255, 255));
        SinFirstname.setBorder(null);
        SinFirstname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinFirstnameActionPerformed(evt);
            }
        });
        SinFirstname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinFirstnameKeyReleased(evt);
            }
        });
        jPanel2.add(SinFirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 80, 240, 30));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("_________________________________________");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 290, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(199, 226, 255));
        jLabel5.setText("First name");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, 341, -1));

        SinLastname.setFont(SinLastname.getFont().deriveFont(SinLastname.getFont().getSize()+2f));
        SinLastname.setForeground(new java.awt.Color(255, 255, 255));
        SinLastname.setBorder(null);
        SinLastname.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SinLastnameMouseClicked(evt);
            }
        });
        SinLastname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinLastnameActionPerformed(evt);
            }
        });
        SinLastname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinLastnameKeyReleased(evt);
            }
        });
        jPanel2.add(SinLastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 240, 30));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("_________________________________________");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 290, 30));

        SinUsername.setFont(SinUsername.getFont().deriveFont(SinUsername.getFont().getSize()+2f));
        SinUsername.setForeground(new java.awt.Color(255, 255, 255));
        SinUsername.setBorder(null);
        SinUsername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinUsernameActionPerformed(evt);
            }
        });
        SinUsername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinUsernameKeyReleased(evt);
            }
        });
        jPanel2.add(SinUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, 240, 30));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("_________________________________________");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 290, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(199, 226, 255));
        jLabel10.setText("Last name");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 341, -1));

        SinPassword.setFont(SinPassword.getFont().deriveFont(SinPassword.getFont().getSize()+2f));
        SinPassword.setForeground(new java.awt.Color(255, 255, 255));
        SinPassword.setBorder(null);
        SinPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinPasswordActionPerformed(evt);
            }
        });
        SinPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinPasswordKeyReleased(evt);
            }
        });
        jPanel2.add(SinPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, 240, 30));

        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("_________________________________________");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 290, 30));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(199, 226, 255));
        jLabel12.setText("Password");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 260, 341, -1));

        SinConfirm.setFont(SinConfirm.getFont().deriveFont(SinConfirm.getFont().getSize()+2f));
        SinConfirm.setForeground(new java.awt.Color(255, 255, 255));
        SinConfirm.setBorder(null);
        SinConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinConfirmActionPerformed(evt);
            }
        });
        jPanel2.add(SinConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 350, 240, 30));

        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("_________________________________________");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, 290, 30));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(199, 226, 255));
        jLabel14.setText("Confirm password");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 330, 341, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(199, 226, 255));
        jLabel15.setText("Username");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 341, -1));

        SinPhone.setFont(SinPhone.getFont().deriveFont(SinPhone.getFont().getSize()+2f));
        SinPhone.setForeground(new java.awt.Color(255, 255, 255));
        SinPhone.setBorder(null);
        SinPhone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinPhoneActionPerformed(evt);
            }
        });
        SinPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinPhoneKeyReleased(evt);
            }
        });
        jPanel2.add(SinPhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 80, 240, 30));

        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("_________________________________________");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 90, 290, 30));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(199, 226, 255));
        jLabel17.setText("Phone number");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 60, 341, -1));

        SinID.setFont(SinID.getFont().deriveFont(SinID.getFont().getSize()+2f));
        SinID.setForeground(new java.awt.Color(255, 255, 255));
        SinID.setBorder(null);
        SinID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinIDActionPerformed(evt);
            }
        });
        SinID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinIDKeyReleased(evt);
            }
        });
        jPanel2.add(SinID, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 140, 240, 30));

        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("_________________________________________");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 150, 290, 30));

        SinCard.setFont(SinCard.getFont().deriveFont(SinCard.getFont().getSize()+2f));
        SinCard.setForeground(new java.awt.Color(255, 255, 255));
        SinCard.setText("xxxx-xxxx-xxxx-xxxx");
        SinCard.setBorder(null);
        SinCard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinCardActionPerformed(evt);
            }
        });
        SinCard.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinCardKeyReleased(evt);
            }
        });
        jPanel2.add(SinCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 210, 240, 30));

        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("_________________________________________");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 220, 290, 30));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(199, 226, 255));
        jLabel21.setText("ID number");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 120, 341, -1));

        SinExpiry.setFont(SinExpiry.getFont().deriveFont(SinExpiry.getFont().getSize()+2f));
        SinExpiry.setForeground(new java.awt.Color(255, 255, 255));
        SinExpiry.setText("00/00");
        SinExpiry.setBorder(null);
        SinExpiry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinExpiryActionPerformed(evt);
            }
        });
        SinExpiry.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinExpiryKeyReleased(evt);
            }
        });
        jPanel2.add(SinExpiry, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 280, 240, 30));

        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("_________________________________________");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 290, 290, 30));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(199, 226, 255));
        jLabel23.setText("Expiry date");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 260, 341, -1));

        SinCVV.setFont(SinCVV.getFont().deriveFont(SinCVV.getFont().getSize()+2f));
        SinCVV.setForeground(new java.awt.Color(255, 255, 255));
        SinCVV.setBorder(null);
        SinCVV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SinCVVActionPerformed(evt);
            }
        });
        SinCVV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SinCVVKeyReleased(evt);
            }
        });
        jPanel2.add(SinCVV, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 350, 240, 30));

        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("_________________________________________");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 360, 290, 30));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(199, 226, 255));
        jLabel25.setText("CVV");
        jPanel2.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 330, 341, -1));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(199, 226, 255));
        jLabel26.setText("Card number");
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 190, 341, -1));

        BtnLogin.setBackground(new java.awt.Color(255, 255, 255));
        BtnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnLogin.setForeground(new java.awt.Color(25, 118, 211));
        BtnLogin.setText("Confirm");
        BtnLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLoginActionPerformed(evt);
            }
        });
        jPanel2.add(BtnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 370, 230, 40));

        Efirstname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Efirstname.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Efirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, 40, 30));

        Ecvv.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ecvv.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Ecvv, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 340, 40, 30));

        Eusername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Eusername.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Eusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 210, 40, 30));

        Ephone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ephone.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Ephone, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 70, 40, 30));

        Eid.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Eid.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Eid, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 130, 40, 30));

        Ecard.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Ecard.setForeground(new java.awt.Color(255, 0, 0));
        Ecard.setText("Error");
        jPanel2.add(Ecard, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 200, 40, 30));

        Eexpiry.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Eexpiry.setForeground(new java.awt.Color(255, 0, 0));
        Eexpiry.setText("Error");
        jPanel2.add(Eexpiry, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 270, 40, 30));

        Elastname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Elastname.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Elastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 140, 40, 30));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(199, 226, 255));
        jLabel1.setText("Already have an account ?");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 410, 150, 20));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Login");
        jLabel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 410, 50, 20));

        Epassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Epassword.setForeground(new java.awt.Color(255, 0, 0));
        jPanel2.add(Epassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 280, 40, 30));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setBackground(new java.awt.Color(25, 118, 211));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(25, 118, 211));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("        Signup");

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 874, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 50));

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

        setSize(new java.awt.Dimension(916, 438));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel2MouseClicked

    private void SinFirstnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinFirstnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinFirstnameActionPerformed

    private void SinLastnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinLastnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinLastnameActionPerformed

    private void SinUsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinUsernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinUsernameActionPerformed

    private void SinPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinPasswordActionPerformed

    private void SinPhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinPhoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinPhoneActionPerformed

    private void SinIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinIDActionPerformed

    private void SinCardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinCardActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinCardActionPerformed

    private void SinExpiryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinExpiryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinExpiryActionPerformed

    private void SinCVVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinCVVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinCVVActionPerformed

    private void BtnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLoginActionPerformed
 
        String Firstname = SinFirstname.getText();
        String Lastname = SinLastname.getText();
        String Username = SinUsername.getText();
        String Password = SinPassword.getText();
        String Confirmpass = SinConfirm.getText();
        String Phone = SinPhone.getText();
        String ID = SinID.getText();
        String Cardnum = SinCard.getText();
        String Expiry = SinExpiry.getText();
        String CVV = SinCVV.getText();
        if(Firstname.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter your First name", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Lastname.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter your Last name", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Username.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a Username", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Password.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a Password", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Confirmpass.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a Password", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Phone.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a Phone number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (ID.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter an ID", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Cardnum.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a Card number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (Expiry.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter an Expiry date", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (CVV.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "You should enter a CVV", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if (!Password.equals(Confirmpass))
        {
            JOptionPane.showMessageDialog(this, "Password doesn't match", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if(Efirstname.getText() == "Error" || Elastname.getText() == "Error" || Eusername.getText() == "Error" || Epassword.getText() == "Error" || Ephone.getText() == "Error" || Eid.getText() == "Error" || Ecard.getText() == "Error" || Eexpiry.getText() == "Error" || Ecvv.getText() == "Error")
        {
           JOptionPane.showMessageDialog(this, "Please fix the Errors", "Error", JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            try 
            {
                Data f = new Data(Firstname, Lastname, Username, Password, Phone, ID, Cardnum, Expiry, CVV);
                if(f.CheckSignup() == false)
                {
                    if(f.CheckUserName() == false)
                    {
                        JOptionPane.showMessageDialog(this, "This username is already exists", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(f.CheckPhoneNumber() == false)
                    {
                        JOptionPane.showMessageDialog(this, "This phone number is already exists", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(f.CheckIDNumber() == false)
                    {
                        JOptionPane.showMessageDialog(this, "This ID is already exists", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(f.CheckCardNumber() == false)
                    {
                        JOptionPane.showMessageDialog(this, "This card number is already exists", "Error", JOptionPane.ERROR_MESSAGE);
                    }   
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "You are sigen up successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    f.WriteSignup();
                    dispose();
                    Login l = new Login();
                    l.setVisible(true);
                }
            }
            catch (Exception ex) 
            {
                Logger.getLogger(Signup.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_BtnLoginActionPerformed

    private void SinConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SinConfirmActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SinConfirmActionPerformed

    private void SinFirstnameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinFirstnameKeyReleased
        String PATTERN="[a-zA-Z]{1,10}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinFirstname.getText());
        if(!match.matches())
        {
            Efirstname.setText("Error");
        }
        else
        {
            Efirstname.setText(null);
        }
    }//GEN-LAST:event_SinFirstnameKeyReleased

    private void SinLastnameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SinLastnameMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SinLastnameMouseClicked

    private void SinLastnameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinLastnameKeyReleased
        String PATTERN="[a-zA-Z]{1,10}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinLastname.getText());
        if(!match.matches())
        {
            Elastname.setText("Error");
        }
        else
        {
            Elastname.setText(null);
        }
    }//GEN-LAST:event_SinLastnameKeyReleased

    private void SinUsernameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinUsernameKeyReleased
        String PATTERN="[a-zA-Z0-9,_]{1,15}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinUsername.getText());
        if(!match.matches())
        {
            Eusername.setText("Error");
        }
        else
        {
            Eusername.setText(null);
        }
    }//GEN-LAST:event_SinUsernameKeyReleased

    private void SinPhoneKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinPhoneKeyReleased
        String PATTERN="[0-9]{11}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinPhone.getText());
        if(!match.matches())
        {
            Ephone.setText("Error");
        }
        else
        {
            Ephone.setText(null);
        }
    }//GEN-LAST:event_SinPhoneKeyReleased

    private void SinIDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinIDKeyReleased
        String PATTERN="[0-9]{14}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinID.getText());
        if(!match.matches())
        {
            Eid.setText("Error");
        }
        else
        {
            Eid.setText(null);
        }
    }//GEN-LAST:event_SinIDKeyReleased

    private void SinCardKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinCardKeyReleased
        String PATTERN="[0-9,-]{19}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinCard.getText());
        if(!match.matches())
        {
            Ecard.setText("Error");
        }
        else
        {
            Ecard.setText(null);
        }
    }//GEN-LAST:event_SinCardKeyReleased

    private void SinExpiryKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinExpiryKeyReleased
        String PATTERN="[0-9,/]{5}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinExpiry.getText());
        if(!match.matches())
        {
            Eexpiry.setText("Error");
        }
        else
        {
            Eexpiry.setText(null);
        }
    }//GEN-LAST:event_SinExpiryKeyReleased

    private void SinCVVKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinCVVKeyReleased
        String PATTERN="[0-9]{3}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinCVV.getText());
        if(!match.matches())
        {
            Ecvv.setText("Error");
        }
        else
        {
            Ecvv.setText(null);
        }
    }//GEN-LAST:event_SinCVVKeyReleased

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        dispose();
        Login l1 = new Login();
        l1.setVisible(true);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void SinPasswordKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SinPasswordKeyReleased
        String PATTERN="[a-zA-Z0-9!-+,@,^,_,=]{5,25}";
        Pattern patt = Pattern.compile(PATTERN);
        Matcher match = patt.matcher(SinPassword.getText());
        if(!match.matches())
        {
            Epassword.setText("Error");
        }
        else
        {
            Epassword.setText(null);
        }
    }//GEN-LAST:event_SinPasswordKeyReleased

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
            java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Signup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnLogin;
    private javax.swing.JLabel Ecard;
    private javax.swing.JLabel Ecvv;
    private javax.swing.JLabel Eexpiry;
    private javax.swing.JLabel Efirstname;
    private javax.swing.JLabel Eid;
    private javax.swing.JLabel Elastname;
    private javax.swing.JLabel Epassword;
    private javax.swing.JLabel Ephone;
    private javax.swing.JLabel Eusername;
    private javax.swing.JTextField SinCVV;
    private javax.swing.JTextField SinCard;
    private javax.swing.JTextField SinConfirm;
    private javax.swing.JTextField SinExpiry;
    private javax.swing.JTextField SinFirstname;
    private javax.swing.JTextField SinID;
    private javax.swing.JTextField SinLastname;
    private javax.swing.JTextField SinPassword;
    private javax.swing.JTextField SinPhone;
    private javax.swing.JTextField SinUsername;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
