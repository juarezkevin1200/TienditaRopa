package Ventanas;

import java.awt.HeadlessException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class Interfaz extends javax.swing.JFrame {
    
    PreparedStatement ps;
    ResultSet rs;
    Conexion cc = new Conexion("Prueba");
       
    
    public void ValidarUsuarios(){
            cc.conectar();
            String Usuario = UsuarioJtext.getText();
            String Contraseña = String.valueOf(this.ContraseñaJpass.getPassword());
            if(Usuario.contains("Shery") && Contraseña.contains("1234")){
                Ventana_admin objeto = new Ventana_admin();
                objeto.setVisible(true);
                this.dispose();
            }else{
                
                try{
                ps = cc.conn.prepareStatement("SELECT * FROM CLIENTES WHERE NOMBRE_USUARIO = ? and contrasenia = ?");
                ps.setString(1, Usuario);
                ps.setString(2, Contraseña);
                
                rs =ps.executeQuery();
                
                    if(rs.next()){
                        Ventana_usuarios objeto1 = new Ventana_usuarios();
                        objeto1.setVisible(true);
                        this.dispose();
                        }else{
                        JOptionPane.showMessageDialog(null, "USUARIO NO ENCONTRADO");
                        }
                }catch(HeadlessException | SQLException e){
                 JOptionPane.showMessageDialog(null, "Error");
                        
            }
        }
}
    

    
    public Interfaz() {
        initComponents();
        cc.conectar();
        setLocationRelativeTo(null);

    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        IM_LOGO = new javax.swing.JLabel();
        CONTRASEÑA = new javax.swing.JLabel();
        USUARIO = new javax.swing.JLabel();
        b_usernew = new javax.swing.JLabel();
        b_ingresar = new javax.swing.JButton();
        ContraseñaJpass = new javax.swing.JPasswordField();
        UsuarioJtext = new javax.swing.JTextField();
        IM_flor2 = new javax.swing.JLabel();
        IM_flor1 = new javax.swing.JLabel();
        LOGO = new javax.swing.JLabel();
        DESCRIPCIÓN = new javax.swing.JLabel();
        FIRMA = new javax.swing.JLabel();
        FONDO2 = new javax.swing.JLabel();
        FONDO1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MUniverseMarca");
        setIconImages(null);
        setLocationByPlatform(true);
        setMinimumSize(new java.awt.Dimension(800, 500));
        setName("FONDO"); // NOI18N
        setResizable(false);

        jPanel1.setMaximumSize(new java.awt.Dimension(800, 500));
        jPanel1.setMinimumSize(new java.awt.Dimension(800, 500));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        IM_LOGO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_LOGIN.png"))); // NOI18N
        jPanel1.add(IM_LOGO, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 50, -1, -1));

        CONTRASEÑA.setFont(new java.awt.Font("PMingLiU-ExtB", 1, 18)); // NOI18N
        CONTRASEÑA.setText("CONTRASEÑA");
        CONTRASEÑA.setToolTipText("");
        jPanel1.add(CONTRASEÑA, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 290, -1, -1));

        USUARIO.setFont(new java.awt.Font("PMingLiU-ExtB", 1, 18)); // NOI18N
        USUARIO.setText("USUARIO");
        jPanel1.add(USUARIO, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 220, -1, -1));

        b_usernew.setFont(new java.awt.Font("PMingLiU-ExtB", 0, 12)); // NOI18N
        b_usernew.setText("CREAR UNA NUEVA CUENTA");
        b_usernew.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        b_usernew.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                b_usernewMouseClicked(evt);
            }
        });
        jPanel1.add(b_usernew, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 370, -1, 20));

        b_ingresar.setFont(new java.awt.Font("PMingLiU-ExtB", 1, 12)); // NOI18N
        b_ingresar.setForeground(new java.awt.Color(255, 96, 99));
        b_ingresar.setText("INGRESAR");
        b_ingresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        b_ingresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                b_ingresarMouseClicked(evt);
            }
        });
        b_ingresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_ingresarActionPerformed(evt);
            }
        });
        b_ingresar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                b_ingresarKeyPressed(evt);
            }
        });
        jPanel1.add(b_ingresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 370, -1, 20));

        ContraseñaJpass.setText("Contraseña");
        ContraseñaJpass.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        ContraseñaJpass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ContraseñaJpassMouseClicked(evt);
            }
        });
        ContraseñaJpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraseñaJpassActionPerformed(evt);
            }
        });
        jPanel1.add(ContraseñaJpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 320, 350, 30));

        UsuarioJtext.setText("JUANITOBANANA38"); // NOI18N
        UsuarioJtext.setToolTipText("Por favor introduzca su nombre de usuario");
        UsuarioJtext.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        UsuarioJtext.setDebugGraphicsOptions(javax.swing.DebugGraphics.BUFFERED_OPTION);
        UsuarioJtext.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        UsuarioJtext.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UsuarioJtextMouseClicked(evt);
            }
        });
        UsuarioJtext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsuarioJtextActionPerformed(evt);
            }
        });
        jPanel1.add(UsuarioJtext, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 250, 350, 30));

        IM_flor2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_flores.png"))); // NOI18N
        jPanel1.add(IM_flor2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, -1, -1));

        IM_flor1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IM_flores1.png"))); // NOI18N
        jPanel1.add(IM_flor1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 340, -1, -1));

        LOGO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LOGO.png"))); // NOI18N
        jPanel1.add(LOGO, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, -1, -1));

        DESCRIPCIÓN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/DESCRIPCIÓN.png"))); // NOI18N
        jPanel1.add(DESCRIPCIÓN, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, 140));

        FIRMA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FIRMA.png"))); // NOI18N
        jPanel1.add(FIRMA, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, 140));

        FONDO2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fondo1_1.png"))); // NOI18N
        jPanel1.add(FONDO2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 0, 220, -1));

        FONDO1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FONDO.png"))); // NOI18N
        jPanel1.add(FONDO1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, -20, 690, 540));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void UsuarioJtextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsuarioJtextActionPerformed
        
    }//GEN-LAST:event_UsuarioJtextActionPerformed

    private void ContraseñaJpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraseñaJpassActionPerformed
        
    }//GEN-LAST:event_ContraseñaJpassActionPerformed

    private void b_ingresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_ingresarActionPerformed
        
        
        // TODO add your handling code here:
    }//GEN-LAST:event_b_ingresarActionPerformed

    private void b_ingresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_b_ingresarMouseClicked
            ValidarUsuarios();        
            
    }//GEN-LAST:event_b_ingresarMouseClicked

    private void b_usernewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_b_usernewMouseClicked
        Ventana_CrearUsuario objeto = new Ventana_CrearUsuario();
        objeto.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_b_usernewMouseClicked

    private void UsuarioJtextMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsuarioJtextMouseClicked
        UsuarioJtext.setText(null);
    }//GEN-LAST:event_UsuarioJtextMouseClicked

    private void ContraseñaJpassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ContraseñaJpassMouseClicked
        ContraseñaJpass.setText(null);
    }//GEN-LAST:event_ContraseñaJpassMouseClicked

    private void b_ingresarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_b_ingresarKeyPressed
        
    }//GEN-LAST:event_b_ingresarKeyPressed


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Interfaz().setVisible(true);
        });
        
       
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel CONTRASEÑA;
    private javax.swing.JPasswordField ContraseñaJpass;
    private javax.swing.JLabel DESCRIPCIÓN;
    private javax.swing.JLabel FIRMA;
    private javax.swing.JLabel FONDO1;
    private javax.swing.JLabel FONDO2;
    private javax.swing.JLabel IM_LOGO;
    private javax.swing.JLabel IM_flor1;
    private javax.swing.JLabel IM_flor2;
    private javax.swing.JLabel LOGO;
    private javax.swing.JLabel USUARIO;
    public static javax.swing.JTextField UsuarioJtext;
    private javax.swing.JButton b_ingresar;
    private javax.swing.JLabel b_usernew;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables

}
