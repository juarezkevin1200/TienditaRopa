package Ventanas;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    String nombreBd = "Prueba";
    String usuario = "postgres";
    String password = "contrasenia";
    String timezone = "?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
    String url = "jdbc:postgresql://database:5432/";
    Connection conn = null;
    
            
    public Conexion(String nombreBd) {   
        this.nombreBd =nombreBd;
    }
            
    public Connection conectar(){
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(url+nombreBd,usuario,password);
            System.out.println("se conecto a "+nombreBd);
        } catch (ClassNotFoundException ex) {
            System.out.println("error en clase");
        } catch (SQLException ex) {
            System.out.println("error en sql");
        }
        return conn;
    }
    
    public void desconectar(){
        try {
            conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
    
        