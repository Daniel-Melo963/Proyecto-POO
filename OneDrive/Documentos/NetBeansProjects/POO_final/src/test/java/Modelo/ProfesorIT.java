/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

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
public class ProfesorIT {
    
    public ProfesorIT() {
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
     * Test of getCedula method, of class Profesor.
     */
    @Test
    public void testGetCedula() {
        System.out.println("getCedula");
        Profesor instance = null;
        int expResult = 0;
        int result = instance.getCedula();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setCedula method, of class Profesor.
     */
    @Test
    public void testSetCedula() {
        System.out.println("setCedula");
        int cedula = 0;
        Profesor instance = null;
        instance.setCedula(cedula);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getSalario method, of class Profesor.
     */
    @Test
    public void testGetSalario() {
        System.out.println("getSalario");
        Profesor instance = null;
        double expResult = 0.0;
        double result = instance.getSalario();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setSalario method, of class Profesor.
     */
    @Test
    public void testSetSalario() {
        System.out.println("setSalario");
        double salario = 0.0;
        Profesor instance = null;
        instance.setSalario(salario);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getHorasTrabajadas method, of class Profesor.
     */
    @Test
    public void testGetHorasTrabajadas() {
        System.out.println("getHorasTrabajadas");
        Profesor instance = null;
        int expResult = 0;
        int result = instance.getHorasTrabajadas();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setHorasTrabajadas method, of class Profesor.
     */
    @Test
    public void testSetHorasTrabajadas() {
        System.out.println("setHorasTrabajadas");
        int horasTrabajadas = 0;
        Profesor instance = null;
        instance.setHorasTrabajadas(horasTrabajadas);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of salarioMensual method, of class Profesor.
     */
    @Test
    public void testSalarioMensual() {
        System.out.println("salarioMensual");
        Profesor instance = null;
        double expResult = 0.0;
        double result = instance.salarioMensual();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of prestacionesSociales method, of class Profesor.
     */
    @Test
    public void testPrestacionesSociales() {
        System.out.println("prestacionesSociales");
        Profesor instance = null;
        double expResult = 0.0;
        double result = instance.prestacionesSociales();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of tipo method, of class Profesor.
     */
    @Test
    public void testTipo() {
        System.out.println("tipo");
        Profesor instance = null;
        instance.tipo();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class Profesor.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Profesor instance = null;
        String expResult = "";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
