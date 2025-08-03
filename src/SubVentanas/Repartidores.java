package SubVentanas;

import Ventanas.Conexion;
import Ventanas.Ventana_admin;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class Repartidores extends javax.swing.JFrame {
    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();
    ResultSet rs;
    PreparedStatement ps, ps1;
    DefaultTableModel modelo,modelo1;
    
    public void Lista(){
        try{
            ps = cc.conectar().prepareStatement("SELECT * FROM REPARTIDORES");
                        
            Object[] persona = new Object[2];
            modelo = (DefaultTableModel)TablaDatos.getModel();
            rs =ps.executeQuery();
            while(rs.next()){
                persona[0]= rs.getString("ID_REPARTIDOR");
                persona[1]= rs.getString("NOMBRE");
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
                        
            Object[] persona = new Object[2];
            modelo1 = (DefaultTableModel)TablaDatos1.getModel();
            rs =ps1.executeQuery();
            while(rs.next()){
                persona[0]= rs.getString("PLACAS");
                persona[1]= rs.getString("REPARTIDOR");
                modelo1.addRow(persona);
            }
            TablaDatos1.setModel(modelo1);            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        } 
    }
    
    
    public void AgregarRepartidor(){
                                              
        String SQL = "call AGREGAR_REPARTIDOR (?,?,?,?,?);";
                      
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
           
            pst.setString(1, IDrepartidor.getText());
            pst.setString(2, NombreRepartidor.getText());
            pst.setString(3, Telefono.getText());
            pst.setString(4, FechaContrato.getText());
            pst.setString(5, SueldoRepartidor.getText());
            
            
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "REPARTIDOR CREADO CORRECTAMENTE");                   
        }catch(HeadlessException | SQLException e){
            
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }       
    }  
    
    public void AgregarCamioneta(){                                          
        String SQL = "call AGREGAR_CAMIONETAS (?,?,?,?);";
                      
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
           
            pst.setString(1, PlacasC.getText() );
            pst.setString(2, Color.getSelectedItem().toString());
            pst.setString(3, Modelo.getSelectedItem().toString());
            pst.setString(4, Repartidor.getText());

            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "CAMIONETA AÑADIDA CORRECTAMENTE");                   
        }catch(HeadlessException | SQLException e){
            
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO");
            JOptionPane.showMessageDialog(null, e.getMessage());
            
        }       
    }  
    
    public void ModificarRepartidor(){

        String SQL = "call MODIFICAR_REPARTIDOR (?,?,?,?,?);";
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            
            pst.setString(1, IDrepartidor.getText());
            pst.setString(2, NombreRepartidor.getText());
            pst.setString(3, FechaContrato.getText());
            pst.setString(4, SueldoRepartidor.getText());
            pst.setString(5, Telefono.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "REPARTIDOR ACTUALIZADO CORRECTAMENTE"); 
            
        }catch(SQLException ex){
            System.out.println(ex.getMessage());
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            try{
                ps.close();
                cc.desconectar();
            }catch(Exception ex){}
        }
    }
    
    public void ModificarCamioneta(){

        String SQL = "call MODIFICAR_CAMIONETA (?,?,?,?);";
        
 //       UPDATE CAMIONETAS SET REPARTIDOR = 'REP123A', COLOR ='VERDE', MODELO = 'FERRARI' WHERE  PLACAS = 'A-123B';
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            
            pst.setString(1, PlacasC.getText());
            pst.setString(2, Color.getSelectedItem().toString());  //Cambiar ComboBox por un JTextField
            pst.setString(3, Modelo.getSelectedItem().toString()); //Cambiar ComboBox por un JTextField
            pst.setString(4, Repartidor.getText());
            
            pst.executeUpdate(); 
            JOptionPane.showMessageDialog(null, "CAMIONETA ACTUALIZADA CORRECTAMENTE");
            
        }catch(SQLException ex){
            System.out.println(ex.getMessage());
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            try{
                ps.close();
                cc.desconectar();
            }catch(Exception ex){}
        }
    }

    public void EliminarRepartidor(){
        String SQL = "call ELIMINAR_REPARTIDOR (?);";
        
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            
            pst.setString(1, IDrepartidor.getText());
            
            pst.executeUpdate(); 
            JOptionPane.showMessageDialog(null, "REPARTIDOR ELIMINADO CORRECTAMENTE");
            
        }catch(SQLException ex){
            System.out.println(ex.getMessage());
            JOptionPane.showMessageDialog(null, "NO SE PUEDE ELIMINAR");
            JOptionPane.showMessageDialog(null, "EL REPARTIDOR TIENE A SU CARGO UNA CAMIONETA");
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            try{
                ps.close();
                cc.desconectar();
            }catch(Exception ex){}
        }
    }

    public void EliminarCamioneta(){

        String SQL = "call ELIMINAR_CAMIONETA (?);";
        
 //       UPDATE CAMIONETAS SET REPARTIDOR = 'REP123A', COLOR ='VERDE', MODELO = 'FERRARI' WHERE  PLACAS = 'A-123B';
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            
            pst.setString(1, PlacasC.getText());
            
            pst.executeUpdate(); 
            JOptionPane.showMessageDialog(null, "CAMIONETA ELIMINADA CORRECTAMENTE");
            
        }catch(SQLException ex){
            System.out.println(ex.getMessage());
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            try{
                ps.close();
                cc.desconectar();
            }catch(Exception ex){}
        }
    }

    public void BuscarRepartidor(){
            
         String SQL = "SELECT * FROM REPARTIDORES WHERE ID_REPARTIDOR = ?";
          try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            pst.setString(1, IDrepartidor.getText());
            rs = pst.executeQuery();
            
            if(rs.next()){
                NombreRepartidor.setText(rs.getString("NOMBRE"));
                SueldoRepartidor.setText(rs.getString("SUELDO"));
                FechaContrato.setText(rs.getString("FECHA_CONTRATACION"));
                Telefono.setText(rs.getString("TELEFONO"));
            }else{
                JOptionPane.showMessageDialog(null, "No existen registros");
            }                
        }catch(HeadlessException | SQLException e){
            
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO" + e.getMessage());
        }
}
    
    public Repartidores() {
        initComponents();
        setLocationRelativeTo(null);
        Lista();
        Lista2();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Repartidor = new javax.swing.JTextField();
        IDrepartidor = new javax.swing.JTextField();
        NombreRepartidor = new javax.swing.JTextField();
        SueldoRepartidor = new javax.swing.JTextField();
        FechaContrato = new javax.swing.JTextField();
        Telefono = new javax.swing.JTextField();
        PlacasC = new javax.swing.JTextField();
        Color = new javax.swing.JComboBox<>();
        Modelo = new javax.swing.JComboBox<>();
        Eliminar1 = new javax.swing.JButton();
        Eliminar = new javax.swing.JButton();
        ModificarC = new javax.swing.JButton();
        Modificar = new javax.swing.JButton();
        Guardar = new javax.swing.JButton();
        GuardarC = new javax.swing.JButton();
        Return = new javax.swing.JButton();
        Exp = new javax.swing.JLabel();
        ID_exp = new javax.swing.JLabel();
        SUELDO_exp = new javax.swing.JLabel();
        FECHA_exp = new javax.swing.JLabel();
        VisualizarV = new javax.swing.JButton();
        TablaRepartidor1 = new javax.swing.JScrollPane();
        TablaDatos1 = new javax.swing.JTable();
        TablaRepartidor = new javax.swing.JScrollPane();
        TablaDatos = new javax.swing.JTable();
        BuscarRep = new javax.swing.JButton();
        FondoRepartidores = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("REPARTIDORES");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setMinimumSize(new java.awt.Dimension(700, 400));
        setName("VentanaRepartidores"); // NOI18N
        setResizable(false);
        setSize(new java.awt.Dimension(700, 400));

        jPanel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.setMaximumSize(new java.awt.Dimension(700, 400));
        jPanel1.setMinimumSize(new java.awt.Dimension(700, 400));
        jPanel1.setName("REPARTIDORES"); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(700, 400));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Repartidor.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Repartidor.setText("ID REPARTIDOR");
        Repartidor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RepartidorMouseClicked(evt);
            }
        });
        Repartidor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RepartidorActionPerformed(evt);
            }
        });
        jPanel1.add(Repartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 270, 260, -1));

        IDrepartidor.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        IDrepartidor.setText("ID repartidor");
        IDrepartidor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                IDrepartidorMouseClicked(evt);
            }
        });
        jPanel1.add(IDrepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 110, -1));

        NombreRepartidor.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        NombreRepartidor.setText("NOMBRE");
        NombreRepartidor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NombreRepartidorMouseClicked(evt);
            }
        });
        NombreRepartidor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreRepartidorActionPerformed(evt);
            }
        });
        jPanel1.add(NombreRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 190, -1));

        SueldoRepartidor.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        SueldoRepartidor.setText("SUELDO");
        SueldoRepartidor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SueldoRepartidorMouseClicked(evt);
            }
        });
        SueldoRepartidor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SueldoRepartidorActionPerformed(evt);
            }
        });
        jPanel1.add(SueldoRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 190, -1));

        FechaContrato.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        FechaContrato.setText("FECHA CONTRATO");
        FechaContrato.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FechaContratoMouseClicked(evt);
            }
        });
        jPanel1.add(FechaContrato, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 190, -1));

        Telefono.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Telefono.setText("TELEFONO");
        Telefono.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TelefonoMouseClicked(evt);
            }
        });
        jPanel1.add(Telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 190, -1));

        PlacasC.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        PlacasC.setText("PLACAS");
        jPanel1.add(PlacasC, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 260, -1));

        Color.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "COLOR", "ROJO", "AZUL", "BLANCO", "NEGRO", "GRIS", "MARRON" }));
        Color.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(Color, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, 260, -1));

        Modelo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MODELO", "LOBO", "RAM", "RAPTOR", "HILUX", "FRONTIER", "BLAZER" }));
        Modelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModeloActionPerformed(evt);
            }
        });
        jPanel1.add(Modelo, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, 260, -1));

        Eliminar1.setText("ELIMINAR");
        Eliminar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Eliminar1ActionPerformed(evt);
            }
        });
        jPanel1.add(Eliminar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 300, 90, -1));

        Eliminar.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        Eliminar.setText("ELIMINAR");
        Eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarActionPerformed(evt);
            }
        });
        jPanel1.add(Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 320, 90, -1));

        ModificarC.setText("MODIFICAR");
        ModificarC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ModificarCMouseClicked(evt);
            }
        });
        jPanel1.add(ModificarC, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 300, -1, -1));

        Modificar.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        Modificar.setText("MODIFICAR");
        Modificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ModificarMouseClicked(evt);
            }
        });
        jPanel1.add(Modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 290, -1, -1));

        Guardar.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        Guardar.setText("GUARDAR");
        Guardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GuardarMouseClicked(evt);
            }
        });
        Guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarActionPerformed(evt);
            }
        });
        jPanel1.add(Guardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 80, -1));

        GuardarC.setText("GUARDAR");
        GuardarC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GuardarCMouseClicked(evt);
            }
        });
        jPanel1.add(GuardarC, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 300, -1, -1));

        Return.setText("REGRESAR");
        Return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReturnMouseClicked(evt);
            }
        });
        jPanel1.add(Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 360, -1, -1));

        Exp.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        Exp.setForeground(new java.awt.Color(255, 255, 255));
        Exp.setText("Para guardar una camioneta, necesita existir un repartidor.");
        jPanel1.add(Exp, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, 300, 20));

        ID_exp.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jPanel1.add(ID_exp, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 230, 20));

        SUELDO_exp.setFont(new java.awt.Font("SimSun", 1, 12)); // NOI18N
        jPanel1.add(SUELDO_exp, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 180, 230, 20));

        FECHA_exp.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jPanel1.add(FECHA_exp, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 230, 20));

        VisualizarV.setText("VISUALIZAR");
        VisualizarV.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VisualizarVMouseClicked(evt);
            }
        });
        jPanel1.add(VisualizarV, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 360, -1, -1));

        TablaDatos1.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatos1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PLACAS", "REPARTIDOR"
            }
        ));
        TablaDatos1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatos1.setEditingColumn(1);
        TablaDatos1.setEditingRow(1);
        TablaDatos1.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatos1.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatos1.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaRepartidor1.setViewportView(TablaDatos1);

        jPanel1.add(TablaRepartidor1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, 260, 60));

        TablaDatos.setBackground(new java.awt.Color(255, 204, 255));
        TablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID repartidor", "Nombre"
            }
        ));
        TablaDatos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        TablaDatos.setEditingColumn(1);
        TablaDatos.setEditingRow(1);
        TablaDatos.setGridColor(new java.awt.Color(0, 0, 0));
        TablaDatos.setSelectionBackground(new java.awt.Color(255, 0, 153));
        TablaDatos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        TablaRepartidor.setViewportView(TablaDatos);

        jPanel1.add(TablaRepartidor, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, 260, 60));

        BuscarRep.setText("BUSCAR");
        BuscarRep.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BuscarRepMouseClicked(evt);
            }
        });
        jPanel1.add(BuscarRep, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, -1, -1));

        FondoRepartidores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SubVentanas/Imagenes/FondoSubVentanas.png"))); // NOI18N
        jPanel1.add(FondoRepartidores, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SueldoRepartidorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SueldoRepartidorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SueldoRepartidorActionPerformed

    private void NombreRepartidorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreRepartidorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombreRepartidorActionPerformed

    private void ReturnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReturnMouseClicked
        Ventana_admin objeto = new Ventana_admin();
        objeto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ReturnMouseClicked

    private void RepartidorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RepartidorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RepartidorActionPerformed

    private void IDrepartidorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_IDrepartidorMouseClicked
        IDrepartidor.setText(null);
        ID_exp.setText("Teclee 7 carateres");
        
        
    }//GEN-LAST:event_IDrepartidorMouseClicked

    private void FechaContratoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FechaContratoMouseClicked
        FechaContrato.setText(null);
        FECHA_exp.setText("YYYY-MM-DD");
        
    }//GEN-LAST:event_FechaContratoMouseClicked

    private void NombreRepartidorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NombreRepartidorMouseClicked
        ID_exp.setText(null);
        
        
    }//GEN-LAST:event_NombreRepartidorMouseClicked

    private void TelefonoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TelefonoMouseClicked
        FECHA_exp.setText(null);
    }//GEN-LAST:event_TelefonoMouseClicked

    private void GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GuardarActionPerformed

    private void GuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GuardarMouseClicked
        AgregarRepartidor();
        
        
    }//GEN-LAST:event_GuardarMouseClicked

    private void SueldoRepartidorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SueldoRepartidorMouseClicked
        SueldoRepartidor.setText(null);
        SUELDO_exp.setText("INGRESE LA CANTIDAD SIN ESPACIOS");
    }//GEN-LAST:event_SueldoRepartidorMouseClicked

    private void ModeloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModeloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ModeloActionPerformed

    private void GuardarCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GuardarCMouseClicked
        AgregarCamioneta();
    }//GEN-LAST:event_GuardarCMouseClicked

    private void RepartidorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RepartidorMouseClicked
        
        
    }//GEN-LAST:event_RepartidorMouseClicked

    private void VisualizarVMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VisualizarVMouseClicked
        
        RepartidoresVisualizar objeto = new RepartidoresVisualizar();
        objeto.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_VisualizarVMouseClicked

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        EliminarRepartidor();
    }//GEN-LAST:event_EliminarActionPerformed

    private void ModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ModificarMouseClicked
        ModificarRepartidor();
    }//GEN-LAST:event_ModificarMouseClicked

    private void ModificarCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ModificarCMouseClicked
        ModificarCamioneta();
    }//GEN-LAST:event_ModificarCMouseClicked

    private void Eliminar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Eliminar1ActionPerformed
        EliminarCamioneta();
    }//GEN-LAST:event_Eliminar1ActionPerformed

    private void BuscarRepMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BuscarRepMouseClicked
        BuscarRepartidor();

    }//GEN-LAST:event_BuscarRepMouseClicked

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
            java.util.logging.Logger.getLogger(Repartidores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Repartidores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Repartidores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Repartidores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Repartidores().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BuscarRep;
    private javax.swing.JComboBox<String> Color;
    private javax.swing.JButton Eliminar;
    private javax.swing.JButton Eliminar1;
    private javax.swing.JLabel Exp;
    private javax.swing.JLabel FECHA_exp;
    private javax.swing.JTextField FechaContrato;
    private javax.swing.JLabel FondoRepartidores;
    private javax.swing.JButton Guardar;
    private javax.swing.JButton GuardarC;
    private javax.swing.JLabel ID_exp;
    private javax.swing.JTextField IDrepartidor;
    private javax.swing.JComboBox<String> Modelo;
    private javax.swing.JButton Modificar;
    private javax.swing.JButton ModificarC;
    private javax.swing.JTextField NombreRepartidor;
    private javax.swing.JTextField PlacasC;
    private javax.swing.JTextField Repartidor;
    private javax.swing.JButton Return;
    private javax.swing.JLabel SUELDO_exp;
    private javax.swing.JTextField SueldoRepartidor;
    private javax.swing.JTable TablaDatos;
    private javax.swing.JTable TablaDatos1;
    private javax.swing.JScrollPane TablaRepartidor;
    private javax.swing.JScrollPane TablaRepartidor1;
    private javax.swing.JTextField Telefono;
    private javax.swing.JButton VisualizarV;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
