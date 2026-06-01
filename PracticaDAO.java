// =====================================================
// IMPORTACIONES
// =====================================================

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

// =====================================================
// CLASE PRINCIPAL
// =====================================================

public class AdminUI extends JFrame {

    // =====================================================
    // CONEXION
    // =====================================================

    private Connection conn;

    // =====================================================
    // VARIABLES
    // =====================================================

    private CardLayout cardLayout;

    private JPanel panelCentral;

    // TABLAS

    private JTable tablaUsuarios;
    private JTable tablaPracticas;
    private JTable tablaSeguimiento;

    // MODELOS

    private DefaultTableModel modeloUsuarios;
    private DefaultTableModel modeloPracticas;
    private DefaultTableModel modeloSeguimiento;

    // LABELS

    private JLabel lblUsuarios;
    private JLabel lblPracticas;
    private JLabel lblDocentes;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public AdminUI(Connection conn) {

        this.conn = conn;

        setTitle("Administrador - DOCENTE EN MARCHA");

        setSize(1500,850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setResizable(false);

        // =====================================================
        // PANEL PRINCIPAL
        // =====================================================

        JPanel principal = new JPanel(
                new BorderLayout()
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(260,850)
        );

        sidebar.setBackground(
                new Color(28,30,40)
        );

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );

        sidebar.setBorder(
                new EmptyBorder(20,20,20,20)
        );

        JLabel logo = new JLabel(
                "<html><center>DOCENTE EN MARCHA</center></html>"
        );

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton btnDashboard =
                crearBotonMenu("Dashboard");

        JButton btnUsuarios =
                crearBotonMenu("Usuarios");

        JButton btnPracticas =
                crearBotonMenu("Prácticas");

        JButton btnSeguimiento =
                crearBotonMenu("Seguimiento");

        JButton btnSalir =
                crearBotonMenu("Cerrar sesión");

        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logo);

        sidebar.add(Box.createRigidArea(
                new Dimension(0,40)
        ));

        sidebar.add(btnDashboard);

        sidebar.add(Box.createRigidArea(
                new Dimension(0,15)
        ));

        sidebar.add(btnUsuarios);

        sidebar.add(Box.createRigidArea(
                new Dimension(0,15)
        ));

        sidebar.add(btnPracticas);

        sidebar.add(Box.createRigidArea(
                new Dimension(0,15)
        ));

        sidebar.add(btnSeguimiento);

        sidebar.add(Box.createRigidArea(
                new Dimension(0,40)
        ));

        sidebar.add(btnSalir);

        sidebar.add(Box.createVerticalGlue());

        // =====================================================
        // PANEL CENTRAL
        // =====================================================

        cardLayout = new CardLayout();

        panelCentral = new JPanel(cardLayout);

        panelCentral.add(
                crearDashboard(),
                "dashboard"
        );

        panelCentral.add(
                crearPanelUsuarios(),
                "usuarios"
        );

        panelCentral.add(
                crearPanelPracticas(),
                "practicas"
        );

        panelCentral.add(
                crearPanelSeguimiento(),
                "seguimiento"
        );

        // =====================================================
        // EVENTOS BOTONES
        // =====================================================

        btnDashboard.addActionListener(e ->
                cardLayout.show(
                        panelCentral,
                        "dashboard"
                )
        );

        btnUsuarios.addActionListener(e ->
                cardLayout.show(
                        panelCentral,
                        "usuarios"
                )
        );

        btnPracticas.addActionListener(e ->
                cardLayout.show(
                        panelCentral,
                        "practicas"
                )
        );

        btnSeguimiento.addActionListener(e -> {
                cargarSeguimiento();
                cardLayout.show(
                        panelCentral,
                        "seguimiento"
                );
        });

        btnSalir.addActionListener(e -> {
        int opcion = JOptionPane.showConfirmDialog(this, 
                "¿Desea cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
                LoginUI.mostrarLogin();
                dispose();
        }
        });
        principal.add(
                sidebar,
                BorderLayout.WEST
        );

        principal.add(
                panelCentral,
                BorderLayout.CENTER
        );

        add(principal);

