/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author juanj
 */
public class EstudianteIT {
    
    public EstudianteIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of añadirNota method, of class Estudiante.
     */
    @Test
    public void testAñadirNota() {
        System.out.println("a\u00f1adirNota");
        double nota = 0.0;
        Estudiante instance = null;
        instance.añadirNota(nota);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of actualizarNota method, of class Estudiante.
     */
    @Test
    public void testActualizarNota() {
        System.out.println("actualizarNota");
        int indice = 0;
        double nota = 0.0;
        Estudiante instance = null;
        instance.actualizarNota(indice, nota);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of eliminarNota method, of class Estudiante.
     */
    @Test
    public void testEliminarNota() {
        System.out.println("eliminarNota");
        int indice = 0;
        Estudiante instance = null;
        instance.eliminarNota(indice);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNotas method, of class Estudiante.
     */
    @Test
    public void testGetNotas() {
        System.out.println("getNotas");
        Estudiante instance = null;
        List<Double> expResult = null;
        List<Double> result = instance.getNotas();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPromedio method, of class Estudiante.
     */
    @Test
    public void testGetPromedio() {
        System.out.println("getPromedio");
        Estudiante instance = null;
        double expResult = 0.0;
        double result = instance.getPromedio();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of tipo method, of class Estudiante.
     */
    @Test
    public void testTipo() {
        System.out.println("tipo");
        Estudiante instance = null;
        instance.tipo();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class Estudiante.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Estudiante instance = null;
        String expResult = "";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
