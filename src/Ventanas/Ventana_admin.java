package Ventanas;

import SubVentanas.ClientesDatos;
import SubVentanas.ProductosAdmin;
import SubVentanas.Repartidores;

public class Ventana_admin extends javax.swing.JFrame {

    
    public Ventana_admin() {
        initComponents();
        setLocationRelativeTo(null);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo_Prueba = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        BarraMenú = new javax.swing.JMenuBar();
        Repartidores = new javax.swing.JMenu();
        Productos = new javax.swing.JMenu();
        Cliente = new javax.swing.JMenu();
        DatosCliente = new javax.swing.JMenuItem();
        Salir = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ADMINISTRADOR");
        setMinimumSize(new java.awt.Dimension(580, 353));
        setResizable(false);

        Fondo_Prueba.setBackground(new java.awt.Color(255, 225, 229));
        Fondo_Prueba.setForeground(new java.awt.Color(255, 153, 204));
        Fondo_Prueba.setMaximumSize(new java.awt.Dimension(900, 500));
        Fondo_Prueba.setMinimumSize(new java.awt.Dimension(900, 500));
        Fondo_Prueba.setPreferredSize(new java.awt.Dimension(900, 500));
        Fondo_Prueba.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoAdministrador1.png"))); // NOI18N
        Fondo_Prueba.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 580, -1));

        Repartidores.setText("REPARTIDORES");
        Repartidores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Repartidores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RepartidoresMouseClicked(evt);
            }
        });
        BarraMenú.add(Repartidores);

        Productos.setText("PRODUCTOS");
        Productos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Productos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProductosMouseClicked(evt);
            }
        });
        BarraMenú.add(Productos);

        Cliente.setText("CLIENTE");
        Cliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        DatosCliente.setText("DATOS");
        DatosCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DatosCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DatosClienteMouseClicked(evt);
            }
        });
        DatosCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DatosClienteActionPerformed(evt);
            }
        });
        Cliente.add(DatosCliente);

        BarraMenú.add(Cliente);

        Salir.setText("SALIR");
        Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jMenuItem2.setText("SALIR DE MI CUENTA");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        Salir.add(jMenuItem2);

        BarraMenú.add(Salir);

        setJMenuBar(BarraMenú);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fondo_Prueba, javax.swing.GroupLayout.PREFERRED_SIZE, 580, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fondo_Prueba, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        Interfaz a = new Interfaz();
        a.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void RepartidoresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RepartidoresMouseClicked
        Repartidores objeto = new Repartidores();
        objeto.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_RepartidoresMouseClicked

    private void ProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProductosMouseClicked
        ProductosAdmin objeto = new ProductosAdmin();
        objeto.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_ProductosMouseClicked

    private void DatosClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DatosClienteMouseClicked
        ClientesDatos objeto = new ClientesDatos();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_DatosClienteMouseClicked

    private void DatosClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DatosClienteActionPerformed
        ClientesDatos objeto = new ClientesDatos();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_DatosClienteActionPerformed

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
            java.util.logging.Logger.getLogger(Ventana_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventana_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventana_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar BarraMenú;
    private javax.swing.JMenu Cliente;
    private javax.swing.JMenuItem DatosCliente;
    private javax.swing.JPanel Fondo_Prueba;
    private javax.swing.JMenu Productos;
    private javax.swing.JMenu Repartidores;
    private javax.swing.JMenu Salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuItem jMenuItem2;
    // End of variables declaration//GEN-END:variables
}
