
package SubVentanas;

import Ventanas.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RepartidoresVisualizar extends javax.swing.JFrame {
    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs, rs1;
    PreparedStatement ps, ps1;
    DefaultTableModel modelo;
    DefaultTableModel modelo1;
    
     
    public void Lista(){
        try{
            ps = cc.conectar().prepareStatement("SELECT * FROM REPARTIDORES");
                        
            Object[] persona = new Object[5];
            modelo = (DefaultTableModel)TablaDatos.getModel();
            rs =ps.executeQuery();
            while(rs.next()){
                persona[0]= rs.getString("ID_REPARTIDOR");
                persona[1]= rs.getString("NOMBRE");
                persona[2]= rs.getString("FECHA_CONTRATACION");
                persona[3]= rs.getString("SUELDO");
                persona[4]= rs.getString("TELEFONO");
                
                modelo.addRow(persona);
            }
            
            TablaDatos.setModel(modelo);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        } 
    }
    
    public void Lista2(){
        try{
           ps1 = cc.conectar().prepareStatement("SELECT * FROM CAMIONETAS");  
            Object[] persona1 = new Object[4];
            modelo1 = (DefaultTableModel)TablaCamioneta.getModel();
            
            rs1 =ps1.executeQuery();
            while(rs1.next()){
                persona1[0]= rs1.getString("REPARTIDOR");
                persona1[1]= rs1.getString("PLACAS");
                persona1[2]= rs1.getString("COLOR");
                persona1[3]= rs1.getString("MODELO");
                modelo1.addRow(persona1);
            }
            TablaCamioneta.setModel(modelo1);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        } 
    }
    
    public RepartidoresVisualizar() {
        initComponents();
        setLocationRelativeTo(null);
        Lista();
        Lista2();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TablaRepartidor = new javax.swing.JScrollPane();
        TablaDatos = new javax.swing.JTable();
        TablaCamionetas = new javax.swing.JScrollPane();
        TablaCamioneta = new javax.swing.JTable();
        Return = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatos.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID repartidor", "Nombre", "Fecha Contrato", "Sueldo", "Telefono"
            }
        ));
        TablaDatos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatos.setEditingColumn(1);
        TablaDatos.setEditingRow(1);
        TablaDatos.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatos.setRowSelectionAllowed(false);
        TablaDatos.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaRepartidor.setViewportView(TablaDatos);

        jPanel1.add(TablaRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 590, 130));

        TablaCamioneta.setBackground(new java.awt.Color(255, 204, 255));
        TablaCamioneta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "REPARTIDOR", "PLACAS", "MODELO", "COLOR"
            }
        ));
        TablaCamioneta.setGridColor(new java.awt.Color(0, 0, 0));
        TablaCamioneta.setRowSelectionAllowed(false);
        TablaCamioneta.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaCamioneta.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaCamionetas.setViewportView(TablaCamioneta);

        jPanel1.add(TablaCamionetas, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, 590, 110));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel1.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 340, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jLabel2.setToolTipText("");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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
        Repartidores objeto = new Repartidores();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ReturnMouseClicked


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
            java.util.logging.Logger.getLogger(RepartidoresVisualizar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RepartidoresVisualizar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RepartidoresVisualizar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RepartidoresVisualizar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RepartidoresVisualizar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Return;
    private javax.swing.JTable TablaCamioneta;
    private javax.swing.JScrollPane TablaCamionetas;
    private javax.swing.JTable TablaDatos;
    private javax.swing.JScrollPane TablaRepartidor;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
