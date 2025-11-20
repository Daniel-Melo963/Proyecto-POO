/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author pc
 */
import Controlador.GestorColegio;
import Modelo.Curso;
import Modelo.Estudiante;
import Modelo.Profesor;
import javax.swing.JOptionPane;
import java.util.Optional;

public class ColegioAplicacion {
    private static final GestorColegio gestor = new GestorColegio();

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = mostrarMenu();
            ejecutarOpcion(opcion);
        } while (opcion != 18);
    }

    private static int mostrarMenu() {
        String menu;
        menu = """
               Men\u00fa Principal
               1 Registrar Profesor
               2 Editar Profesor
               3 Borrar Profesor
               4 Ver Profesores
               5 Registrar Estudiante
               6 Editar Estudiante
               7 Borrar Estudiante
               8 Ver Estudiantes
               9 Gestionar notas Estudiante
               10 A\u00f1adir Curso
               11 Ver Curso
               12 Editar Curso
               13 Borrar Curso
               14 Ver Cursos
               15 Asignar Estudiante a Curso
               16 Quitar Estudiante de Curso
               17 Asignar Profesor a Curso
               18 Salir
               """;
        String s = JOptionPane.showInputDialog(menu);
        if (s == null) return 18;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarProfesor();
            case 2 -> editarProfesor();
            case 3 -> borrarProfesor();
            case 4 -> verProfesores();
            case 5 -> registrarEstudiante();
            case 6 -> editarEstudiante();
            case 7 -> borrarEstudiante();
            case 8 -> verEstudiantes();
            case 9 -> gestionarNotas();
            case 10 -> anadirCurso();
            case 11 -> verCurso();
            case 12 -> editarCurso();
            case 13 -> borrarCurso();
            case 14 -> verCursos();
            case 15 -> asignarEstudianteACurso();
            case 16 -> quitarEstudianteDeCurso();
            case 17 -> asignarProfesorACurso();
            case 18 -> JOptionPane.showMessageDialog(null, "Fin del programa.");
            default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
        }
    }

    private static void registrarProfesor() {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        if (nombre == null) return;
        int telefono = Integer.parseInt(JOptionPane.showInputDialog("Telefono (numero):"));
        String direccion = JOptionPane.showInputDialog("Direccion:");
        String fecha = JOptionPane.showInputDialog("Fecha:");
        int cedula = Integer.parseInt(JOptionPane.showInputDialog("Cedula:"));
        Profesor p = new Profesor(nombre, telefono, direccion, fecha, cedula);
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Salario base:"));
        int horas = Integer.parseInt(JOptionPane.showInputDialog("Horas trabajadas:"));
        p.setSalario(salario);
        p.setHorasTrabajadas(horas);
        gestor.addProfesor(p);
        JOptionPane.showMessageDialog(null, "Profesor registrado:\n" + p.toString());
    }

    private static void editarProfesor() {
        int cedula = Integer.parseInt(JOptionPane.showInputDialog("Cedula del profesor a editar:"));
        Optional<Profesor> opt = gestor.findProfesorByCedula(cedula);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Profesor no encontrado");
            return;
        }
        Profesor p = opt.get();
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Salario actual: " + p.getSalario() + "\nNuevo salario:"));
        int horas = Integer.parseInt(JOptionPane.showInputDialog("Horas actuales: " + p.getHorasTrabajadas() + "\nNuevas horas:"));
        p.setSalario(salario);
        p.setHorasTrabajadas(horas);
        JOptionPane.showMessageDialog(null, "Profesor actualizado:\n" + p.toString());
    }

    private static void borrarProfesor() {
        int cedula = Integer.parseInt(JOptionPane.showInputDialog("Cedula del profesor a borrar:"));
        boolean ok = gestor.removeProfesorByCedula(cedula);
        JOptionPane.showMessageDialog(null, ok ? "Profesor borrado" : "Profesor no encontrado");
    }

    private static void verProfesores() {
        StringBuilder sb = new StringBuilder();
        for (Profesor p : gestor.getProfesores()) {
            sb.append(p.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No hay profesores" : sb.toString());
    }

    private static void registrarEstudiante() {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        if (nombre == null) return;
        int telefono = Integer.parseInt(JOptionPane.showInputDialog("Telefono (numero):"));
        String direccion = JOptionPane.showInputDialog("Direccion:");
        String fecha = JOptionPane.showInputDialog("Fecha:");
        Estudiante e = new Estudiante(nombre, telefono, direccion, fecha);
        gestor.addEstudiante(e);
        JOptionPane.showMessageDialog(null, "Estudiante registrado:\n" + e.toString());
    }

    private static void editarEstudiante() {
        String nombre = JOptionPane.showInputDialog("Nombre del estudiante a editar:");
        Optional<Estudiante> opt = gestor.findEstudianteByName(nombre);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
            return;
        }
        Estudiante e = opt.get();
        String direccion = JOptionPane.showInputDialog("Direccion actual: " + e.getDireccion() + "\nNueva direccion:");
        int telefono = Integer.parseInt(JOptionPane.showInputDialog("Telefono actual: " + e.getTelefono() + "\nNuevo telefono:"));
        e.setDireccion(direccion);
        e.setTelefono(telefono);
        JOptionPane.showMessageDialog(null, "Estudiante actualizado:\n" + e.toString());
    }

    private static void borrarEstudiante() {
        String nombre = JOptionPane.showInputDialog("Nombre del estudiante a borrar:");
        boolean ok = gestor.removeEstudianteByName(nombre);
        JOptionPane.showMessageDialog(null, ok ? "Estudiante borrado" : "Estudiante no encontrado");
    }

    private static void verEstudiantes() {
        StringBuilder sb = new StringBuilder();
        for (Estudiante e : gestor.getEstudiantes()) {
            sb.append(e.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No hay estudiantes" : sb.toString());
    }

    private static void gestionarNotas() {
        String nombre = JOptionPane.showInputDialog("Nombre del estudiante para gestionar notas:");
        Optional<Estudiante> opt = gestor.findEstudianteByName(nombre);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
            return;
        }
        Estudiante e = opt.get();
        String menu = "1 Añadir nota\n2 Actualizar nota\n3 Eliminar nota\n4 Ver notas y promedio\n";
        int op = Integer.parseInt(JOptionPane.showInputDialog(menu));
        try {
            switch (op) {
                case 1 -> {
                    double nota = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota (0-5):"));
                    e.añadirNota(nota);
                    JOptionPane.showMessageDialog(null, "Nota añadida. Notas: " + e.getNotas());
                }
                case 2 -> {
                    int idx = Integer.parseInt(JOptionPane.showInputDialog("Notas actuales: " + e.getNotas() + "\nÍndice a actualizar (0-based):"));
                    double nueva = Double.parseDouble(JOptionPane.showInputDialog("Nueva nota (0-5):"));
                    e.actualizarNota(idx, nueva);
                    JOptionPane.showMessageDialog(null, "Nota actualizada. Notas: " + e.getNotas());
                }
                case 3 -> {
                    int idx = Integer.parseInt(JOptionPane.showInputDialog("Notas actuales: " + e.getNotas() + "\nÍndice a eliminar (0-based):"));
                    e.eliminarNota(idx);
                    JOptionPane.showMessageDialog(null, "Nota eliminada. Notas: " + e.getNotas());
                }
                case 4 -> JOptionPane.showMessageDialog(null, "Notas: " + e.getNotas() + "\nPromedio: " + e.getPromedio());
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    private static void anadirCurso() {
        String nombre = JOptionPane.showInputDialog("Nombre del curso:");
        String codigo = JOptionPane.showInputDialog("Codigo del curso:");
        Curso c = new Curso(nombre, codigo);
        gestor.addCurso(c);
        JOptionPane.showMessageDialog(null, "Curso creado:\n" + c.toString());
    }

    private static void verCurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso a ver:");
        Optional<Curso> opt = gestor.findCursoByCodigo(codigo);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Curso no encontrado");
            return;
        }
        Curso c = opt.get();
        JOptionPane.showMessageDialog(null, c.toString() + "\nEstudiantes: " + c.getEstudiantes());
    }

    private static void editarCurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso a editar:");
        Optional<Curso> opt = gestor.findCursoByCodigo(codigo);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Curso no encontrado");
            return;
        }
        Curso c = opt.get();
        String menu = "1 Cambiar nombre\n2 Cambiar codigo\n3 Asignar profesor\n";
        int op = Integer.parseInt(JOptionPane.showInputDialog(menu));
        switch (op) {
            case 1 -> {
                String nuevo = JOptionPane.showInputDialog("Nombre actual: " + c.getNombre() + "\nNuevo nombre:");
                c.setNombre(nuevo);
            }
            case 2 -> {
                String nuevo = JOptionPane.showInputDialog("Codigo actual: " + c.getCodigo() + "\nNuevo codigo:");
                c.setCodigo(nuevo);
            }
            case 3 -> {
                int cedula = Integer.parseInt(JOptionPane.showInputDialog("Cedula del profesor a asignar:"));
                Optional<Profesor> pOpt = gestor.findProfesorByCedula(cedula);
                if (pOpt.isPresent()) {
                    c.setProfesorAsignado(pOpt.get());
                } else {
                    JOptionPane.showMessageDialog(null, "Profesor no encontrado");
                }
            }
            default -> JOptionPane.showMessageDialog(null, "Opción inválida");
        }
        JOptionPane.showMessageDialog(null, "Curso actualizado:\n" + c.toString());
    }

    private static void borrarCurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso a borrar:");
        boolean ok = gestor.removeCursoByCodigo(codigo);
        JOptionPane.showMessageDialog(null, ok ? "Curso borrado" : "Curso no encontrado");
    }

    private static void verCursos() {
        StringBuilder sb = new StringBuilder();
        for (Curso c : gestor.getCursos()) {
            sb.append(c.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No hay cursos" : sb.toString());
    }

    private static void asignarEstudianteACurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso:");
        Optional<Curso> opt = gestor.findCursoByCodigo(codigo);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Curso no encontrado");
            return;
        }
        Curso c = opt.get();
        String nombreEst = JOptionPane.showInputDialog("Nombre del estudiante a añadir:");
        Optional<Estudiante> eOpt = gestor.findEstudianteByName(nombreEst);
        if (eOpt.isPresent()) {
            c.addEstudiante(eOpt.get());
            JOptionPane.showMessageDialog(null, "Estudiante añadido al curso");
        } else {
            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
        }
    }

    private static void quitarEstudianteDeCurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso:");
        Optional<Curso> opt = gestor.findCursoByCodigo(codigo);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Curso no encontrado");
            return;
        }
        Curso c = opt.get();
        String nombreEst = JOptionPane.showInputDialog("Nombre del estudiante a quitar:");
        boolean removed = c.removeEstudianteByName(nombreEst);
        JOptionPane.showMessageDialog(null, removed ? "Estudiante removido del curso" : "Estudiante no encontrado en el curso");
    }

    private static void asignarProfesorACurso() {
        String codigo = JOptionPane.showInputDialog("Codigo del curso:");
        Optional<Curso> opt = gestor.findCursoByCodigo(codigo);
        if (opt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Curso no encontrado");
            return;
        }
        Curso c = opt.get();
        int cedula = Integer.parseInt(JOptionPane.showInputDialog("Cedula del profesor a asignar:"));
        Optional<Profesor> pOpt = gestor.findProfesorByCedula(cedula);
        if (pOpt.isPresent()) {
            c.setProfesorAsignado(pOpt.get());
            JOptionPane.showMessageDialog(null, "Profesor asignado al curso");
        } else {
            JOptionPane.showMessageDialog(null, "Profesor no encontrado");
        }
    }
}
