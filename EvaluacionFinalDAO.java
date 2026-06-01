import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginUI extends JFrame {

    private Connection conn;
    
    // =====================================================
    // VARIABLE PARA VOLVER AL LOGIN
    // =====================================================
    private static LoginUI loginInstance;

    public LoginUI(Connection conn) {

        this.conn = conn;
        loginInstance = this;   // ← Guardamos la instancia

        // =====================================================
        // CONFIGURAR VENTANA
        // =====================================================

        setTitle("DOCENTE EN MARCHA");

        setSize(1200, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        // =====================================================
        // PANEL PRINCIPAL
        // =====================================================

        JPanel principal = new JPanel(
                new GridLayout(1,2)
        );

        // =====================================================
        // PANEL IZQUIERDO
        // =====================================================

        JPanel izquierdo = new JPanel(
                new GridBagLayout()
        );

        izquierdo.setBackground(
                new Color(238, 242, 255)
        );

        JPanel contenidoIzq = new JPanel();

        contenidoIzq.setBackground(
                new Color(238, 242, 255)
        );

        contenidoIzq.setLayout(
                new BoxLayout(
                        contenidoIzq,
                        BoxLayout.Y_AXIS
                )
        );

        contenidoIzq.setBorder(
                new EmptyBorder(20,20,20,20)
        );

        JLabel icono = new JLabel("🎓");

        icono.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        95
                )
        );

        icono.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel titulo = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "DOCENTE EN<br>MARCHA"
                        + "</div></html>"
        );

        titulo.setFont(
                new Font(
                        "Serif",
                        Font.BOLD,
                        56
                )
        );

        titulo.setForeground(
                new Color(25,25,25)
        );

        titulo.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        titulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        titulo.setMaximumSize(
                new Dimension(500,150)
        );

        JLabel subtitulo = new JLabel(
                "Sistema académico institucional"
        );

        subtitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subtitulo.setForeground(
                new Color(95,95,95)
        );

        subtitulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        contenidoIzq.add(icono);

        contenidoIzq.add(Box.createRigidArea(
                new Dimension(0,20)
        ));

        contenidoIzq.add(titulo);

        contenidoIzq.add(Box.createRigidArea(
                new Dimension(0,20)
        ));

        contenidoIzq.add(subtitulo);

        izquierdo.add(contenidoIzq);

        // =====================================================
        // PANEL DERECHO
        // =====================================================

        JPanel derecho = new JPanel(
                new GridBagLayout()
        );

        derecho.setBackground(
                new Color(248,249,252)
        );

        JPanel card = new JPanel();

        card.setPreferredSize(
                new Dimension(430,500)
        );

        card.setBackground(Color.WHITE);

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225,228,235)
                        ),
                        new EmptyBorder(40,40,40,40)
                )
        );

        JLabel login = new JLabel(
                "Iniciar sesión"
        );

        login.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        32
                )
        );

        login.setForeground(
                new Color(35,35,35)
        );

        login.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel lblUsuario = new JLabel(
                "Documento"
        );

        lblUsuario.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        lblUsuario.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        JLabel lblPassword = new JLabel(
                "Contraseña"
        );

        lblPassword.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        lblPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        JLabel lblRol = new JLabel(
                "Tipo de usuario"
        );

        lblRol.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        lblRol.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        JTextField txtUsuario = new JTextField();

        txtUsuario.setMaximumSize(
                new Dimension(320,42)
        );

        txtUsuario.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        txtUsuario.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        txtUsuario.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215,215,220)
                        ),
                        new EmptyBorder(8,10,8,10)
                )
        );

        JPasswordField txtPassword =
                new JPasswordField();

        txtPassword.setMaximumSize(
                new Dimension(320,42)
        );

        txtPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        txtPassword.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        txtPassword.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215,215,220)
                        ),
                        new EmptyBorder(8,10,8,10)
                )
        );

        JComboBox<String> combo =
                new JComboBox<>(
                        new String[]{
                                "Estudiante",
                                "Docente",
                                "Administrativo"
                        }
                );

        combo.setMaximumSize(
                new Dimension(320,42)
        );

        combo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        combo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton ingresar = new JButton(
                "Ingresar"
        );

        ingresar.setBackground(
                new Color(45,45,45)
        );

        ingresar.setForeground(Color.WHITE);

        ingresar.setFocusPainted(false);

        ingresar.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        ingresar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        ingresar.setMaximumSize(
                new Dimension(320,48)
        );

        ingresar.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        ingresar.setBorder(
                BorderFactory.createEmptyBorder()
        );

        // =====================================================
        // EVENTO LOGIN
        // =====================================================

        ingresar.addActionListener(e -> {

            String usuario =
                    txtUsuario.getText().trim();

            String password =
                    new String(
                            txtPassword.getPassword()
                    ).trim();

            String rol =
                    combo.getSelectedItem()
                            .toString();

            try {

                // =================================================
                // ADMINISTRADOR
                // =================================================

                if(usuario.equals("9876543210")
                        && password.equals("123")
                        && rol.equals("Administrativo")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Bienvenido Administrador"
                    );

                    new AdminUI(conn).setVisible(true);

                    dispose();

                    return;
                }

                // =================================================
                // LOGIN ORACLE
                // =================================================

                String sql =
                        "SELECT U.*, " +
                        "NVL(E.DOCUMENTO,D.DOCUMENTO) DOCUMENTO " +
                        "FROM USUARIOS U " +
                        "LEFT JOIN ESTUDIANTE E " +
                        "ON U.ID_USUARIO = E.ID_USUARIO " +
                        "LEFT JOIN DOCENTE D " +
                        "ON U.ID_USUARIO = D.ID_USUARIO " +
                        "WHERE NVL(E.DOCUMENTO,D.DOCUMENTO)=? " +
                        "AND U.PASSWORD=? " +
                        "AND U.ROL=?";

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ps.setString(1, usuario);

                ps.setString(2, password);

                ps.setString(3, rol);

                ResultSet rs =
                        ps.executeQuery();

                if(rs.next()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Bienvenido " + rol
                    );

                    // =============================================
                    // DOCENTE
                    // =============================================

                    if(rol.equals("Docente")) {
                        new DocenteUI(conn, rs.getInt("ID_USUARIO")).setVisible(true);
                    }

                    // =============================================
                    // ESTUDIANTE
                    // =============================================

                    else if(rol.equals("Estudiante")) {

                        new EstudianteUI(conn, rs.getInt("ID_USUARIO")).setVisible(true);

                    }

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Usuario, contraseña o rol incorrecto"
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        null,
                        "Error al iniciar sesión"
                );
            }

        });

        // =====================================================
        // AGREGAR COMPONENTES
        // =====================================================

        card.add(login);

        card.add(Box.createRigidArea(
                new Dimension(0,35)
        ));

        card.add(lblUsuario);

        card.add(Box.createRigidArea(
                new Dimension(0,8)
        ));

        card.add(txtUsuario);

        card.add(Box.createRigidArea(
                new Dimension(0,20)
        ));

        card.add(lblPassword);

        card.add(Box.createRigidArea(
                new Dimension(0,8)
        ));

        card.add(txtPassword);

        card.add(Box.createRigidArea(
                new Dimension(0,20)
        ));

        card.add(lblRol);

        card.add(Box.createRigidArea(
                new Dimension(0,8)
        ));

        card.add(combo);

        card.add(Box.createRigidArea(
                new Dimension(0,35)
        ));

        card.add(ingresar);

        derecho.add(card);

        principal.add(izquierdo);

        principal.add(derecho);

        add(principal);
    }

    // =====================================================
    // MÉTODO PARA VOLVER DESDE OTRAS VENTANAS
    // =====================================================
    public static void mostrarLogin() {
        if (loginInstance != null) {
            loginInstance.setVisible(true);
        } else {
            System.out.println("Error: No se pudo recuperar la ventana de Login");
        }
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        ConexionBD oracle = new ConexionBD(
                "oracle",
                "192.168.254.215",
                "1521",
                "ORCL",
                "proyecto7771",
                "proyecto7771"
        );

        Connection conn = oracle.conectar();

        if(conn != null){

            SwingUtilities.invokeLater(() -> {

                new LoginUI(conn).setVisible(true);

            });

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Error de conexión con Oracle"
            );
        }
    }
}
