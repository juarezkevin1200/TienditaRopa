package Ventanas;

import java.awt.HeadlessException;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.SQLException;

public class Ventana_CrearUsuario extends javax.swing.JFrame {
    Conexion cc = new Conexion("Prueba");
    Connection conn = cc.conectar();

    public Ventana_CrearUsuario() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")

    public void AgregarUsuario(){
                                              
        String SQL = "select  AGREGAR_CLIENTE (?,?,?,?,?,?,?,?,?,?)";
        //String pass = String.valueOf(Contraseña.getPassword());
              
        try{
            PreparedStatement pst = conn.prepareStatement(SQL);
            
            pst.setString(1, Nombres.getText());
            pst.setString(2, ApellidoPat.getText());
            pst.setString(3, ApellidoMat.getText());
            pst.setString(4, Usuario.getText());
            pst.setString(5,String.valueOf(this.Contraseña.getPassword()));
            pst.setString(6, Calle.getText());
            pst.setString(7, CP.getText());
            pst.setString(8,Numero.getText());
            pst.setString(9,Ciudad.getText());
            pst.setString(10,Telefono.getText());
            
            pst.executeQuery();
            
            JOptionPane.showMessageDialog(null, "USUARIO CREADO CORRECTAMENTE");                   
        }catch(HeadlessException | SQLException e){
            
            JOptionPane.showMessageDialog(null, "ERROR DE REGISTRO: \n" + e.getMessage());
        }       
    }
    
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Bienvenida = new javax.swing.JLabel();
        Nombres = new javax.swing.JTextField();
        ApellidoPat = new javax.swing.JTextField();
        ApellidoMat = new javax.swing.JTextField();
        Usuario = new javax.swing.JTextField();
        txt = new javax.swing.JLabel();
        Calle = new javax.swing.JTextField();
        Numero = new javax.swing.JTextField();
        CP = new javax.swing.JTextField();
        Ciudad = new javax.swing.JTextField();
        Telefono = new javax.swing.JTextField();
        Contraseña = new javax.swing.JPasswordField();
        ContraseñaLabel = new javax.swing.JLabel();
        CrearUsuario_REGRESAR = new javax.swing.JButton();
        CrearUsuario_ACEPTAR = new javax.swing.JButton();
        DatosContacto = new javax.swing.JLabel();
        FondoRegistro4 = new javax.swing.JLabel();
        FondoDatosUsuario = new javax.swing.JLabel();
        FondoRegistro3 = new javax.swing.JLabel();
        FondoRegistro2 = new javax.swing.JLabel();
        FondoRegistro1 = new javax.swing.JLabel();
        FondoRegistro = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("REGISTRO USUARIOS");
        setIconImages(null);
        setMinimumSize(new java.awt.Dimension(900, 600));
        setResizable(false);

