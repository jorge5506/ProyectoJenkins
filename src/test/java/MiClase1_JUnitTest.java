/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import static com.mycompany.miclase1.MiClase1.dia_laboral;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tarde
 */
public class MiClase1_JUnitTest {
    
    public MiClase1_JUnitTest() {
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

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    @Test
    public void MiClaseLunes() {
        assertEquals(dia_laboral("Lunes"), true);
    }

    @Test
    public void MiClaseMartes() {
        assertEquals(dia_laboral("Martes"), true);
    }
    @Test
    public void MiClaseMiercoles() {
        assertEquals(dia_laboral("Miercoles"), true);
    }
    @Test
    public void MiClaseJueves() {
        assertEquals(dia_laboral("Jueves"), true);
    }
    @Test
    public void MiClaseViernes() {
        assertEquals(dia_laboral("Viernes"), true);
    }
    @Test
    public void MiClaseSabado() {
        assertEquals(dia_laboral("Sabado"), false);
    }
    @Test
    public void MiClaseDomingo() {
        assertEquals(dia_laboral("Domingo"), false);
    }
    @Test
    public void MiClaseDefault() {
        assertEquals(dia_laboral("Jorge"), false);
    }
    
}