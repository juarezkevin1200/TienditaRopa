package SubVentanas;

import Ventanas.Conexion;
import Ventanas.Ventana_usuarios;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.concurrent.ThreadLocalRandom;


public class ProductosCliente extends javax.swing.JFrame {

    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs;
    PreparedStatement ps;
    DefaultTableModel modelo;
    
    // CODIGO PARA LA FECHA ACTUAL
    LocalDate AHORA = LocalDate.now();

    
    
    public void PRODUCTOS(JComboBox Productos) {
        String SQL = "select * from productos;";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            rs = pst.executeQuery();

            while (rs.next()) {
                Productos.addItem(rs.getString("ID_PRODUCTO"));
            }
        } catch (SQLException e) {
            try {
                rs.close();
                JOptionPane.showMessageDialog(null, e);
            } catch (SQLException ex) {
                Logger.getLogger(ProductosCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void REPARTIDORES(JComboBox Repartidor) {
        String SQL = "select * from REPARTIDORES;";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            rs = pst.executeQuery();

            while (rs.next()) {
                Repartidor.addItem(rs.getString("ID_REPARTIDOR"));
            }
        } catch (SQLException e) {
            try {
                rs.close();
                JOptionPane.showMessageDialog(null, e);
            } catch (SQLException ex) {
                Logger.getLogger(ProductosCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void Lista() {
        try {
            ps = conn.prepareStatement("SELECT * FROM PRODUCTOS;");
            Object[] persona = new Object[6];
            modelo = (DefaultTableModel) TablaDatosPC.getModel();
            rs = ps.executeQuery();
            while (rs.next()) {
                persona[0] = rs.getString("ID_PRODUCTO");
                persona[1] = rs.getString("PRECIO");
                persona[2] = rs.getString("TALLA");
                persona[3] = rs.getString("STOCK");
                persona[4] = rs.getString("DESCRIPCION");
                persona[5] = rs.getString("NCATEGORIA");

                modelo.addRow(persona);
            }

            TablaDatosPC.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void GuardarPedido() {

        int longitud = (int) (Math.random() * 10 + 1);
        int numeroAleatorioEnRango = ThreadLocalRandom.current().nextInt(1, 10);

        // El banco de caracteres
        String banco = "1234567890";
        // La cadena en donde iremos agregando un carácter aleatorio
        String cadena = "";
        for (int x = 0; x < longitud; x++) {
            int indiceAleatorio = numeroAleatorioEnRango;
            char caracterAleatorio = banco.charAt(indiceAleatorio);
            cadena += caracterAleatorio;
        }

        try {
            PreparedStatement pst = cc.conectar().prepareStatement("call AGREGAR_PEDIDO(?,?,?,?,?,?);");

            pst.setString(1, cadena);
            pst.setString(2, AHORA.format(DateTimeFormatter.ISO_DATE));
            pst.setInt(3, Integer.parseInt(CantidadProductos.getText()));
            pst.setInt(4,Integer.parseInt(NumCli.getText()));
            pst.setString(5, Productos.getSelectedItem().toString());
            pst.setString(6, Repartidor.getSelectedItem().toString());
           // pst.setString(6, CantidadProductos.getText());
            

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "PRODUCTO CREADO CORRECTAMENTE");
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

    public void EliminarPedido() {

        String SQL = "{call ELIMINAR_PEDIDO(?)}";

        try {
            PreparedStatement pst = conn.prepareStatement(SQL);

            pst.setString(1, IDpedido.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "PEDIDO ELIMINADO CORRECTAMENTE");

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

    public void BuscarCliente() {

        String SQL = "select * from clientes where ID_USUARIO = ?;";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setInt(1, Integer.parseInt(Usuario.getText()));
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Cliente.setText(rs.getString("ID_USUARIO"));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }
    
    public ProductosCliente() {
        initComponents();
        setLocationRelativeTo(null);
        Lista();
        REPARTIDORES(Repartidor);
        PRODUCTOS( Productos);
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TablaRepartidor = new javax.swing.JScrollPane();
        TablaDatosPC = new javax.swing.JTable();
        CantidadProductos = new javax.swing.JTextField();
        Productos = new javax.swing.JComboBox<>();
        Repartidor = new javax.swing.JComboBox<>();
        IrCat = new javax.swing.JButton();
        NumCli = new javax.swing.JTextField();
        Cliente = new javax.swing.JLabel();
        GuardarPed = new javax.swing.JButton();
        ModificarPed = new javax.swing.JButton();
        EliminarPed = new javax.swing.JButton();
        IDpedido = new javax.swing.JTextField();
        Visualizar = new javax.swing.JButton();
        Usuario = new javax.swing.JTextField();
        Buscar = new javax.swing.JButton();
        Return = new javax.swing.JButton();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablaDatosPC.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatosPC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID producto", "Precio", "Talla", "Stock", "Descripcion", "Categoria"
            }
        ));
        TablaDatosPC.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatosPC.setEditingColumn(1);
        TablaDatosPC.setEditingRow(1);
        TablaDatosPC.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatosPC.setRowSelectionAllowed(false);
        TablaDatosPC.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatosPC.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaRepartidor.setViewportView(TablaDatosPC);

        jPanel1.add(TablaRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 790, 240));

        CantidadProductos.setText("CANTIDAD PRODUCTOS");
        CantidadProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CantidadProductosActionPerformed(evt);
            }
        });
        jPanel1.add(CantidadProductos, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 340, 170, -1));

        Productos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PRODUCTO" }));
        Productos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProductosActionPerformed(evt);
            }
        });
        jPanel1.add(Productos, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 370, 170, -1));

