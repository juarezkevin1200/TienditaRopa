package SubVentanas;

import Ventanas.Conexion;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PedidoCliente extends javax.swing.JFrame {

    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    DefaultTableModel modelo;
    
    public void ListaPedido() {
        try {
            PreparedStatement ps = conn.prepareStatement("select * pedidos where CLIENTE = ?;");

            ps.setString(1, ProductosCliente.NumCli.getText());
            ResultSet rs = ps.executeQuery();

            Object[] persona = new Object[4];
            modelo = (DefaultTableModel) TablaDatosP.getModel();

            while (rs.next()) {
                persona[0] = rs.getString("ID_PEDIDO");
                persona[1] = rs.getString("CANTIDAD_PRODUCTOS");
                persona[2] = rs.getString("PRODUCTO");
                persona[3] = rs.getString("CLIENTE");
                modelo.addRow(persona);
            }
            TablaDatosP.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void CantidadProductos() {

        String SQL = "{call CantidadProductos(?)}";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setString(1, ProductosCliente.NumCli.getText());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                NumPro.setText(rs.getString("SUM(CANTIDAD_PRODUCTOS)"));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

    public void CantidadPedidos() {

        String SQL = "{call CantidadPedidos(?)}";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setString(1, ProductosCliente.NumCli.getText());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                CANTIDAD2.setText(rs.getString("COUNT(ID_PEDIDO)"));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

    public PedidoCliente() {
        initComponents();
        setLocationRelativeTo(null);
        ListaPedido();
        CantidadProductos();
        CantidadPedidos();

    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TablaPrenda = new javax.swing.JScrollPane();
        TablaDatosP = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        CANTIDAD1 = new javax.swing.JLabel();
        LETRA1 = new javax.swing.JLabel();
        CANTIDAD2 = new javax.swing.JLabel();
        LETRA2 = new javax.swing.JLabel();
        NumPro = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatosP.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatosP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID pedido", "Cantidad", "Producto", "Nombre"
            }
        ));
        TablaDatosP.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatosP.setColumnSelectionAllowed(true);
        TablaDatosP.setEditingColumn(1);
        TablaDatosP.setEditingRow(1);
        TablaDatosP.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatosP.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatosP.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaPrenda.setViewportView(TablaDatosP);
        TablaDatosP.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        jPanel1.add(TablaPrenda, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 420, 170));

        jLabel1.setFont(new java.awt.Font("Vivaldi", 2, 48)); // NOI18N
        jLabel1.setText("Productos añadidos");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 330, -1));

        CANTIDAD1.setText("LA CANTIDAD DE PRODUCTOS: ");
        jPanel1.add(CANTIDAD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, -1, -1));

        LETRA1.setText("USTED HA HECHO");
        jPanel1.add(LETRA1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, -1, -1));
        jPanel1.add(CANTIDAD2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 300, -1, -1));

        LETRA2.setText("PEDIDOS");
        jPanel1.add(LETRA2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 300, -1, -1));
        jPanel1.add(NumPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 270, -1, -1));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoProductosClientes.png"))); // NOI18N
        jPanel1.add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 370));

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
            java.util.logging.Logger.getLogger(PedidoCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PedidoCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PedidoCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PedidoCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PedidoCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel CANTIDAD1;
    private javax.swing.JLabel CANTIDAD2;
    private javax.swing.JLabel FONDO;
    private javax.swing.JLabel LETRA1;
    private javax.swing.JLabel LETRA2;
    private javax.swing.JLabel NumPro;
    private javax.swing.JTable TablaDatosP;
    private javax.swing.JScrollPane TablaPrenda;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
