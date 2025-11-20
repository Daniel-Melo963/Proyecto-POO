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

public class Estudiante extends Persona {
    private final List<Double> notas;

    public Estudiante(String nombre, int telefono, String direccion, String fecha) {
        super(nombre, direccion, telefono, fecha);
        this.notas = new ArrayList<>();
    }

    public void añadirNota(double nota) {
        if (nota < 0.0 || nota > 5.0) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 5");
        }
        notas.add(nota);
    }

    public void actualizarNota(int indice, double nota) {
        if (nota < 0.0 || nota > 5.0) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 5");
        }
        if (indice < 0 || indice >= notas.size()) {
            throw new IndexOutOfBoundsException("Índice de nota inválido");
        }
        notas.set(indice, nota);
    }

    public void eliminarNota(int indice) {
        if (indice < 0 || indice >= notas.size()) {
            throw new IndexOutOfBoundsException("Índice de nota inválido");
        }
        notas.remove(indice);
    }

    public List<Double> getNotas() {
        return new ArrayList<>(notas);
    }

    public double getPromedio() {
        if (notas.isEmpty()) return 0.0;
        double suma = 0.0;
        for (Double n : notas) suma += n;
        return suma / notas.size();
    }

    @Override
    public void tipo() {
        System.out.print("Soy un estudiante");
    }

    @Override
    public String toString() {
        return "Estudiante{" + "nombre=" + getNombre() + ", telefono=" + getTelefono() + ", direccion=" + getDireccion() + ", fecha=" + getFecha()
                + ", notas=" + notas + ", promedio=" + String.format("%.2f", getPromedio()) + '}';
    }
}
