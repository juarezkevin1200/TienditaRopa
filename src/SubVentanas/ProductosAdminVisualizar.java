package SubVentanas;

import Ventanas.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProductosAdminVisualizar extends javax.swing.JFrame {
    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs;
    PreparedStatement ps;
    DefaultTableModel modelo;

     public void Lista(){
        try{
            ps = conn.prepareStatement("SELECT * FROM PRODUCTOS");
                     
            Object[] persona = new Object[6];
            modelo = (DefaultTableModel)TablaDatos.getModel();
            rs =ps.executeQuery();
            while(rs.next()){
                persona[0]= rs.getString("ID_PRODUCTO");
                persona[1]= rs.getString("PRECIO");
                persona[2]= rs.getString("TALLA");
                persona[3]= rs.getString("STOCK");
                persona[4]= rs.getString("DESCRIPCION");
                persona[5]= rs.getString("NCATEGORIA");
                
                modelo.addRow(persona);
            }
            
            TablaDatos.setModel(modelo);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        } 
    }
   
    
    

    public ProductosAdminVisualizar() {
        initComponents();
        setLocationRelativeTo(null);
        Lista();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        TablaRepartidor = new javax.swing.JScrollPane();
        TablaDatos = new javax.swing.JTable();
        Return = new javax.swing.JButton();
        Fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatos.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID producto", "Precio", "Talla", "Stock", "Descripcion", "Categoria"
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

        jPanel2.add(TablaRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 620, 260));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel2.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 340, -1, -1));

        Fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jPanel2.add(Fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ReturnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReturnMouseClicked
        ProductosAdmin objeto = new ProductosAdmin();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ReturnMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductosAdminVisualizar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Fondo;
    private javax.swing.JButton Return;
    private javax.swing.JTable TablaDatos;
    private javax.swing.JScrollPane TablaRepartidor;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
