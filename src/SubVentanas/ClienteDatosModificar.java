
package SubVentanas;

import Ventanas.Conexion;
import Ventanas.Interfaz;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ClienteDatosModificar extends javax.swing.JFrame {

    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs;
    PreparedStatement ps;
    DefaultTableModel modelo;
    
      public void BuscarCliente() {

        String SQL = "select * from clientes where NOMBRE_USUARIO = ?";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setString(1, Usuario.getText());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                ID.setText(rs.getString("ID_USUARIO"));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

      public void ModificarProducto() {
        try {
            PreparedStatement pst = cc.conectar().prepareStatement("call MODIFICAR_CLIENTE(?,?,?,?,?,?,?,?,?,?,?);");

            String pass = String.valueOf(Contraseña.getPassword());
            
            pst.setInt(1, Integer.parseInt(ID.getText()));
            pst.setString(2, Nombre.getText());
            pst.setString(3, ApellidoPat.getText());
            pst.setString(4, ApellidoMat.getText());
            pst.setString(5, Usuario.getText());
            pst.setString(6, pass);
            pst.setString(7, Calle.getText());
            pst.setString(8, CodigoPostal.getText());
            pst.setString(9,Numero.getText());
            pst.setString(10,Ciudad.getText());
            pst.setString(11,Telefono.getText());
            
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "USUARIO ACTUALIZADO CORRECTAMENTE");

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            try {
                cc.desconectar();
            } catch (Exception ex) {
            }
        }
    }

      public void EliminarPedido() {

        String SQL = "{call ELIMINAR_CLIENTE(?)}";

        try {
            PreparedStatement pst = conn.prepareStatement(SQL);

              int ventanaYesNotCancel = JOptionPane.showConfirmDialog(null, "¿Quieres eliminar tu cuenta?", "Javadesde0.com", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
              //0=yes, 1=no, 2=cancel
            if (ventanaYesNotCancel == 0) {
                pst.setString(1, ID.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "TU CUENTA HA SIDO ELIMINADA");
                Interfaz a = new Interfaz();
                a.setVisible(true);
                this.dispose();
            } else if (ventanaYesNotCancel == 1) {

            } else if (ventanaYesNotCancel == 2) {

              }

          } catch (SQLException ex) {
              JOptionPane.showMessageDialog(null, "Mientras tengas productos activos, no podras eliminar tu cuenta");
         JOptionPane.showMessageDialog(null, ex);
         
          } catch (Exception ex) {
              System.out.println(ex.getMessage());
          } finally {
              try {
                  cc.desconectar();
              } catch (Exception ex) {
              }
          }
    }

      
      
      
      
      
      
    public ClienteDatosModificar() {
        initComponents();
        setLocationRelativeTo(null);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Nombre = new javax.swing.JTextField();
        ApellidoPat = new javax.swing.JTextField();
        ApellidoMat = new javax.swing.JTextField();
        Usuario = new javax.swing.JTextField();
        Calle = new javax.swing.JTextField();
        Telefono = new javax.swing.JTextField();
        Contraseña = new javax.swing.JPasswordField();
        Numero = new javax.swing.JTextField();
        CodigoPostal = new javax.swing.JTextField();
        Ciudad = new javax.swing.JTextField();
        Buscar = new javax.swing.JButton();
        ID = new javax.swing.JLabel();
        Letras = new javax.swing.JLabel();
        Eliminar = new javax.swing.JButton();
        Actualizar = new javax.swing.JButton();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Vivaldi", 2, 36)); // NOI18N
        jLabel2.setText("Modificar Datos");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 0, 230, -1));

        Nombre.setText("NOMBRE");
        jPanel1.add(Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 130, -1));

        ApellidoPat.setText("APELLIDO PATERNO");
        jPanel1.add(ApellidoPat, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 130, -1));

        ApellidoMat.setText("APELLIDO MATERNO");
        jPanel1.add(ApellidoMat, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 130, -1));

        Usuario.setText("USUARIO");
        jPanel1.add(Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, 150, -1));

        Calle.setText("CALLE");
        Calle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalleActionPerformed(evt);
            }
        });
        jPanel1.add(Calle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 130, -1));

        Telefono.setText("TELEFONO");
        jPanel1.add(Telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 130, -1));

        Contraseña.setText("CONTRASEÑA");
        jPanel1.add(Contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 150, -1));

        Numero.setText("NUMERO");
        jPanel1.add(Numero, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 130, -1));

        CodigoPostal.setText("CODIGO POSTAL");
        jPanel1.add(CodigoPostal, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 130, -1));

        Ciudad.setText("CIUDAD");
        jPanel1.add(Ciudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 130, -1));

        Buscar.setText("BUSCAR");
        Buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BuscarMouseClicked(evt);
            }
        });
        jPanel1.add(Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, -1, -1));

        ID.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jPanel1.add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 130, 80, 40));

        Letras.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        Letras.setText("Tu ID es:");
        jPanel1.add(Letras, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 140, -1, -1));

        Eliminar.setText("ELIMINAR");
        Eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EliminarMouseClicked(evt);
            }
        });
        jPanel1.add(Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 240, -1, -1));

        Actualizar.setText("ACTUALIZAR");
        Actualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ActualizarMouseClicked(evt);
            }
        });
        jPanel1.add(Actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 200, -1, -1));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fondo1.png"))); // NOI18N
        jPanel1.add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 390));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CalleActionPerformed

    private void BuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BuscarMouseClicked
        BuscarCliente();
    }//GEN-LAST:event_BuscarMouseClicked

    private void ActualizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ActualizarMouseClicked
        ModificarProducto();
    }//GEN-LAST:event_ActualizarMouseClicked

    private void EliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarMouseClicked
        EliminarPedido();
    }//GEN-LAST:event_EliminarMouseClicked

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
            java.util.logging.Logger.getLogger(ClienteDatosModificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClienteDatosModificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClienteDatosModificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClienteDatosModificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClienteDatosModificar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Actualizar;
    private javax.swing.JTextField ApellidoMat;
    private javax.swing.JTextField ApellidoPat;
    private javax.swing.JButton Buscar;
    private javax.swing.JTextField Calle;
    private javax.swing.JTextField Ciudad;
    private javax.swing.JTextField CodigoPostal;
    private javax.swing.JPasswordField Contraseña;
    private javax.swing.JButton Eliminar;
    private javax.swing.JLabel FONDO;
    private javax.swing.JLabel ID;
    private javax.swing.JLabel Letras;
    private javax.swing.JTextField Nombre;
    private javax.swing.JTextField Numero;
    private javax.swing.JTextField Telefono;
    private javax.swing.JTextField Usuario;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
