import java.sql.*;

public class EvaluacionFinalDAO {
    private Connection conn;

    public EvaluacionFinalDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarEvaluacionFinal(int id, int idGrupo, int idDocente, double nota, String concepto, String obs, Date fecha) {
        String sql = "INSERT INTO evaluacion_final (id_evaluacion, id_grupo, id_docente, nota_cuantitativa, concepto_cualitativo, observaciones, fecha) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, idGrupo);
            ps.setInt(3, idDocente);
            ps.setDouble(4, nota);
            ps.setString(5, concepto);
            ps.setString(6, obs);
            ps.setDate(7, fecha);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public void listar() {
    String sql = "SELECT * FROM evaluacion_final";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_evaluacion") + " - " + rs.getDouble("nota_cuantitativa"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM evaluacion_final WHERE id_evaluacion = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Evaluación eliminada");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}   
