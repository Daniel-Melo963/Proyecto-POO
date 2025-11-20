/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author pc
 */
import Modelo.Curso;
import Modelo.Estudiante;
import Modelo.Profesor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GestorColegio {
    private final List<Profesor> profesores;
    private final List<Estudiante> estudiantes;
    private final List<Curso> cursos;

    public GestorColegio() {
        profesores = new ArrayList<>();
        estudiantes = new ArrayList<>();
        cursos = new ArrayList<>();
    }

    public void addProfesor(Profesor p) {
        if (p == null) throw new IllegalArgumentException("Profesor nulo");
        profesores.add(p);
    }

    public boolean removeProfesorByCedula(int cedula) {
        return profesores.removeIf(p -> p.getCedula() == cedula);
    }

    public Optional<Profesor> findProfesorByCedula(int cedula) {
        return profesores.stream().filter(p -> p.getCedula() == cedula).findFirst();
    }

    public List<Profesor> getProfesores() {
        return new ArrayList<>(profesores);
    }

    public void addEstudiante(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("Estudiante nulo");
        estudiantes.add(e);
    }

    public boolean removeEstudianteByName(String nombre) {
        return estudiantes.removeIf(e -> e.getNombre().equalsIgnoreCase(nombre));
    }

    public Optional<Estudiante> findEstudianteByName(String nombre) {
        return estudiantes.stream().filter(e -> e.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }

    public List<Estudiante> getEstudiantes() {
        return new ArrayList<>(estudiantes);
    }

    public void addCurso(Curso c) {
        if (c == null) throw new IllegalArgumentException("Curso nulo");
        cursos.add(c);
    }

    public boolean removeCursoByCodigo(String codigo) {
        return cursos.removeIf(c -> c.getCodigo().equalsIgnoreCase(codigo));
    }

    public Optional<Curso> findCursoByCodigo(String codigo) {
        return cursos.stream().filter(c -> c.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public List<Curso> getCursos() {
        return new ArrayList<>(cursos);
    }
}
