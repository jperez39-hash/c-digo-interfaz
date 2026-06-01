import java.sql.*;

public class PreguntaDAO {
    private Connection conn;

    public PreguntaDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarPregunta(int id, String descripcion, String tipo, int puntaje, int idCuestionario) {
        String sql = "INSERT INTO pregunta (id_pregunta, descripcion, tipo_respuesta, puntaje, id_cuestionario) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, descripcion);
            ps.setString(3, tipo);
            ps.setInt(4, puntaje);
            ps.setInt(5, idCuestionario);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM pregunta";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_pregunta") + " - " + rs.getString("descripcion"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM pregunta WHERE id_pregunta = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Pregunta eliminada");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
