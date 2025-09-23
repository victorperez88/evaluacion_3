

import org.example.Restar;
import org.example.Sumar;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de prueba para App.java
 */
public class AppTest {

    @Test
    void testSuma() {

        int result = Sumar.sum(3, 4); // Llamamos al método suma);
        assertEquals(7, result, "La suma de 3 + 4 debería ser 7");
    }


    @Test
    void testResta() {

        int result = Restar.resta(5, 0);
        // Llamamos al método resta
        assertEquals(5, result, "La resta de 5 - 0 debería ser 5");
    }

}