        cargarUsuarios();
    }

    // =====================================================
    // DASHBOARD
    // =====================================================

    private JPanel crearDashboard(){

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setBackground(
                new Color(245,247,252)
        );

        panel.setBorder(
                new EmptyBorder(30,30,30,30)
        );

        JLabel titulo = new JLabel(
                "Dashboard Administrador"
        );

        titulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        JPanel cards = new JPanel(
                new GridLayout(1,3,20,20)
        );

        cards.setOpaque(false);

        lblUsuarios = new JLabel("0");

        lblPracticas = new JLabel("0");

        lblDocentes = new JLabel("0");

        cards.add(
                crearCard(
                        "Usuarios",
                        lblUsuarios,
                        "👥",
                        new Color(220,235,255)
                )
        );

        cards.add(
                crearCard(
                        "Prácticas",
                        lblPracticas,
                        "📚",
                        new Color(235,245,225)
                )
        );

        cards.add(
                crearCard(
                        "Docentes",
                        lblDocentes,
                        "🧑‍🏫",
                        new Color(255,240,225)
                )
        );

        panel.add(
                titulo,
                BorderLayout.NORTH
        );

        panel.add(
                cards,
                BorderLayout.CENTER
        );

        return panel;
    }

    // =====================================================
    // PANEL USUARIOS
    // =====================================================

    private JPanel crearPanelUsuarios(){

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setBorder(
                new EmptyBorder(20,20,20,20)
        );

        JLabel titulo = new JLabel(
                "Gestión de Usuarios"
        );

        titulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        String[] columnas = {

        "Nombre Completo",
        "Cédula",
        "Celular",
        "Correo",
        "Rol",
        "Contraseña"
        };

        modeloUsuarios = new DefaultTableModel(
        new String[]{
                "ID_OCULTO",
                "Nombre Completo",
                "Cédula",
                "Celular",
                "Correo",
                "Rol",
                "Contraseña"
        },
        0
        ){
        @Override
        public boolean isCellEditable(int row, int column) {
                return false;
        }
        };

        tablaUsuarios = new JTable(modeloUsuarios);
        tablaUsuarios.getColumnModel().getColumn(0).setMinWidth(0);
        tablaUsuarios.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaUsuarios.getColumnModel().getColumn(0).setWidth(0);

        tablaUsuarios.setRowHeight(35);

        JScrollPane scroll =
                new JScrollPane(
                        tablaUsuarios
                );

        JPanel acciones =
                new JPanel();

        JButton btnAgregar =
                crearBotonAccion("Agregar");

        JButton btnEditar =
                crearBotonAccion("Editar");

        JButton btnEliminar =
                crearBotonAccion("Eliminar");

        // =====================================================
        // AGREGAR USUARIO
        // =====================================================

        btnAgregar.addActionListener(e -> {

            JTextField primerNombre =
                    new JTextField();

            JTextField segundoNombre =
                    new JTextField();

            JTextField primerApellido =
                    new JTextField();

            JTextField segundoApellido =
                    new JTextField();

            JTextField cedula =
                    new JTextField();

            JTextField celular =
                    new JTextField();

            JComboBox<String> rol =
                    new JComboBox<>(

                            new String[]{

                                    "Docente",
                                    "Estudiante"
                            }
                    );

            JComboBox<String> docenteAsignado =
                    new JComboBox<>();

            ArrayList<Integer> idsDocentes =
                    new ArrayList<>();

            try {

                    Statement stDocentes =
                            conn.createStatement();

                    ResultSet rsDocentes =
                            stDocentes.executeQuery(
                                    "SELECT D.ID_DOCENTE, U.NOMBRE " +
                                    "FROM DOCENTE D " +
                                    "JOIN USUARIOS U ON D.ID_USUARIO = U.ID_USUARIO " +
                                    "ORDER BY U.NOMBRE"
                            );

                    while(rsDocentes.next()){

                            idsDocentes.add(
                                    rsDocentes.getInt("ID_DOCENTE")
                            );

                            docenteAsignado.addItem(
                                    rsDocentes.getString("NOMBRE")
                            );
                    }

                    rsDocentes.close();
                    stDocentes.close();

            } catch(Exception ex){

                    ex.printStackTrace();
            }

            JPanel form =
                    new JPanel(
                            new GridLayout(0,1)
                    );

            form.add(new JLabel("Primer Nombre"));
            form.add(primerNombre);

            form.add(new JLabel("Segundo Nombre (Opcional)"));
            form.add(segundoNombre);

            form.add(new JLabel("Primer Apellido"));
            form.add(primerApellido);

            form.add(new JLabel("Segundo Apellido"));
            form.add(segundoApellido);

            form.add(new JLabel("Cédula"));
            form.add(cedula);

            form.add(new JLabel("Celular"));
            form.add(celular);

            form.add(new JLabel("Rol"));
            form.add(rol);

            form.add(new JLabel("Docente asignado (solo estudiantes)"));
            form.add(docenteAsignado);

            int opcion =
                    JOptionPane.showConfirmDialog(
                            this,
                            form,
                            "Crear Usuario",
                            JOptionPane.OK_CANCEL_OPTION
                    );

            if(opcion ==
                    JOptionPane.OK_OPTION){

                try {

                    // =========================================
                    // VALIDAR SOLO LETRAS
                    // =========================================

                    if(!primerNombre.getText().matches("[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+")
                            || !primerApellido.getText().matches("[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+")
                            || !segundoApellido.getText().matches("[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+")) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Los nombres y apellidos solo pueden tener letras"
                        );

                        return;
                    }

                    String nombreCompleto =
                            primerNombre.getText().toUpperCase() + " "
                                    + segundoNombre.getText().toUpperCase() + " "
                                    + primerApellido.getText().toUpperCase() + " "
                                    + segundoApellido.getText().toUpperCase();

                    // =========================================
                    // CORREO AUTOMATICO
                    // =========================================

                    String ultimos3 =
                            cedula.getText().substring(
                                    cedula.getText().length() - 3
                            );

                    String correo =
                            primerNombre.getText()
                                    .substring(0,1)
                                    .toUpperCase()
                                    +
                                    primerApellido.getText()
                                            .toUpperCase()
                                    +
                                    ultimos3
                                    +
                                    "@UDI.EDU.CO";

                    // =========================================
                    // PASSWORD
                    // =========================================

                    String password =
                            "UDI@" + cedula.getText();

                    if(rol.getSelectedItem()
                            .toString()
                            .equals("Estudiante")
                            && idsDocentes.isEmpty()){

                        JOptionPane.showMessageDialog(
                                this,
                                "No se pueden crear estudiantes porque no hay docentes creados"
                        );

                        return;
                    }

                    // =========================================
                    // INSERT USUARIO
                    // =========================================

                    String sqlUsuario =
                            "INSERT INTO USUARIOS " +
                                    "(ID_USUARIO,NOMBRE,PASSWORD,ROL) " +
                                    "VALUES " +
                                    "(SEQ_USUARIOS.NEXTVAL,?,?,?)";

                    PreparedStatement psUsuario =
                            conn.prepareStatement(sqlUsuario);

                    psUsuario.setString(1,nombreCompleto);
                    psUsuario.setString(2,password);
                    psUsuario.setString(3,
                            rol.getSelectedItem().toString());

                    psUsuario.executeUpdate();

                    // =========================================
                    // OBTENER ID
                    // =========================================

                    Statement st =
                            conn.createStatement();

                    ResultSet rs =
                            st.executeQuery(
                                    "SELECT MAX(ID_USUARIO) FROM USUARIOS"
                            );

                    int idUsuario = 0;

                    if(rs.next()){

                        idUsuario = rs.getInt(1);
                    }

                    // =========================================
                    // DOCENTE
                    // =========================================

                    if(rol.getSelectedItem()
                            .toString()
                            .equals("Docente")){

                        String sqlDocente =
                                "INSERT INTO DOCENTE " +
                                        "(ID_DOCENTE,DOCUMENTO,TELEFONO,ID_USUARIO,CORREO) " +
                                        "VALUES " +
                                        "(SEQ_DOCENTE.NEXTVAL,?,?,?,?)";

                        PreparedStatement psDoc =
                                conn.prepareStatement(sqlDocente);

                        psDoc.setString(1,
                                cedula.getText());

                        psDoc.setString(2,
                                celular.getText());

                        psDoc.setInt(3,
                                idUsuario);

                        psDoc.setString(4,
                                correo);

                        psDoc.executeUpdate();
                    }

                    // =========================================
                    // ESTUDIANTE
                    // =========================================

                    else {

                        String sqlEst =
                                "INSERT INTO ESTUDIANTE " +
                                        "(ID_ESTUDIANTE,NOMBRE,CORREO,DOCUMENTO,SEMESTRE,TELEFONO,ID_USUARIO,ID_DOCENTE) " +
                                        "VALUES " +
                                        "(SEQ_ESTUDIANTE.NEXTVAL,?,?,?,?,?,?,?)";

                        PreparedStatement psEst =
                                conn.prepareStatement(sqlEst);

                        psEst.setString(1,
                                nombreCompleto);

                        psEst.setString(2,
                                correo);

                        psEst.setString(3,
                                cedula.getText());

                        psEst.setInt(4,
                                1);

                        psEst.setString(5,
                                celular.getText());

                        psEst.setInt(6,
                                idUsuario);

                        psEst.setInt(7,
                                idsDocentes.get(
                                        docenteAsignado.getSelectedIndex()
                                ));

                        psEst.executeUpdate();
                    }

                    JOptionPane.showMessageDialog(
                            this,
                            "Usuario creado correctamente"
                    );

                    cargarUsuarios();

                } catch (Exception ex){

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            this,
                            "Error al guardar usuario"
                    );
                }
            }
        });

        // =====================================================
        // EVENTO EDITAR USUARIO COMPLETO
        // =====================================================

        btnEditar.addActionListener(e -> {

        int fila = tablaUsuarios.getSelectedRow();

        if(fila == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un usuario"
                );

                return;
        }

        int idUsuario =
                Integer.parseInt(
                        modeloUsuarios
                                .getValueAt(fila,0)
                                .toString()
                );

        String nombreCompleto =
                modeloUsuarios
                        .getValueAt(fila,1)
                        .toString();

        String[] partes =
                nombreCompleto.split(" ");

        JTextField primerNombre =
                new JTextField(
                        partes.length > 0 ? partes[0] : ""
                );

        JTextField segundoNombre =
                new JTextField(
                        partes.length > 1 ? partes[1] : ""
                );

        JTextField primerApellido =
                new JTextField(
                        partes.length > 2 ? partes[2] : ""
                );

        JTextField segundoApellido =
                new JTextField(
                        partes.length > 3 ? partes[3] : ""
                );

        JTextField cedula =
                new JTextField(
                        modeloUsuarios
                                .getValueAt(fila,2)
                                .toString()
                );

        JTextField telefono =
                new JTextField(
                        modeloUsuarios
                                .getValueAt(fila,3)
                                .toString()
                );

        JTextField correo =
                new JTextField(
                        modeloUsuarios
                                .getValueAt(fila,4)
                                .toString()
                );

        JTextField password =
                new JTextField(
                        modeloUsuarios
                                .getValueAt(fila,6)
                                .toString()
                );

        JComboBox<String> rol =
                new JComboBox<>(
                        new String[]{
                                "Docente",
                                "Estudiante"
                        }
                );

        rol.setSelectedItem(
                modeloUsuarios
                        .getValueAt(fila,5)
                        .toString()
        );

        JPanel form =
                new JPanel(
                        new GridLayout(0,1)
                );

        form.add(new JLabel("Primer Nombre"));
        form.add(primerNombre);

        form.add(new JLabel("Segundo Nombre"));
        form.add(segundoNombre);

        form.add(new JLabel("Primer Apellido"));
        form.add(primerApellido);

        form.add(new JLabel("Segundo Apellido"));
        form.add(segundoApellido);

        form.add(new JLabel("Cédula"));
        form.add(cedula);

        form.add(new JLabel("Teléfono"));
        form.add(telefono);

        form.add(new JLabel("Correo"));
        form.add(correo);

        form.add(new JLabel("Contraseña"));
        form.add(password);

        form.add(new JLabel("Rol"));
        form.add(rol);

        int opcion =
                JOptionPane.showConfirmDialog(
                        this,
                        form,
                        "Editar Usuario",
                        JOptionPane.OK_CANCEL_OPTION
                );

        if(opcion ==
                JOptionPane.OK_OPTION){

                try {

                conn.setAutoCommit(false);

                String nuevoNombre =
                        primerNombre.getText().toUpperCase() + " "
                        + segundoNombre.getText().toUpperCase() + " "
                        + primerApellido.getText().toUpperCase() + " "
                        + segundoApellido.getText().toUpperCase();

                String nuevoRol =
                        rol.getSelectedItem().toString();

                // =====================================
                // ACTUALIZAR USUARIOS
                // =====================================

                PreparedStatement psUser =
                        conn.prepareStatement(
                                "UPDATE USUARIOS " +
                                "SET NOMBRE=?, PASSWORD=?, ROL=? " +
                                "WHERE ID_USUARIO=?"
                        );

                psUser.setString(1,
                        nuevoNombre);

                psUser.setString(2,
                        password.getText());

                psUser.setString(3,
                        nuevoRol);

                psUser.setInt(4,
                        idUsuario);

                psUser.executeUpdate();

                psUser.close();

                // =====================================
                // DOCENTE
                // =====================================

                if(nuevoRol.equals("Docente")){

                        PreparedStatement psDoc =
                                conn.prepareStatement(
                                        "UPDATE DOCENTE " +
                                        "SET DOCUMENTO=?, TELEFONO=?, CORREO=? " +
                                        "WHERE ID_USUARIO=?"
                                );

                        psDoc.setString(1,
                                cedula.getText());

                        psDoc.setString(2,
                                telefono.getText());

                        psDoc.setString(3,
                                correo.getText());

                        psDoc.setInt(4,
                                idUsuario);

                        psDoc.executeUpdate();

                        psDoc.close();
                }

                // =====================================
                // ESTUDIANTE
                // =====================================

                else {

                        PreparedStatement psEst =
                                conn.prepareStatement(
                                        "UPDATE ESTUDIANTE " +
                                        "SET NOMBRE=?, DOCUMENTO=?, TELEFONO=?, CORREO=? " +
                                        "WHERE ID_USUARIO=?"
                                );

                        psEst.setString(1,
                                nuevoNombre);

                        psEst.setString(2,
                                cedula.getText());

                        psEst.setString(3,
                                telefono.getText());

                        psEst.setString(4,
                                correo.getText());

                        psEst.setInt(5,
                                idUsuario);

                        psEst.executeUpdate();

                        psEst.close();
                }

                conn.commit();

                conn.setAutoCommit(true);

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario actualizado correctamente"
                );

                cargarUsuarios();

                } catch(Exception ex){

                ex.printStackTrace();

                try {

                        conn.rollback();

                        conn.setAutoCommit(true);

                } catch(Exception err){

                        err.printStackTrace();
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Error al actualizar usuario"
                );
                }
        }
        });

        // =====================================================
        // ELIMINAR USUARIO
        // =====================================================

        btnEliminar.addActionListener(e -> {

            int fila = tablaUsuarios.getSelectedRow();

            if(fila == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un usuario para eliminar"
                );

                return;
            }

            int idUsuario =
                    Integer.parseInt(
                            modeloUsuarios
                                    .getValueAt(fila,0)
                                    .toString()
                    );

            String rol =
                    modeloUsuarios
                            .getValueAt(fila,5)
                            .toString();

            String nombre =
                    modeloUsuarios
                            .getValueAt(fila,1)
                            .toString();

            int confirmar =
                    JOptionPane.showConfirmDialog(
                            this,
                            "¿Desea eliminar el usuario:\n" + nombre + "?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION
                    );

            if(confirmar == JOptionPane.YES_OPTION){

                try {

                    conn.setAutoCommit(false);

                    // =====================================
                    // LIBERAR PRACTICAS DEL DOCENTE
                    // =====================================

                    PreparedStatement psPracticas =
                            conn.prepareStatement(
                                    "UPDATE PRACTICA " +
                                    "SET ID_DOCENTE=NULL " +
                                    "WHERE ID_DOCENTE IN (" +
                                    "SELECT ID_DOCENTE FROM DOCENTE WHERE ID_USUARIO=?)"
                            );

                    psPracticas.setInt(1,idUsuario);

                    psPracticas.executeUpdate();

                    psPracticas.close();

                    // =====================================
                    // ELIMINAR REGISTROS SECUNDARIOS
                    // =====================================

                    PreparedStatement psEst =
                            conn.prepareStatement(
                                    "DELETE FROM ESTUDIANTE WHERE ID_USUARIO=?"
                            );

                    psEst.setInt(1,idUsuario);

                    psEst.executeUpdate();

                    psEst.close();

                    PreparedStatement psDoc =
                            conn.prepareStatement(
                                    "DELETE FROM DOCENTE WHERE ID_USUARIO=?"
                            );

                    psDoc.setInt(1,idUsuario);

                    psDoc.executeUpdate();

                    psDoc.close();

                    // =====================================
                    // ELIMINAR USUARIO
                    // =====================================

                    PreparedStatement psUser =
                            conn.prepareStatement(
                                    "DELETE FROM USUARIOS WHERE ID_USUARIO=?"
                            );

                    psUser.setInt(1,idUsuario);

                    psUser.executeUpdate();

                    psUser.close();

                    conn.commit();

                    conn.setAutoCommit(true);

                    JOptionPane.showMessageDialog(
                            this,
                            "Usuario eliminado correctamente"
                    );

                    cargarUsuarios();

                } catch(Exception ex){

                    ex.printStackTrace();

                    try {

                        conn.rollback();

                        conn.setAutoCommit(true);

                    } catch(Exception err){

                        err.printStackTrace();
                    }

                    JOptionPane.showMessageDialog(
                            this,
                            "Error al eliminar usuario"
                    );
                }
            }
        });

        acciones.add(btnAgregar);
        acciones.add(btnEditar);
        acciones.add(btnEliminar);

        panel.add(
                titulo,
                BorderLayout.NORTH
        );

        panel.add(
                scroll,
                BorderLayout.CENTER
        );

        panel.add(
                acciones,
                BorderLayout.SOUTH
        );

        return panel;
    }

    // =====================================================
    // CARGAR USUARIOS
    // =====================================================

    private void cargarUsuarios(){

        try {

            modeloUsuarios.setRowCount(0);

            String sql =
                    "SELECT U.ID_USUARIO, " +
                            "U.NOMBRE, " +
                            "U.ROL, " +
                            "U.PASSWORD, " +
                            "NVL(E.DOCUMENTO,D.DOCUMENTO) DOCUMENTO, " +
                            "NVL(E.TELEFONO,D.TELEFONO) TELEFONO, " +
                            "NVL(E.CORREO,D.CORREO) CORREO " +
                            "FROM USUARIOS U " +
                            "LEFT JOIN ESTUDIANTE E " +
                            "ON U.ID_USUARIO = E.ID_USUARIO " +
                            "LEFT JOIN DOCENTE D " +
                            "ON U.ID_USUARIO = D.ID_USUARIO";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()){

                modeloUsuarios.addRow(

                new Object[]{

                                rs.getInt("ID_USUARIO"),
                                rs.getString("NOMBRE"),
                                rs.getString("DOCUMENTO"),
                                rs.getString("TELEFONO"),
                                rs.getString("CORREO"),
                                rs.getString("ROL"),
                                rs.getString("PASSWORD")
                        }
                );
            }

            actualizarContadores();

        } catch (Exception e){

            e.printStackTrace();
        }
    }

    // =====================================================
    // PANEL PRACTICAS
    // =====================================================

        // =====================================================
        // PANEL PRACTICAS - MEJORADO
        // =====================================================

     private JPanel crearPanelPracticas(){

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20,20,20,20));

        JLabel titulo = new JLabel("Prácticas Pedagógicas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        modeloPracticas = new DefaultTableModel(
                new String[]{"ID_OCULTO", "Nombre Práctica", "Semestre", "Horas", "Tipo", "Docente Asignado"},
                0
        );

        tablaPracticas = new JTable(modeloPracticas);
        tablaPracticas.getColumnModel().getColumn(0).setMinWidth(0);
        tablaPracticas.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaPracticas.getColumnModel().getColumn(0).setWidth(0);
        tablaPracticas.getColumnModel().getColumn(1).setPreferredWidth(260);
        tablaPracticas.getColumnModel().getColumn(2).setPreferredWidth(80);
        tablaPracticas.getColumnModel().getColumn(3).setPreferredWidth(80);
        tablaPracticas.getColumnModel().getColumn(4).setPreferredWidth(140);
        tablaPracticas.getColumnModel().getColumn(5).setPreferredWidth(240);
        tablaPracticas.setRowHeight(35);

        JScrollPane scroll = new JScrollPane(tablaPracticas);

        JPanel acciones = new JPanel();
        JButton btnAgregar = crearBotonAccion("Agregar Práctica");
        JButton btnEditar = crearBotonAccion("Editar Práctica");
        JButton btnEliminar = crearBotonAccion("Eliminar Práctica");

        btnAgregar.addActionListener(e -> agregarPractica());
        btnEditar.addActionListener(e -> editarPractica());
        btnEliminar.addActionListener(e -> eliminarPractica());

        acciones.add(btnAgregar);
        acciones.add(btnEditar);
        acciones.add(btnEliminar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(acciones, BorderLayout.SOUTH);

        cargarPracticas();
        return panel;
        }

    private ArrayList<String> obtenerNombresDocentes() {
        ArrayList<String> docentes = new ArrayList<>();
        try {
            String sql = "SELECT NOMBRE FROM USUARIOS WHERE ROL = 'Docente' ORDER BY NOMBRE ASC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                docentes.add(rs.getString("NOMBRE"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return docentes;
    }

    private void cargarPracticas(){
        try {
                modeloPracticas.setRowCount(0);

                String sql = "SELECT p.ID_PRACTICA, p.NOMBRE_PRACTICA, p.SEMESTRE, p.HORAS_REQ, " +
                        "p.TIPO_PRACTICA, NVL(u.NOMBRE, 'Sin Asignar') AS DOCENTE " +
                        "FROM PRACTICA p " +
                        "LEFT JOIN DOCENTE d ON p.ID_DOCENTE = d.ID_DOCENTE " +
                        "LEFT JOIN USUARIOS u ON d.ID_USUARIO = u.ID_USUARIO " +
                        "ORDER BY p.ID_PRACTICA DESC";

                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while(rs.next()){
                modeloPracticas.addRow(new Object[]{
                        rs.getInt("ID_PRACTICA"),
                        rs.getString("NOMBRE_PRACTICA"),
                        rs.getInt("SEMESTRE"),
                        rs.getInt("HORAS_REQ"),
                        rs.getString("TIPO_PRACTICA"),
                        rs.getString("DOCENTE")
                });
                }

                if(modeloPracticas.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No hay prácticas registradas aún.");
                }

        } catch(Exception e){
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error al cargar prácticas: " + e.getMessage());
        }
        }

    // =====================================================
    // PANEL SEGUIMIENTO
    // =====================================================

    private JPanel crearPanelSeguimiento(){

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20,20,20,20));

        JLabel titulo = new JLabel("Seguimiento de Estudiantes");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));

        modeloSeguimiento =
                new DefaultTableModel(
                        new String[]{
                                "Nombre",
                                "Cédula",
                                "Horas Actual / Horas Totales"
                        },
                        0
                ) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        tablaSeguimiento = new JTable(modeloSeguimiento);
        tablaSeguimiento.setRowHeight(35);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaSeguimiento), BorderLayout.CENTER);

        cargarSeguimiento();

        return panel;
    }

    private void asegurarColumnasSeguimiento() {
        try {
            Statement st = conn.createStatement();
            st.executeUpdate("ALTER TABLE GRUPO_ESTUDIANTE ADD (HORAS_ACTUALES NUMBER DEFAULT 0)");
            st.close();
        } catch(Exception ignored){}
    }

    private void cargarSeguimiento(){

        try {

            asegurarColumnasSeguimiento();
            modeloSeguimiento.setRowCount(0);

            String sql =
                    "SELECT E.NOMBRE, E.DOCUMENTO, " +
                    "NVL(MAX(GE.HORAS_ACTUALES), 0) AS HORAS_ACTUALES, " +
                    "NVL(MAX(P.HORAS_REQ), 0) AS HORAS_TOTALES " +
                    "FROM ESTUDIANTE E " +
                    "LEFT JOIN GRUPO_ESTUDIANTE GE ON E.ID_ESTUDIANTE = GE.ID_ESTUDIANTE " +
                    "LEFT JOIN GRUPO_PRACTICA GP ON GE.ID_GRUPO = GP.ID_GRUPO " +
                    "LEFT JOIN PRACTICA P ON GP.ID_PRACTICA = P.ID_PRACTICA " +
                    "GROUP BY E.NOMBRE, E.DOCUMENTO " +
                    "ORDER BY E.NOMBRE";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){

                modeloSeguimiento.addRow(
                        new Object[]{
                                rs.getString("NOMBRE"),
                                rs.getString("DOCUMENTO"),
                                rs.getInt("HORAS_ACTUALES") + " / " + rs.getInt("HORAS_TOTALES")
                        }
                );
            }

            rs.close();
            st.close();

        } catch(Exception e){

            e.printStackTrace();
        }
    }

    // =====================================================
    // BOTON MENU
    // =====================================================

    private JButton crearBotonMenu(
            String texto
    ){

        JButton boton =
                new JButton(texto);

        boton.setMaximumSize(
                new Dimension(220,50)
        );

        boton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        boton.setBackground(
                new Color(50,52,65)
        );

        boton.setForeground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        return boton;
    }

    // =====================================================
    // BOTON ACCION
    // =====================================================

    private JButton crearBotonAccion(
            String texto
    ){

        JButton boton =
                new JButton(texto);

        boton.setBackground(
                new Color(35,35,35)
        );

        boton.setForeground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        return boton;
    }

    // =====================================================
    // CARDS
    // =====================================================

    private JPanel crearCard(

            String titulo,

            JLabel valor,

            String emoji,

            Color color
    ){

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(color);

        card.setBorder(
                new EmptyBorder(20,20,20,20)
        );

        JLabel lblTitulo =
                new JLabel(titulo);

        valor.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        36
                )
        );

        JLabel icono =
                new JLabel(emoji);

        icono.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        40
                )
        );

        JPanel textos =
                new JPanel();

        textos.setOpaque(false);

        textos.setLayout(
                new BoxLayout(
                        textos,
                        BoxLayout.Y_AXIS
                )
        );

        textos.add(lblTitulo);

        textos.add(Box.createRigidArea(
                new Dimension(0,10)
        ));

        textos.add(valor);

        card.add(
                textos,
                BorderLayout.WEST
        );

        card.add(
                icono,
                BorderLayout.EAST
        );

        return card;
    }

    // =====================================================
    // CONTADORES
    // =====================================================

    private void actualizarContadores(){

        lblUsuarios.setText(
                String.valueOf(
                        modeloUsuarios.getRowCount()
                )
        );

        if (modeloPracticas != null) {
            lblPracticas.setText(
                    String.valueOf(
                            modeloPracticas.getRowCount()
                    )
            );
        } else {
            lblPracticas.setText("0");
        }

        int docentes = 0;

        for(int i = 0;
            i < modeloUsuarios.getRowCount();
            i++){

            if(modeloUsuarios
                    .getValueAt(i,5)
                    .equals("Docente")){

                docentes++;
            }
        }

        lblDocentes.setText(
                String.valueOf(docentes)
        );
    }

    // =====================================================
