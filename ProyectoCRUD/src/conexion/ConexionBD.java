
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class ConexionBD {

    Connection conexion;

    String usuario = "root";
    String password = "Sofia2021";
    String url = "jdbc:mysql://localhost:3306/proyectojdbc";

    public Connection conectar() {

        try {

            conexion = DriverManager.getConnection(url, usuario, password);

            JOptionPane.showMessageDialog(null, "Conexión exitosa");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error de conexión: " + e);

        }

        return conexion;
    }
    public static void main(String[] args) {

    ConexionBD conexion = new ConexionBD();
    conexion.conectar();
    }
    }
