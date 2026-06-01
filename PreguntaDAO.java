import java.sql.*;

public class DocenteDAO {
    private Connection conn;

    public DocenteDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarDocente(int id, String nombre, String correo, String rol) {
        String sql = "INSERT INTO docente (id_docente, nombre, correo, rol) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, correo);
            ps.setString(4, rol);
            ps.executeUpdate();
            System.out.println("Docente insertado");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM docente";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_docente") + " - " + rs.getString("nombre"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM docente WHERE id_docente = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Docente eliminado");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}