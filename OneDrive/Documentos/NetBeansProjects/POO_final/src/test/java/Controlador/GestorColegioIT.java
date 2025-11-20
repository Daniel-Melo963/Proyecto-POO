/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Controlador;

import Modelo.Curso;
import Modelo.Estudiante;
import Modelo.Profesor;
import java.util.List;
import java.util.Optional;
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
public class GestorColegioIT {
    
    public GestorColegioIT() {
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
     * Test of addProfesor method, of class GestorColegio.
     */
    @Test
    public void testAddProfesor() {
        System.out.println("addProfesor");
        Profesor p = null;
        GestorColegio instance = new GestorColegio();
        instance.addProfesor(p);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeProfesorByCedula method, of class GestorColegio.
     */
    @Test
    public void testRemoveProfesorByCedula() {
        System.out.println("removeProfesorByCedula");
        int cedula = 0;
        GestorColegio instance = new GestorColegio();
        boolean expResult = false;
        boolean result = instance.removeProfesorByCedula(cedula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findProfesorByCedula method, of class GestorColegio.
     */
    @Test
    public void testFindProfesorByCedula() {
        System.out.println("findProfesorByCedula");
        int cedula = 0;
        GestorColegio instance = new GestorColegio();
        Optional<Profesor> expResult = null;
        Optional<Profesor> result = instance.findProfesorByCedula(cedula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getProfesores method, of class GestorColegio.
     */
    @Test
    public void testGetProfesores() {
        System.out.println("getProfesores");
        GestorColegio instance = new GestorColegio();
        List<Profesor> expResult = null;
        List<Profesor> result = instance.getProfesores();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addEstudiante method, of class GestorColegio.
     */
    @Test
    public void testAddEstudiante() {
        System.out.println("addEstudiante");
        Estudiante e = null;
        GestorColegio instance = new GestorColegio();
        instance.addEstudiante(e);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeEstudianteByName method, of class GestorColegio.
     */
    @Test
    public void testRemoveEstudianteByName() {
        System.out.println("removeEstudianteByName");
        String nombre = "";
        GestorColegio instance = new GestorColegio();
        boolean expResult = false;
        boolean result = instance.removeEstudianteByName(nombre);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findEstudianteByName method, of class GestorColegio.
     */
    @Test
    public void testFindEstudianteByName() {
        System.out.println("findEstudianteByName");
        String nombre = "";
        GestorColegio instance = new GestorColegio();
        Optional<Estudiante> expResult = null;
        Optional<Estudiante> result = instance.findEstudianteByName(nombre);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEstudiantes method, of class GestorColegio.
     */
    @Test
    public void testGetEstudiantes() {
        System.out.println("getEstudiantes");
        GestorColegio instance = new GestorColegio();
        List<Estudiante> expResult = null;
        List<Estudiante> result = instance.getEstudiantes();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addCurso method, of class GestorColegio.
     */
    @Test
    public void testAddCurso() {
        System.out.println("addCurso");
        Curso c = null;
        GestorColegio instance = new GestorColegio();
        instance.addCurso(c);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeCursoByCodigo method, of class GestorColegio.
     */
    @Test
    public void testRemoveCursoByCodigo() {
        System.out.println("removeCursoByCodigo");
        String codigo = "";
        GestorColegio instance = new GestorColegio();
        boolean expResult = false;
        boolean result = instance.removeCursoByCodigo(codigo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of findCursoByCodigo method, of class GestorColegio.
     */
    @Test
    public void testFindCursoByCodigo() {
        System.out.println("findCursoByCodigo");
        String codigo = "";
        GestorColegio instance = new GestorColegio();
        Optional<Curso> expResult = null;
        Optional<Curso> result = instance.findCursoByCodigo(codigo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCursos method, of class GestorColegio.
     */
    @Test
    public void testGetCursos() {
        System.out.println("getCursos");
        GestorColegio instance = new GestorColegio();
        List<Curso> expResult = null;
        List<Curso> result = instance.getCursos();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
