/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author pc
 */
public class Profesor extends Persona {
    private int cedula;
    private double salario;
    private int horasTrabajadas;

    public Profesor(String nombre, int telefono, String direccion, String fecha, int cedula) {
        super(nombre, direccion, telefono, fecha);
        this.cedula = cedula;
        this.salario = 0.0;
        this.horasTrabajadas = 0;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario < 0.0) {
            throw new IllegalArgumentException("Salario no puede ser negativo");
        }
        this.salario = salario;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas < 0) {
            throw new IllegalArgumentException("Horas no pueden ser negativas");
        }
        this.horasTrabajadas = horasTrabajadas;
    }

    public double salarioMensual() {
        return salario + (horasTrabajadas * 0.20);
    }

    public double prestacionesSociales() {
        return salarioMensual() * 0.17;
    }

    @Override
    public void tipo() {
        System.out.print("Soy un profesor");
    }

    @Override
    public String toString() {
        return "Profesor{" + "nombre=" + getNombre() + ", cedula=" + cedula + ", salario=" + salario + ", horasTrabajadas=" + horasTrabajadas + '}';
    }
}
