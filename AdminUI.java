import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class EstudianteUI extends JFrame {

    private Connection conn;
    private int idUsuarioEstudiante;
    private CardLayout cardLayout;
    private JPanel panelCentral;

    // Tablas
    private JTable tablaMiPractica;
    private JTable tablaDocumentos;
    private JTable tablaHistorial;

    private DefaultTableModel modeloMiPractica;
    private DefaultTableModel modeloDocumentos;
    private DefaultTableModel modeloHistorial;

    // Contadores Dashboard (inician en 0)
    private JLabel lblHorasCompletadas;
    private JLabel lblHorasTotales;

    public EstudianteUI() {
        this(null, 0);
    }

    public EstudianteUI(Connection conn, int idUsuarioEstudiante) {
        this.conn = conn;
        this.idUsuarioEstudiante = idUsuarioEstudiante;
        asegurarColumnasSeguimiento();

        setTitle("DOCENTE EN MARCHA - Estudiante");
        setSize(1450, 820);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel principal = new JPanel(new BorderLayout());

        // ==================== SIDEBAR ====================
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 820));
        sidebar.setBackground(new Color(20, 22, 38));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(40, 20, 40, 20));

        JLabel logo = new JLabel("<html><center>DOCENTE EN<br>MARCHA</center></html>");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnDashboard = crearBotonMenu("Dashboard");
        JButton btnMiPractica = crearBotonMenu("Mi Práctica");
        JButton btnDocumentos = crearBotonMenu("Documentos");
        JButton btnHistorial = crearBotonMenu("Historial");
        JButton btnSalir = crearBotonMenu("Cerrar sesión");

        sidebar.add(logo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 50)));
        sidebar.add(btnDashboard);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnMiPractica);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnDocumentos);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnHistorial);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnSalir);

        // ==================== PANEL CENTRAL ====================
        cardLayout = new CardLayout();
        panelCentral = new JPanel(cardLayout);

        panelCentral.add(crearDashboard(), "dashboard");
        panelCentral.add(crearMiPractica(), "miPractica");
        panelCentral.add(crearDocumentos(), "documentos");
        panelCentral.add(crearHistorial(), "historial");

        // Eventos de botones
        btnDashboard.addActionListener(e -> cardLayout.show(panelCentral, "dashboard"));
        btnMiPractica.addActionListener(e -> cardLayout.show(panelCentral, "miPractica"));
        btnDocumentos.addActionListener(e -> cardLayout.show(panelCentral, "documentos"));
        btnHistorial.addActionListener(e -> cardLayout.show(panelCentral, "historial"));

        btnSalir.addActionListener(e -> {
            int opcion = JOptionPane.showConfirmDialog(this, 
                "¿Desea cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                LoginUI.mostrarLogin();
                dispose();
            }
        });

        principal.add(sidebar, BorderLayout.WEST);
        principal.add(panelCentral, BorderLayout.CENTER);

        add(principal);
    }

    // ==================== DASHBOARD (TODO EN CERO) ====================
    private JPanel crearDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 242, 247));
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Dashboard Estudiante");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 34));

        JPanel cards = new JPanel(new GridLayout(1, 2, 20, 20));
        cards.setOpaque(false);

        lblHorasCompletadas = new JLabel("0");
        lblHorasTotales = new JLabel("0");

        cards.add(crearCard("Horas Completadas", lblHorasCompletadas, "⏱️", new Color(220, 235, 255)));
        cards.add(crearCard("Horas Totales Requeridas", lblHorasTotales, "📊", new Color(225, 245, 225)));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(cards, BorderLayout.CENTER);

        return panel;
    }

    // ==================== MI PRÁCTICA ====================
    private JPanel crearMiPractica() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Mi Práctica Actual");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        String[] columnas = {"Práctica", "Docente Supervisor", "Horas Requeridas", "Horas Realizadas", "Estado"};
        modeloMiPractica = new DefaultTableModel(columnas, 0);
        tablaMiPractica = new JTable(modeloMiPractica);
        tablaMiPractica.setRowHeight(40);

        JScrollPane scroll = new JScrollPane(tablaMiPractica);

        JButton btnRegistrarVisita = crearBotonAccion("Registrar Visita");

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acciones.setBackground(Color.WHITE);
        acciones.add(btnRegistrarVisita);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(acciones, BorderLayout.SOUTH);

        cargarMiPractica();

        return panel;
    }

    private void asegurarColumnasSeguimiento() {
        if (conn == null) {
            return;
        }

        try {
            Statement st = conn.createStatement();
            st.executeUpdate("ALTER TABLE GRUPO_ESTUDIANTE ADD (HORAS_ACTUALES NUMBER DEFAULT 0)");
            st.close();
        } catch(Exception ignored){}
    }

    private void cargarMiPractica() {
        if (conn == null) {
            return;
        }

        try {
            modeloMiPractica.setRowCount(0);

            String sql = "SELECT P.NOMBRE_PRACTICA, U.NOMBRE AS DOCENTE, P.HORAS_REQ, " +
                         "NVL(GE.HORAS_ACTUALES, 0) AS HORAS_ACTUALES, NVL(P.ESTADO, 'Abierta') AS ESTADO " +
                         "FROM ESTUDIANTE E " +
                         "JOIN GRUPO_ESTUDIANTE GE ON E.ID_ESTUDIANTE = GE.ID_ESTUDIANTE " +
                         "JOIN GRUPO_PRACTICA GP ON GE.ID_GRUPO = GP.ID_GRUPO " +
                         "JOIN PRACTICA P ON GP.ID_PRACTICA = P.ID_PRACTICA " +
                         "JOIN DOCENTE D ON GP.ID_DOCENTE = D.ID_DOCENTE " +
                         "JOIN USUARIOS U ON D.ID_USUARIO = U.ID_USUARIO " +
                         "WHERE E.ID_USUARIO = ? " +
                         "ORDER BY GP.ID_GRUPO DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idUsuarioEstudiante);
            ResultSet rs = ps.executeQuery();

            int horasActuales = 0;
            int horasTotales = 0;

            while(rs.next()){
                horasTotales = rs.getInt("HORAS_REQ");
                horasActuales = rs.getInt("HORAS_ACTUALES");

                modeloMiPractica.addRow(new Object[]{
                    rs.getString("NOMBRE_PRACTICA"),
                    rs.getString("DOCENTE"),
                    horasTotales,
                    horasActuales,
                    rs.getString("ESTADO")
                });
            }

            lblHorasTotales.setText(String.valueOf(horasTotales));
            lblHorasCompletadas.setText(String.valueOf(horasActuales));

            rs.close();
            ps.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // ==================== DOCUMENTOS ====================
    private JPanel crearDocumentos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Mis Documentos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        String[] columnas = {"Tipo de Documento", "Nombre", "Fecha Subida", "Estado"};
        modeloDocumentos = new DefaultTableModel(columnas, 0);
        tablaDocumentos = new JTable(modeloDocumentos);
        tablaDocumentos.setRowHeight(40);

        JScrollPane scroll = new JScrollPane(tablaDocumentos);

        JButton btnSubirDocumento = crearBotonAccion("Subir Certificado / Documento");

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acciones.setBackground(Color.WHITE);
        acciones.add(btnSubirDocumento);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(acciones, BorderLayout.SOUTH);

        return panel;
    }

    // ==================== HISTORIAL ====================
    private JPanel crearHistorial() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Historial de Prácticas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        String[] columnas = {"Período", "Institución", "Horas Completadas", "Calificación", "Estado"};
        modeloHistorial = new DefaultTableModel(columnas, 0);
        tablaHistorial = new JTable(modeloHistorial);
        tablaHistorial.setRowHeight(40);

        JScrollPane scroll = new JScrollPane(tablaHistorial);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ==================== BOTONES REUTILIZABLES ====================
    private JButton crearBotonMenu(String texto) {
        JButton boton = new JButton(texto);
        boton.setMaximumSize(new Dimension(220, 50));
        boton.setPreferredSize(new Dimension(220, 50));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setBackground(new Color(50, 52, 70));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private JButton crearBotonAccion(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(45, 45, 45));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return boton;
    }

    private JPanel crearCard(String titulo, JLabel valor, String emoji, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));

        valor.setFont(new Font("Segoe UI", Font.BOLD, 42));

        JLabel icono = new JLabel(emoji);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(lblTitulo);
        textos.add(Box.createRigidArea(new Dimension(0, 10)));
        textos.add(valor);

        card.add(textos, BorderLayout.WEST);
        card.add(icono, BorderLayout.EAST);

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EstudianteUI().setVisible(true));
    }
}
