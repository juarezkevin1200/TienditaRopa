package SubVentanas;

import Ventanas.Conexion;
import Ventanas.Ventana_admin;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;



public class ProductosAdmin extends javax.swing.JFrame {

    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();

    DefaultTableModel modelo, modelo1;

    public void CATEGORIAS(JComboBox Categoria) {
        String SQL = "SELECT NOMBRE_CATEGORIA FROM CATEGORIA";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Categoria.addItem(rs.getString("NOMBRE_CATEGORIA"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void AgregarCategoria() {
        String SQL = "call categoria(?,?);";

        try {
            PreparedStatement pst = cc.conectar().prepareStatement(SQL);

            pst.setString(1, NombreCAT.getText());
            pst.setString(2, TipoPRENDA.getSelectedItem().toString());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "CATEGORIA CREADA CORRECTAMENTE");
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO: \n" + e.getMessage());
        }
    }

    public void EliminarCategoria() {

        String SQL = "{call ELIMINAR_CATEGORIA (?)}";

        try {
            PreparedStatement pst = cc.conectar().prepareStatement(SQL);

            pst.setString(1, NombreCAT.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "CATEGORIA ELIMINADA CORRECTAMENTE");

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

    public void GuardarProducto() {

        try {
            PreparedStatement pst = cc.conectar().prepareStatement("call AGREGAR_PRODUCTO (?,?,?,?,?,?,?);");

            pst.setString(1, IDproducto.getText());
            pst.setFloat(2, Float.parseFloat(Precio.getText()));
            pst.setString(3, Talla.getSelectedItem().toString());
            pst.setString(4, "NULL");
            pst.setInt(5,Integer.parseInt(Stock.getText()));
            pst.setString(6, Descripcion.getText());
            pst.setString(7, Categoria.getSelectedItem().toString());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "PRODUCTO CREADO CORRECTAMENTE");
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

    public void ModificarProducto() {
        try {
            PreparedStatement pst = cc.conectar().prepareStatement("call MODIFICAR_PRODUCTO(?,?,?,?,?,?,?);");

            pst.setString(1, IDproducto.getText());
            pst.setFloat(2, Float.parseFloat(Precio.getText()));
            pst.setString(3, Talla.getSelectedItem().toString());
            pst.setString(4, "NULL");
            pst.setInt(5,Integer.parseInt(Stock.getText()));
            pst.setString(6, Descripcion.getText());
            pst.setString(7, Categoria.getSelectedItem().toString());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "PRODUCTO ACTUALIZADO CORRECTAMENTE");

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

    public void EliminarProducto() {

        String SQL = "call ELIMINAR_PRODUCTO (?);";

        try {
            PreparedStatement pst = conn.prepareStatement(SQL);

            pst.setString(1, IDproducto.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "PRODUCTO ELIMINADO CORRECTAMENTE");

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

    public void BuscarProducto() {

        String SQL = "SELECT * FROM PRODUCTOS WHERE ID_PRODUCTO = ?;";
        try {
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setString(1, IDproducto.getText());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Precio.setText(rs.getString("PRECIO"));
                Talla.setSelectedItem(rs.getString("TALLA"));
                Stock.setText(rs.getString("STOCK"));
                Descripcion.setText(rs.getString("DESCRIPCION"));
                Categoria.setSelectedItem(rs.getString("NCATEGORIA"));
            } else {
                JOptionPane.showMessageDialog(null, "No existen registros");
            }
        } catch (HeadlessException | SQLException e) {

            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
    }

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

    public void ListaCategoria2() {
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM PRODUCTOS");

            Object[] persona1 = new Object[2];
            modelo1 = (DefaultTableModel) TablaDatosP.getModel();
            ResultSet rs1 = ps.executeQuery();
            while (rs1.next()) {
                persona1[0] = rs1.getString("ID_PRODUCTO");
                persona1[1] = rs1.getString("NCATEGORIA");
                modelo1.addRow(persona1);
            }
            TablaDatosP.setModel(modelo1);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

     
    public ProductosAdmin() {
        initComponents();
        ListaCategoria();
        ListaCategoria2();
        CATEGORIAS(Categoria);
        setLocationRelativeTo(null);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        IDproducto = new javax.swing.JTextField();
        Stock = new javax.swing.JTextField();
        Descripcion = new javax.swing.JTextField();
        Talla = new javax.swing.JComboBox<>();
        Visualizar = new javax.swing.JButton();
        Return = new javax.swing.JButton();
        Buscar = new javax.swing.JButton();
        Guardar = new javax.swing.JButton();
        Modificar = new javax.swing.JButton();
        Eliminar = new javax.swing.JButton();
        TipoPRENDA = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        GuardarCAT = new javax.swing.JButton();
        NombreCAT = new javax.swing.JTextField();
        Categoria = new javax.swing.JComboBox<>();
        TablaPrenda = new javax.swing.JScrollPane();
        TablaDatosP = new javax.swing.JTable();
        TablaCategoria = new javax.swing.JScrollPane();
        TablaDatosC = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        EliminarCAT = new javax.swing.JButton();
        Precio = new javax.swing.JTextField();
        IMAGEN = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setFocusable(false);
        setResizable(false);

        jPanel1.setMaximumSize(new java.awt.Dimension(700, 400));
        jPanel1.setMinimumSize(new java.awt.Dimension(700, 400));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        IDproducto.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        IDproducto.setText("ID producto");
        IDproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDproductoActionPerformed(evt);
            }
        });
        jPanel1.add(IDproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 80, -1));

        Stock.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Stock.setText("STOCK");
        Stock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StockActionPerformed(evt);
            }
        });
        jPanel1.add(Stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, 160, -1));

        Descripcion.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Descripcion.setText("DESCRIPCIÓN");
        jPanel1.add(Descripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 160, -1));

        Talla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TALLA", "XS", "S", "M", "G", "XG" }));
        jPanel1.add(Talla, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 200, 100, -1));