// AGREGAR NUEVA PRÁCTICA
// =====================================================

private void agregarPractica() {
    JTextField txtNombre = new JTextField(25);
    JTextField txtSemestre = new JTextField(5);
    
    // Selector profesional para horas (1 a 120)
    SpinnerNumberModel modelHoras = new SpinnerNumberModel(80, 1, 120, 1);
    JSpinner spinnerHoras = new JSpinner(modelHoras);
    spinnerHoras.setPreferredSize(new Dimension(80, 30));

    JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Pedagógica", "Empresarial", "Social", "Investigativa"});

    JComboBox<String> comboDocente = new JComboBox<>();
    try {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT NOMBRE FROM USUARIOS WHERE ROL = 'Docente' ORDER BY NOMBRE");
        while(rs.next()) {
            comboDocente.addItem(rs.getString("NOMBRE"));
        }
    } catch(Exception ex) {
        ex.printStackTrace();
    }

    JPanel form = new JPanel(new GridLayout(0, 2, 15, 10));
    form.add(new JLabel("Nombre de la Práctica:")); 
    form.add(txtNombre);
    form.add(new JLabel("Semestre:")); 
    form.add(txtSemestre);
    form.add(new JLabel("Horas Requeridas:")); 
    form.add(spinnerHoras);
    form.add(new JLabel("Tipo de Práctica:")); 
    form.add(comboTipo);
    form.add(new JLabel("Asignar a Docente:")); 
    form.add(comboDocente);

    int opcion = JOptionPane.showConfirmDialog(this, form, "Nueva Práctica", JOptionPane.OK_CANCEL_OPTION);

    if (opcion == JOptionPane.OK_OPTION) {
        try {
            String sql = "INSERT INTO PRACTICA (ID_PRACTICA, NOMBRE_PRACTICA, SEMESTRE, HORAS_REQ, TIPO_PRACTICA, ID_DOCENTE) " +
                         "VALUES (SEQ_PRACTICA.NEXTVAL, ?, ?, ?, ?, " +
                         "(SELECT ID_DOCENTE FROM DOCENTE d JOIN USUARIOS u ON d.ID_USUARIO = u.ID_USUARIO WHERE u.NOMBRE = ?))";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNombre.getText().toUpperCase().trim());
            ps.setInt(2, Integer.parseInt(txtSemestre.getText()));
            ps.setInt(3, (Integer) spinnerHoras.getValue());
            ps.setString(4, comboTipo.getSelectedItem().toString());
            ps.setString(5, comboDocente.getSelectedItem() != null ? comboDocente.getSelectedItem().toString() : null);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "¡Práctica creada exitosamente!");
            cargarPracticas();   // Recarga la tabla

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al crear la práctica:\n" + ex.getMessage());
        }
    }
}

