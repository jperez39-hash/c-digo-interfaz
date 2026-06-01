import java.sql.*;

public class EstudianteDAO {
    private Connection conn;

    public EstudianteDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarEstudiante(int id, String nombre, String correo, String documento, int semestre, String telefono) {
        String sql = "INSERT INTO estudiante (id_estudiante, nombre, correo, documento, semestre, telefono) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, correo);
            ps.setString(4, documento);
            ps.setInt(5, semestre);
            ps.setString(6, telefono);
            ps.executeUpdate();
            System.out.println("Estudiante insertado");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public void listarEstudiantes() {
        String sql = "SELECT * FROM estudiante";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id_estudiante") + " - " + rs.getString("nombre"));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM estudiante";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(
                rs.getInt("id_estudiante") + " - " +
                rs.getString("nombre")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void eliminar(int id) {
    String sql = "DELETE FROM estudiante WHERE id_estudiante = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Estudiante eliminado");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
}