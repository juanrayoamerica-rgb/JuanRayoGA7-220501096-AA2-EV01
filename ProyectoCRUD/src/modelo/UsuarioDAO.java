package modelo;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class UsuarioDAO {

    ConexionBD conexionBD = new ConexionBD();
    Connection conexion;

    PreparedStatement ps;

    public boolean guardarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario(username, userpassword) VALUES (?, ?)";

        try {

            conexion = conexionBD.conectar();

            ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getUserpassword());

            ps.execute();

            JOptionPane.showMessageDialog(null, "Usuario guardado correctamente");

            return true;

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error al guardar usuario: " + e);

            return false;
        }
    }
    public ArrayList<Usuario> listarUsuarios() {

    ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    String sql = "SELECT * FROM usuario";

    try {

        conexion = conexionBD.conectar();

        ps = conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Usuario usuario = new Usuario();

            usuario.setId(rs.getInt("id"));
            usuario.setUsername(rs.getString("username"));
            usuario.setUserpassword(rs.getString("userpassword"));

            listaUsuarios.add(usuario);

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null, "Error al consultar usuarios: " + e);

    }

    return listaUsuarios;
}
    public boolean actualizarUsuario(Usuario usuario) {

    String sql = "UPDATE usuario SET username=?, userpassword=? WHERE id=?";

    try {

        conexion = conexionBD.conectar();

        ps = conexion.prepareStatement(sql);

        ps.setString(1, usuario.getUsername());
        ps.setString(2, usuario.getUserpassword());
        ps.setInt(3, usuario.getId());

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Usuario actualizado correctamente");

        return true;

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null, "Error al actualizar usuario: " + e);

        return false;
    }
}
    public boolean eliminarUsuario(int id) {

    String sql = "DELETE FROM usuario WHERE id=?";

    try {

        conexion = conexionBD.conectar();

        ps = conexion.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Usuario eliminado correctamente");

        return true;

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null, "Error al eliminar usuario: " + e);

        return false;
    }
}
    }