// =====================================================
// EDITAR PRÁCTICA
// =====================================================
private void editarPractica() {
    int fila = tablaPracticas.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Por favor selecciona una práctica para editar.");
        return;
    }

    int idPractica = (int) modeloPracticas.getValueAt(fila, 0);
    String nombreActual = (String) modeloPracticas.getValueAt(fila, 1);
    int semestreActual = (int) modeloPracticas.getValueAt(fila, 2);
    int horasActual = (int) modeloPracticas.getValueAt(fila, 3);
    String tipoActual = (String) modeloPracticas.getValueAt(fila, 4);

    // Formulario de edición
    JTextField txtNombre = new JTextField(nombreActual);
    JTextField txtSemestre = new JTextField(String.valueOf(semestreActual));
    
    SpinnerNumberModel modelHoras = new SpinnerNumberModel(horasActual, 1, 120, 1);
    JSpinner spinnerHoras = new JSpinner(modelHoras);

    JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Pedagógica", "Empresarial", "Social", "Investigativa"});
    comboTipo.setSelectedItem(tipoActual);

    JPanel form = new JPanel(new GridLayout(0, 2, 15, 10));
    form.add(new JLabel("Nombre de la Práctica:")); form.add(txtNombre);
    form.add(new JLabel("Semestre:")); form.add(txtSemestre);
    form.add(new JLabel("Horas Requeridas:")); form.add(spinnerHoras);
    form.add(new JLabel("Tipo de Práctica:")); form.add(comboTipo);

    int opcion = JOptionPane.showConfirmDialog(this, form, "Editar Práctica", JOptionPane.OK_CANCEL_OPTION);

    if (opcion == JOptionPane.OK_OPTION) {
        try {
            String sql = "UPDATE PRACTICA SET NOMBRE_PRACTICA=?, SEMESTRE=?, HORAS_REQ=?, TIPO_PRACTICA=? WHERE ID_PRACTICA=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNombre.getText().toUpperCase().trim());
            ps.setInt(2, Integer.parseInt(txtSemestre.getText()));
            ps.setInt(3, (Integer) spinnerHoras.getValue());
            ps.setString(4, comboTipo.getSelectedItem().toString());
            ps.setInt(5, idPractica);

            int filasActualizadas = ps.executeUpdate();

            if (filasActualizadas > 0) {
                JOptionPane.showMessageDialog(this, "¡Práctica actualizada correctamente!");
                cargarPracticas();  // Recarga la tabla
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar la práctica.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al actualizar:\n" + ex.getMessage());
        }
    }
}

// =====================================================
// ELIMINAR PRÁCTICA
// =====================================================
private void eliminarPractica() {
    int fila = tablaPracticas.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Por favor selecciona una práctica para eliminar.");
        return;
    }

    int idPractica = (int) modeloPracticas.getValueAt(fila, 0);
    String nombrePractica = (String) modeloPracticas.getValueAt(fila, 1);

    int confirmar = JOptionPane.showConfirmDialog(this,
        "¿Estás seguro de eliminar la práctica:\n" + nombrePractica + "?\n\nEsta acción no se puede deshacer.",
        "Confirmar Eliminación",
        JOptionPane.YES_NO_OPTION);

    if (confirmar == JOptionPane.YES_OPTION) {
        try {
            String sql = "DELETE FROM PRACTICA WHERE ID_PRACTICA = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idPractica);

            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                JOptionPane.showMessageDialog(this, "Práctica eliminada correctamente.");
                cargarPracticas();  // Recarga la tabla
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar la práctica.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al eliminar la práctica:\n" + ex.getMessage());
        }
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

                new AdminUI(conn).setVisible(true);

            });

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Error de conexión con Oracle"
            );
        }
    }
}
