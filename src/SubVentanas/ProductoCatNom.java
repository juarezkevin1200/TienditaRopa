
package SubVentanas;

import Ventanas.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProductoCatNom extends javax.swing.JFrame {

    
    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();

    DefaultTableModel modelo;

    public void ListaCategoria() {
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM CATEGORIA");

            Object[] persona = new Object[2];
            modelo = (DefaultTableModel) TablaDatosC.getModel();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                persona[0] = rs.getString("NOMBRE_CATEGORIA");
                persona[1] = rs.getString("TIPO_PRENDA");
                modelo.addRow(persona);
            }
            TablaDatosC.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public ProductoCatNom() {
        initComponents();
        setLocationRelativeTo(null);
        ListaCategoria();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TablaPrenda = new javax.swing.JScrollPane();
        TablaDatosC = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatosC.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatosC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID producto", "Categoria"
            }
        ));
        TablaDatosC.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatosC.setColumnSelectionAllowed(true);
        TablaDatosC.setEditingColumn(1);
        TablaDatosC.setEditingRow(1);
        TablaDatosC.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatosC.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatosC.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaPrenda.setViewportView(TablaDatosC);

        jPanel1.add(TablaPrenda, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 320, 200));

        jLabel1.setFont(new java.awt.Font("Vivaldi", 2, 28)); // NOI18N
        jLabel1.setText("Relación Producto-Categoria");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 280, -1));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jPanel1.add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(-90, 0, 490, 320));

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
            java.util.logging.Logger.getLogger(ProductoCatNom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductoCatNom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductoCatNom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductoCatNom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductoCatNom().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JTable TablaDatosC;
    private javax.swing.JScrollPane TablaPrenda;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
