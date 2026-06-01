import java.sql.*;

public class RetroalimentacionDAO {
    private Connection conn;

    public RetroalimentacionDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarRetroalimentacion(int id, int idGrupo, int idDocente, String comentario, Date fecha) {
        String sql = "INSERT INTO retroalimentacion (id_retro, id_grupo, id_docente, comentario, fecha) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, idGrupo);
            ps.setInt(3, idDocente);
            ps.setString(4, comentario);
            ps.setDate(5, fecha);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM retroalimentacion";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_retro") + " - " + rs.getString("comentario"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM retroalimentacion WHERE id_retro = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Retroalimentación eliminada");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