        Repartidor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "REPARTIDOR" }));
        Repartidor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RepartidorActionPerformed(evt);
            }
        });
        jPanel1.add(Repartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 400, 170, -1));

        IrCat.setText("Categoria");
        IrCat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                IrCatMouseClicked(evt);
            }
        });
        jPanel1.add(IrCat, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 270, -1, -1));

        NumCli.setText("CLIENTE");
        jPanel1.add(NumCli, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 330, 70, -1));

        Cliente.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jPanel1.add(Cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, 30, 20));

        GuardarPed.setText("GUARDAR");
        GuardarPed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GuardarPedMouseClicked(evt);
            }
        });
        jPanel1.add(GuardarPed, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 450, -1, -1));

        ModificarPed.setText("MODIFICAR");
        ModificarPed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ModificarPedMouseClicked(evt);
            }
        });
        jPanel1.add(ModificarPed, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 450, -1, -1));

        EliminarPed.setText("Eliminar");
        EliminarPed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EliminarPedMouseClicked(evt);
            }
        });
        jPanel1.add(EliminarPed, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, -1, -1));

        IDpedido.setText("ID pedido");
        jPanel1.add(IDpedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 80, -1));

        Visualizar.setText("VISUALIZAR PEDIDO");
        Visualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VisualizarMouseClicked(evt);
            }
        });
        jPanel1.add(Visualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 360, 150, -1));

        Usuario.setText("Usuario");
        jPanel1.add(Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 290, 100, -1));

        Buscar.setText("Buscar");
        Buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BuscarMouseClicked(evt);
            }
        });
        jPanel1.add(Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 290, 80, -1));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel1.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 450, -1, -1));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoProductosClientes.png"))); // NOI18N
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

    private void CantidadProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CantidadProductosActionPerformed
        
    }//GEN-LAST:event_CantidadProductosActionPerformed

    private void ProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProductosActionPerformed
     
    }//GEN-LAST:event_ProductosActionPerformed

    private void RepartidorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RepartidorActionPerformed
        
    }//GEN-LAST:event_RepartidorActionPerformed

    private void IrCatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_IrCatMouseClicked
        ProductoCatNom a = new ProductoCatNom();
        a.setVisible(true);
    }//GEN-LAST:event_IrCatMouseClicked

    private void GuardarPedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GuardarPedMouseClicked
        GuardarPedido();
    }//GEN-LAST:event_GuardarPedMouseClicked

    private void EliminarPedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarPedMouseClicked
        EliminarPedido();
    }//GEN-LAST:event_EliminarPedMouseClicked

    private void ModificarPedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ModificarPedMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ModificarPedMouseClicked

    private void VisualizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VisualizarMouseClicked
        PedidoCliente objeto = new PedidoCliente();
        objeto.setVisible(true);
        
    }//GEN-LAST:event_VisualizarMouseClicked

    private void BuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BuscarMouseClicked
        BuscarCliente();
    }//GEN-LAST:event_BuscarMouseClicked

    private void ReturnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReturnMouseClicked
        Ventana_usuarios objeto = new Ventana_usuarios();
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
            java.util.logging.Logger.getLogger(ProductosCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductosCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductosCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductosCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductosCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscar;
    private javax.swing.JTextField CantidadProductos;
    public static javax.swing.JLabel Cliente;
    private javax.swing.JButton EliminarPed;
    private javax.swing.JLabel FONDO;
    private javax.swing.JButton GuardarPed;
    private javax.swing.JTextField IDpedido;
    private javax.swing.JButton IrCat;
    private javax.swing.JButton ModificarPed;
    public static javax.swing.JTextField NumCli;
    private javax.swing.JComboBox<String> Productos;
    private javax.swing.JComboBox<String> Repartidor;
    private javax.swing.JButton Return;
    private javax.swing.JTable TablaDatosPC;
    private javax.swing.JScrollPane TablaRepartidor;
    private javax.swing.JTextField Usuario;
    private javax.swing.JButton Visualizar;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
