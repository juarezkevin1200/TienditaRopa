package SubVentanas;

import Ventanas.Conexion;
import Ventanas.Ventana_admin;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ClientesDatos extends javax.swing.JFrame {
Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs;
    PreparedStatement ps;
    DefaultTableModel modelo;

    public void Lista() {
        try {
            ps = conn.prepareStatement("SELECT * FROM CLIENTES;");

            Object[] persona = new Object[7];
            modelo = (DefaultTableModel) TablaDatos.getModel();
            rs = ps.executeQuery();
            while (rs.next()) {
                persona[0] = rs.getString("ID_USUARIO");
                persona[1] = rs.getString("NOMBRE");
                persona[2] = rs.getString("APELLIDO_PAT");
                persona[3] = rs.getString("NOMBRE_USUARIO");
                persona[4] = rs.getString("CIUDAD");
                persona[5] = rs.getString("CP");
                //persona[6] = rs.getString("ID_PEDIDO");

                modelo.addRow(persona);
            }

            TablaDatos.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    
    public void CantidadClientes() {

        String SQL = "SELECT count(*) FROM CLIENTES;";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                CanCli.setText(rs.getString(1));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO: \n" + e.getMessage());
        }
    }


    public ClientesDatos() {
        initComponents();
        setLocationRelativeTo(null);
        Lista();
        CantidadClientes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TablaClientes = new javax.swing.JScrollPane();
        TablaDatos = new javax.swing.JTable();
        Return = new javax.swing.JButton();
        CanCli = new javax.swing.JLabel();
        LETRA1 = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatos.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID usuario", "Nombre", "Apellido", "Usuario", "Ciudad", "CP", "Pedidos"
            }
        ));
        TablaDatos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatos.setEditingColumn(1);
        TablaDatos.setEditingRow(1);
        TablaDatos.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatos.setRowSelectionAllowed(false);
        TablaDatos.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaClientes.setViewportView(TablaDatos);

        jPanel1.add(TablaClientes, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 620, 240));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel1.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 340, -1, -1));

        CanCli.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel1.add(CanCli, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 285, 50, 40));

        LETRA1.setText("ACTUALMENTE HAY            CLIENTES");
        jPanel1.add(LETRA1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 300, -1, -1));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jPanel1.add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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

    private void ReturnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReturnMouseClicked
        Ventana_admin objeto = new Ventana_admin();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ReturnMouseClicked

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
            java.util.logging.Logger.getLogger(ClientesDatos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClientesDatos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClientesDatos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClientesDatos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClientesDatos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel CanCli;
    private javax.swing.JLabel FONDO;
    private javax.swing.JLabel LETRA1;
    private javax.swing.JButton Return;
    private javax.swing.JScrollPane TablaClientes;
    private javax.swing.JTable TablaDatos;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
