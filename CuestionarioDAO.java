import java.sql.*;

public class GrupoPracticaDAO {
    private Connection conn;

    public GrupoPracticaDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertarGrupoPractica(int idGrupo, String nombre, int idPractica, int idDocente) {
    String sql = "INSERT INTO grupo_practica (id_grupo, NOMBRE_GRUPO, id_practica, id_docente) VALUES (?, ?, ?, ?)";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idGrupo);
        ps.setString(2, nombre);
        ps.setInt(3, idPractica);
        ps.setInt(4, idDocente);
        ps.executeUpdate();
        System.out.println("Grupo insertado correctamente");
    } catch (SQLException e) {
        System.err.println("Error al insertar grupo: " + e.getMessage());
    }
}
    public void listar() {
    String sql = "SELECT * FROM grupo_practica";
    try (Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println(rs.getInt("id_grupo") + " - " + rs.getString("nombre_gru"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void eliminar(int id) {
    String sql = "DELETE FROM grupo_practica WHERE id_grupo = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Grupo eliminado");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
