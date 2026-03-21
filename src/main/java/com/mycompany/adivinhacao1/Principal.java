/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.adivinhacao1;

import java.util.Random;

public class Principal extends javax.swing.JFrame {
 
    Random gerador = new Random();
    
    int sorteio = gerador.nextInt(11);
    
    public Principal() {
        initComponents();
        setResizable(false);
        setLocationRelativeTo(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblResultado = new javax.swing.JLabel();
        lblAviso = new javax.swing.JLabel();
        lblAviso1 = new javax.swing.JLabel();
        txtInserirNumero = new javax.swing.JTextField();
        btnNovo = new javax.swing.JButton();
        btnChutar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tente adivinhar o número");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 20, 410, 40);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), null), "Número", null, null, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        lblResultado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblResultado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblResultado, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(lblResultado, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(140, 70, 120, 110);

        lblAviso.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lblAviso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(lblAviso);
        lblAviso.setBounds(0, 200, 410, 40);

        lblAviso1.setFont(new java.awt.Font("Comic Sans MS", 1, 16)); // NOI18N
        lblAviso1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAviso1.setText("Tente a sorte! ");
        jPanel1.add(lblAviso1);
        lblAviso1.setBounds(0, 250, 410, 40);

        txtInserirNumero.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        txtInserirNumero.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(txtInserirNumero);
        txtInserirNumero.setBounds(150, 300, 110, 60);

        btnNovo.setBackground(new java.awt.Color(204, 204, 255));
        btnNovo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        btnNovo.setText("Novo");
        jPanel1.add(btnNovo);
        btnNovo.setBounds(160, 420, 90, 30);

        btnChutar.setBackground(new java.awt.Color(255, 204, 204));
        btnChutar.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        btnChutar.setText("Chutar");
        btnChutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChutarActionPerformed(evt);
            }
        });
        jPanel1.add(btnChutar);
        btnChutar.setBounds(160, 380, 90, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnChutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChutarActionPerformed
        int valor = Integer.parseInt(txtInserirNumero.getText());
        
        if(sorteio == valor){
            lblAviso.setText("Você acertou!");
        }else{
            lblAviso.setText("Você errou!");
        }
        
        System.out.println(valor);
    }//GEN-LAST:event_btnChutarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new Principal().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChutar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblAviso;
    private javax.swing.JLabel lblAviso1;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JTextField txtInserirNumero;
    // End of variables declaration//GEN-END:variables
}
