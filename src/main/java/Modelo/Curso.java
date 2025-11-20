/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author pc
 */
import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nombre;
    private String codigo;
    private Profesor profesorAsignado;
    private final List<Estudiante> estudiantes;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estudiantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Profesor getProfesorAsignado() {
        return profesorAsignado;
    }

    public void setProfesorAsignado(Profesor profesorAsignado) {
        this.profesorAsignado = profesorAsignado;
    }

    public List<Estudiante> getEstudiantes() {
        return new ArrayList<>(estudiantes);
    }

    public void addEstudiante(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("Estudiante nulo");
        if (!estudiantes.contains(e)) estudiantes.add(e);
    }

    public boolean removeEstudianteByName(String nombre) {
        for (Estudiante s : new ArrayList<>(estudiantes)) {
            if (s.getNombre().equalsIgnoreCase(nombre)) {
                estudiantes.remove(s);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Curso{" + "nombre=" + nombre + ", codigo=" + codigo + ", profesor=" + (profesorAsignado != null ? profesorAsignado.getNombre() : "Sin asignar") + ", numEstudiantes=" + estudiantes.size() + '}';
    }
}