        Visualizar.setText("VISUALIZAR");
        Visualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VisualizarMouseClicked(evt);
            }
        });
        jPanel1.add(Visualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 340, -1, -1));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel1.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 340, -1, -1));

        Buscar.setText("BUSCAR");
        Buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BuscarMouseClicked(evt);
            }
        });
        jPanel1.add(Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, -1, -1));

        Guardar.setText("Guardar");
        Guardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GuardarMouseClicked(evt);
            }
        });
        jPanel1.add(Guardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 330, -1, -1));

        Modificar.setText("Modificar");
        Modificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ModificarMouseClicked(evt);
            }
        });
        jPanel1.add(Modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 330, -1, -1));

        Eliminar.setText("Eliminar");
        Eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EliminarMouseClicked(evt);
            }
        });
        jPanel1.add(Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 360, -1, -1));

        TipoPRENDA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TIPO", "PANTALONES", "BLUSAS", "CAMISAS", "SUDADERAS", "VESTIDOS" }));
        jPanel1.add(TipoPRENDA, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, 190, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Debe existir una categoria para añadir un producto");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 10, -1, 20));

        GuardarCAT.setText("Guardar");
        GuardarCAT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GuardarCATMouseClicked(evt);
            }
        });
        jPanel1.add(GuardarCAT, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 190, -1, -1));

        NombreCAT.setText("CATEGORIA");
        jPanel1.add(NombreCAT, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 120, 190, -1));

        Categoria.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CATEGORIA" }));
        Categoria.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Categoria.setPreferredSize(new java.awt.Dimension(150, 22));
        Categoria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CategoriaMouseClicked(evt);
            }
        });
        jPanel1.add(Categoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 160, 30));

        TablaDatosP.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatosP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID producto", "Categoria"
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
        TablaDatosP.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        jPanel1.add(TablaPrenda, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 250, 80));

        TablaDatosC.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatosC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre Categoria", "Tipo Prenda"
            }
        ));
        TablaDatosC.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatosC.setEditingColumn(1);
        TablaDatosC.setEditingRow(1);
        TablaDatosC.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatosC.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatosC.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaCategoria.setViewportView(TablaDatosC);

        jPanel1.add(TablaCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 30, 250, 80));

        jLabel2.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        jLabel2.setText("Ingrese 5 caracteres ");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, -1, 30));

        EliminarCAT.setText("Eliminar");
        EliminarCAT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EliminarCATMouseClicked(evt);
            }
        });
        jPanel1.add(EliminarCAT, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 190, -1, -1));

        Precio.setText("PRECIO");
        jPanel1.add(Precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 100, -1));

        IMAGEN.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                IMAGENAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jPanel1.add(IMAGEN, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 150, 240, 190));

        FONDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jPanel1.add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void StockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StockActionPerformed

    private void ReturnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReturnMouseClicked
        Ventana_admin objeto = new Ventana_admin();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ReturnMouseClicked

    private void IDproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDproductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDproductoActionPerformed

    private void GuardarCATMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GuardarCATMouseClicked
        AgregarCategoria();
    }//GEN-LAST:event_GuardarCATMouseClicked

    private void CategoriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CategoriaMouseClicked

    }//GEN-LAST:event_CategoriaMouseClicked

    private void EliminarCATMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarCATMouseClicked
        EliminarCategoria();
    }//GEN-LAST:event_EliminarCATMouseClicked

    private void GuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GuardarMouseClicked
        GuardarProducto();
    }//GEN-LAST:event_GuardarMouseClicked

    private void IMAGENAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_IMAGENAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_IMAGENAncestorAdded

    private void ModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ModificarMouseClicked
        ModificarProducto();
    }//GEN-LAST:event_ModificarMouseClicked

    private void BuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BuscarMouseClicked
        BuscarProducto();
    }//GEN-LAST:event_BuscarMouseClicked

    private void EliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarMouseClicked
        EliminarProducto();
    }//GEN-LAST:event_EliminarMouseClicked

    private void VisualizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VisualizarMouseClicked
        ProductosAdminVisualizar objeto = new ProductosAdminVisualizar();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_VisualizarMouseClicked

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
            java.util.logging.Logger.getLogger(ProductosAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductosAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductosAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductosAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductosAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscar;
    private javax.swing.JComboBox<String> Categoria;
    private javax.swing.JTextField Descripcion;
    private javax.swing.JButton Eliminar;
    private javax.swing.JButton EliminarCAT;
    private javax.swing.JLabel FONDO;
    private javax.swing.JButton Guardar;
    private javax.swing.JButton GuardarCAT;
    private javax.swing.JTextField IDproducto;
    private javax.swing.JLabel IMAGEN;
    private javax.swing.JButton Modificar;
    private javax.swing.JTextField NombreCAT;
    private javax.swing.JTextField Precio;
    private javax.swing.JButton Return;
    private javax.swing.JTextField Stock;
    private javax.swing.JScrollPane TablaCategoria;
    private javax.swing.JTable TablaDatosC;
    private javax.swing.JTable TablaDatosP;
    private javax.swing.JScrollPane TablaPrenda;
    private javax.swing.JComboBox<String> Talla;
    private javax.swing.JComboBox<String> TipoPRENDA;
    private javax.swing.JButton Visualizar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables


}
