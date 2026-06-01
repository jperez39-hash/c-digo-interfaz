import java.sql.*;

public class CuestionarioDAO {
    private Connection conn;

    public CuestionarioDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarCuestionario(int id, String nombre, int idPractica, Date fechaInicio, Date fechaFin) {
        String sql = "INSERT INTO cuestionario (id_cuestionario, nombre, id_practica, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setInt(3, idPractica);
            ps.setDate(4, fechaInicio);
            ps.setDate(5, fechaFin);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM cuestionario";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_cuestionario") + " - " + rs.getString("nombre"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM cuestionario WHERE id_cuestionario = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Cuestionario eliminado");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
