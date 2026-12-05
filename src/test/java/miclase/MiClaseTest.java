package miclase;

import org.junit.Test;
import static org.junit.Assert.*;

public class MiClaseTest {

    @Test
    public void testLunes() {
        assertTrue(MiClase.dia_laboral("Lunes"));
    }

    @Test
    public void testMartes() {
        assertTrue(MiClase.dia_laboral("Martes"));
    }

    @Test
    public void testMiercoles() {
        assertTrue(MiClase.dia_laboral("Miercoles"));
    }

    @Test
    public void testJueves() {
        assertTrue(MiClase.dia_laboral("Jueves"));
    }

    @Test
    public void testViernes() {
        assertTrue(MiClase.dia_laboral("Viernes"));
    }

    @Test
    public void testSabado() {
        assertFalse(MiClase.dia_laboral("Sabado"));
    }

    @Test
    public void testDomingo() {
        assertFalse(MiClase.dia_laboral("Domingo"));
    }

    @Test
    public void testValorNoValido() {
        assertFalse(MiClase.dia_laboral("Festivo"));
    }

    @Test
    public void testCadenaVacia() {
        assertFalse(MiClase.dia_laboral(""));
    }

    @Test
    public void testMinusculas() {
        assertFalse(MiClase.dia_laboral("lunes"));
    }

    @Test
    public void testConTilde() {
        assertFalse(MiClase.dia_laboral("Miércoles"));
    }

    @Test(expected = NullPointerException.class)
    public void testNull() {
        MiClase.dia_laboral(null);
    }
}
