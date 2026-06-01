import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ConexionBD oracle = new ConexionBD(
                "oracle","192.168.254.215","1521","ORCL","proyecto7771","proyecto7771"
        );

        Connection conn = oracle.conectar();

        if (conn == null) {
            System.out.println("Error de conexión");
            return;
        }

        Scanner sc = new Scanner(System.in);

        EstudianteDAO estudianteDAO = new EstudianteDAO(conn);
        DocenteDAO docenteDAO = new DocenteDAO(conn);
        PracticaDAO practicaDAO = new PracticaDAO(conn);
        GrupoPracticaDAO grupoDAO = new GrupoPracticaDAO(conn);
        CuestionarioDAO cuestionarioDAO = new CuestionarioDAO(conn);
        PreguntaDAO preguntaDAO = new PreguntaDAO(conn);
        RespuestaGrupoDAO respuestaDAO = new RespuestaGrupoDAO(conn);
        EvaluacionFinalDAO evaluacionDAO = new EvaluacionFinalDAO(conn);
        RetroalimentacionDAO retroDAO = new RetroalimentacionDAO(conn);

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Insertar Estudiante");
            System.out.println("2. Listar Estudiantes");
            System.out.println("3. Insertar Docente");
            System.out.println("4. Insertar Práctica");
            System.out.println("5. Insertar Grupo");
            System.out.println("6. Insertar Cuestionario");
            System.out.println("7. Insertar Pregunta");
            System.out.println("8. Insertar Respuesta");
            System.out.println("9. Insertar Evaluación");
            System.out.println("10. Insertar Retroalimentación");
            System.out.println("11. Listar Docentes");
            System.out.println("12. Eliminar Estudiante");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {

                    case 1:
                        System.out.print("ID: ");
                        int idE = sc.nextInt(); sc.nextLine();

                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();

                        System.out.print("Correo: ");
                        String correo = sc.nextLine();

                        System.out.print("Documento: ");
                        String doc = sc.nextLine();

                        System.out.print("Semestre: ");
                        int semestre = sc.nextInt(); sc.nextLine();

                        System.out.print("Telefono: ");
                        String tel = sc.nextLine();

                        estudianteDAO.insertarEstudiante(idE, nom, correo, doc, semestre, tel);
                        break;

                    case 2:
                        estudianteDAO.listar();
                        break;

                    case 3:
                        System.out.print("ID Docente: ");
                        int idD = sc.nextInt(); sc.nextLine();

                        System.out.print("Nombre: ");
                        String nomD = sc.nextLine();

                        System.out.print("Correo: ");
                        String correoD = sc.nextLine();

                        System.out.print("Rol: ");
                        String rol = sc.nextLine();

                        docenteDAO.insertarDocente(idD, nomD, correoD, rol);
                        break;

                    case 4:
                        System.out.print("ID Practica: ");
                        int idP = sc.nextInt(); sc.nextLine();

                        System.out.print("Nombre: ");
                        String nomP = sc.nextLine();

                        System.out.print("Semestre: ");
                        int semestreP = sc.nextInt();

                        System.out.print("Horas: ");
                        int horas = sc.nextInt(); sc.nextLine();

                        System.out.print("Tipo: ");
                        String tipo = sc.nextLine();

                        practicaDAO.insertarPractica(idP, nomP, semestreP, horas, tipo);
                        break;

                    case 5:
                        System.out.print("ID Grupo: ");
                        int idG = sc.nextInt(); sc.nextLine();

                        System.out.print("Nombre: ");
                        String nomG = sc.nextLine();

                        System.out.print("ID Practica : ");
                        int idPractica = sc.nextInt();

                        System.out.print("ID Docente : ");
                        int idDocente = sc.nextInt(); sc.nextLine();

                        grupoDAO.insertarGrupoPractica(idG, nomG, idPractica, idDocente);
                        break;

                    case 6:
                        System.out.print("ID Cuestionario: ");
                        int idC = sc.nextInt(); sc.nextLine();

                        System.out.print("Nombre: ");
                        String nomC = sc.nextLine();

                        System.out.print("ID Practica: ");
                        int idPC = sc.nextInt(); sc.nextLine();

                        System.out.print("Fecha inicio (YYYY-MM-DD): ");
                        Date fi = Date.valueOf(sc.nextLine());

                        System.out.print("Fecha fin (YYYY-MM-DD): ");
                        Date ff = Date.valueOf(sc.nextLine());

                        cuestionarioDAO.insertarCuestionario(idC, nomC, idPC, fi, ff);
                        break;

                    case 7:
                        System.out.print("ID Pregunta: ");
                        int idPr = sc.nextInt(); sc.nextLine();

                        System.out.print("Descripcion: ");
                        String desc = sc.nextLine();

                        System.out.print("Tipo: ");
                        String tipoR = sc.nextLine();

                        System.out.print("Puntaje: ");
                        int punt = sc.nextInt();

                        System.out.print("ID Cuestionario: ");
                        int idCuest = sc.nextInt(); sc.nextLine();

                        preguntaDAO.insertarPregunta(idPr, desc, tipoR, punt, idCuest);
                        break;

                    case 8:
                        System.out.print("ID Respuesta: ");
                        int idR = sc.nextInt(); sc.nextLine();

                        System.out.print("ID Grupo: ");
                        int idGR = sc.nextInt();

                        System.out.print("ID Pregunta: ");
                        int idPreg = sc.nextInt(); sc.nextLine();

                        System.out.print("Respuesta: ");
                        String resp = sc.nextLine();

                        System.out.print("Fecha (YYYY-MM-DD): ");
                        Date fechaR = Date.valueOf(sc.nextLine());

                        respuestaDAO.insertarRespuestaGrupo(idR, idGR, idPreg, resp, fechaR);
                        break;

                    case 9:
                        System.out.print("ID Evaluacion: ");
                        int idEv = sc.nextInt();

                        System.out.print("ID Grupo: ");
                        int idGE = sc.nextInt();

                        System.out.print("ID Docente: ");
                        int idDE = sc.nextInt();

                        System.out.print("Nota: ");
                        double nota = sc.nextDouble(); sc.nextLine();

                        System.out.print("Concepto: ");
                        String conc = sc.nextLine();

                        System.out.print("Observaciones: ");
                        String obs = sc.nextLine();

                        System.out.print("Fecha: ");
                        Date fechaE = Date.valueOf(sc.nextLine());

                        evaluacionDAO.insertarEvaluacionFinal(idEv, idGE, idDE, nota, conc, obs, fechaE);
                        break;

                    case 10:
                        System.out.print("ID Retro: ");
                        int idRe = sc.nextInt();

                        System.out.print("ID Grupo: ");
                        int idGRR = sc.nextInt();

                        System.out.print("ID Docente: ");
                        int idDR = sc.nextInt(); sc.nextLine();

                        System.out.print("Comentario: ");
                        String com = sc.nextLine();

                        System.out.print("Fecha: ");
                        Date fechaRe = Date.valueOf(sc.nextLine());

                        retroDAO.insertarRetroalimentacion(idRe, idGRR, idDR, com, fechaRe);
                        break;

                    case 11:
                        docenteDAO.listar();
                        break;

                    case 12:
                        System.out.print("ID a eliminar: ");
                        int idEliminar = sc.nextInt();
                        estudianteDAO.eliminar(idEliminar);
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);

        oracle.cerrarConexion();
    }
}