        jPanel1.setMaximumSize(new java.awt.Dimension(900, 600));
        jPanel1.setMinimumSize(new java.awt.Dimension(900, 600));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 600));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Bienvenida.setFont(new java.awt.Font("Script MT Bold", 0, 24)); // NOI18N
        Bienvenida.setText("REGISTRO DE USUARIOS");
        jPanel1.add(Bienvenida, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        Nombres.setText("NOMBRES");
        Nombres.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NombresMouseClicked(evt);
            }
        });
        Nombres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombresActionPerformed(evt);
            }
        });
        jPanel1.add(Nombres, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 340, -1));

        ApellidoPat.setText("APELLIDO PATERNO");
        ApellidoPat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApellidoPatMouseClicked(evt);
            }
        });
        ApellidoPat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ApellidoPatActionPerformed(evt);
            }
        });
        jPanel1.add(ApellidoPat, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, 340, -1));

        ApellidoMat.setText("APELLIDO MATERNO");
        ApellidoMat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApellidoMatMouseClicked(evt);
            }
        });
        ApellidoMat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ApellidoMatActionPerformed(evt);
            }
        });
        jPanel1.add(ApellidoMat, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 340, -1));

        Usuario.setText("USUARIO");
        Usuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UsuarioMouseClicked(evt);
            }
        });
        Usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 120, 320, -1));

        txt.setFont(new java.awt.Font("Script MT Bold", 0, 18)); // NOI18N
        txt.setText("DATOS DE CONTACTO");
        jPanel1.add(txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 240, -1, -1));

        Calle.setText("CALLE");
        Calle.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CalleMouseClicked(evt);
            }
        });
        Calle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalleActionPerformed(evt);
            }
        });
        jPanel1.add(Calle, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 320, 330, -1));

        Numero.setText("NUMERO");
        Numero.setToolTipText("Solo 5 números");
        Numero.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NumeroMouseClicked(evt);
            }
        });
        Numero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NumeroActionPerformed(evt);
            }
        });
        jPanel1.add(Numero, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 360, 330, -1));

        CP.setText("CODIGO POSTAL");
        CP.setToolTipText("Solo 5 números");
        CP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CPMouseClicked(evt);
            }
        });
        CP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CPActionPerformed(evt);
            }
        });
        jPanel1.add(CP, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 400, 330, -1));

        Ciudad.setText("ESTADO");
        Ciudad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CiudadMouseClicked(evt);
            }
        });
        Ciudad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CiudadActionPerformed(evt);
            }
        });
        jPanel1.add(Ciudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 440, 330, -1));

        Telefono.setText("TELEFONO");
        Telefono.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TelefonoMouseClicked(evt);
            }
        });
        jPanel1.add(Telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 280, 330, -1));

        Contraseña.setText("1234567890");
        Contraseña.setToolTipText("");
        Contraseña.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ContraseñaMouseClicked(evt);
            }
        });
        jPanel1.add(Contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 160, 320, -1));

        ContraseñaLabel.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(ContraseñaLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 190, -1, -1));

        CrearUsuario_REGRESAR.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        CrearUsuario_REGRESAR.setText("REGRESAR");
        CrearUsuario_REGRESAR.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.pink, java.awt.Color.black));
        CrearUsuario_REGRESAR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CrearUsuario_REGRESAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CrearUsuario_REGRESARActionPerformed(evt);
            }
        });
        jPanel1.add(CrearUsuario_REGRESAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 550, 70, -1));

        CrearUsuario_ACEPTAR.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        CrearUsuario_ACEPTAR.setText("CREAR USUARIO");
        CrearUsuario_ACEPTAR.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.pink, java.awt.Color.black));
        CrearUsuario_ACEPTAR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CrearUsuario_ACEPTAR.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CrearUsuario_ACEPTARMouseClicked(evt);
            }
        });
        CrearUsuario_ACEPTAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CrearUsuario_ACEPTARActionPerformed(evt);
            }
        });
        jPanel1.add(CrearUsuario_ACEPTAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 520, 140, -1));

        DatosContacto.setFont(new java.awt.Font("Segoe UI Emoji", 1, 12)); // NOI18N
        jPanel1.add(DatosContacto, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 490, 330, -1));

        FondoRegistro4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_flores1.png"))); // NOI18N
        jPanel1.add(FondoRegistro4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 420, -1, -1));

        FondoDatosUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fondo1.png"))); // NOI18N
        jPanel1.add(FondoDatosUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 230, 410, 350));

        FondoRegistro3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_Fondo_registroA.png"))); // NOI18N
        jPanel1.add(FondoRegistro3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 650, -1));

        FondoRegistro2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_Fondo_Registro1.png"))); // NOI18N
        jPanel1.add(FondoRegistro2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, -1, -1));

        FondoRegistro1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_Fondo_Registro.png"))); // NOI18N
        jPanel1.add(FondoRegistro1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 300, -1, -1));

        FondoRegistro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fondo_CrearUsuario.png"))); // NOI18N
        FondoRegistro.setText("C");
        jPanel1.add(FondoRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ApellidoPatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApellidoPatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ApellidoPatActionPerformed

    private void NombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombresActionPerformed

    private void ApellidoMatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApellidoMatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ApellidoMatActionPerformed

    private void CalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CalleActionPerformed

    private void CPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CPActionPerformed

    private void CiudadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CiudadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CiudadActionPerformed

    private void NumeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NumeroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NumeroActionPerformed

    private void UsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsuarioMouseClicked
        Usuario.setText(null);        
    }//GEN-LAST:event_UsuarioMouseClicked

    private void NombresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NombresMouseClicked
        Nombres.setText(null);        
    }//GEN-LAST:event_NombresMouseClicked

    private void ApellidoPatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApellidoPatMouseClicked
        ApellidoPat.setText(null);
    }//GEN-LAST:event_ApellidoPatMouseClicked

    private void ApellidoMatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApellidoMatMouseClicked
        ApellidoMat.setText(null);
    }//GEN-LAST:event_ApellidoMatMouseClicked

    private void TelefonoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TelefonoMouseClicked
        Telefono.setText(null);
        
        ContraseñaLabel.setText("");
        
    }//GEN-LAST:event_TelefonoMouseClicked

    private void CalleMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CalleMouseClicked
        Calle.setText(null);
    }//GEN-LAST:event_CalleMouseClicked

    private void NumeroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NumeroMouseClicked
        Numero.setText(null);       
        DatosContacto.setText("Teclee el dato de la forma MZ. X LT. X");
    }//GEN-LAST:event_NumeroMouseClicked

    private void CPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CPMouseClicked
        CP.setText(null);
        
        DatosContacto.setText("Teclee unicamente 5 digitos");
    }//GEN-LAST:event_CPMouseClicked

    private void CiudadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CiudadMouseClicked
        Ciudad.setText(null);
        
        DatosContacto.setText(null);
    }//GEN-LAST:event_CiudadMouseClicked

    private void CrearUsuario_ACEPTARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CrearUsuario_ACEPTARActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CrearUsuario_ACEPTARActionPerformed

    private void CrearUsuario_REGRESARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CrearUsuario_REGRESARActionPerformed
        Interfaz a = new Interfaz();
        a.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_CrearUsuario_REGRESARActionPerformed

    private void CrearUsuario_ACEPTARMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CrearUsuario_ACEPTARMouseClicked
      
        AgregarUsuario();
    }//GEN-LAST:event_CrearUsuario_ACEPTARMouseClicked

    private void UsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UsuarioActionPerformed

    private void ContraseñaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ContraseñaMouseClicked
        Contraseña.setText(null);

        ContraseñaLabel.setText("La contraseña debe contener unicamente 10 caracteres");
    }//GEN-LAST:event_ContraseñaMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("WINDOWS".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana_CrearUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> {
            new Ventana_CrearUsuario().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ApellidoMat;
    private javax.swing.JTextField ApellidoPat;
    private javax.swing.JLabel Bienvenida;
    private javax.swing.JTextField CP;
    private javax.swing.JTextField Calle;
    private javax.swing.JTextField Ciudad;
    private javax.swing.JPasswordField Contraseña;
    private javax.swing.JLabel ContraseñaLabel;
    private javax.swing.JButton CrearUsuario_ACEPTAR;
    private javax.swing.JButton CrearUsuario_REGRESAR;
    private javax.swing.JLabel DatosContacto;
    private javax.swing.JLabel FondoDatosUsuario;
    private javax.swing.JLabel FondoRegistro;
    private javax.swing.JLabel FondoRegistro1;
    private javax.swing.JLabel FondoRegistro2;
    private javax.swing.JLabel FondoRegistro3;
    private javax.swing.JLabel FondoRegistro4;
    private javax.swing.JTextField Nombres;
    private javax.swing.JTextField Numero;
    private javax.swing.JTextField Telefono;
    private javax.swing.JTextField Usuario;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel txt;
    // End of variables declaration//GEN-END:variables
}
