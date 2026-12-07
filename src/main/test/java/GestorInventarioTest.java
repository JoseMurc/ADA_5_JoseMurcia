package src.main.test.java;

import org.junit.jupiter.api.Test;
import src.main.java.GestorInventario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestorInventarioTest {

    //private static final double DELTA = 0.001;

    @Test
    void calcularPrecioFinal_sinDescuento_devuelvePrecioBase() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        double resultado = gestor.calcularPrecioFinal(200.0, 0, false);
        // Assert
        assertEquals(200.0, resultado);
    }

    @Test
    void calcularPrecioFinal_descuentoDel100_devuelveCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        double resultado = gestor.calcularPrecioFinal(200.0, 100, false);
        // Assert
        assertEquals(0.0, resultado);
    }

    @Test
    void calcularPrecioFinal_clienteFrecuente_aplicaCincoPorCientoExtraSobreElDescuento() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act: 200 - 10% = 180; 180 - 5% = 171
        double resultado = gestor.calcularPrecioFinal(200.0, 10, true);
        // Assert
        assertEquals(171.0, resultado);
    }

    @Test
    void calcularPrecioFinal_descuentoFueraDeRango_lanzaIllegalArgumentException() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(200.0, -10, false));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(200.0, 150, false));
    }

    @Test
    void hayStockSuficiente_casosLimite_respetaIgualdadYCantidadesInvalidas() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean stockExacto = gestor.hayStockSuficiente(10, 10);
        boolean stockInsuficiente = gestor.hayStockSuficiente(9, 10);
        boolean cantidadCero = gestor.hayStockSuficiente(10, 0);
        // Assert
        assertTrue(stockExacto);
        assertFalse(stockInsuficiente);
        assertFalse(cantidadCero);
    }

    @Test
    void generarCodigoLote_entradaValidaEInvalida_normalizaORetornaNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        String codigoValido = gestor.generarCodigoLote("  libros ", 5);
        String categoriaNula = gestor.generarCodigoLote(null, 5);
        String categoriaVacia = gestor.generarCodigoLote("   ", 5);
        String numeroCero = gestor.generarCodigoLote("libros", 0);
        String numeroNegativo = gestor.generarCodigoLote("libros", -3);
        // Assert
        assertEquals("LIBROS-5", codigoValido);
        assertNull(categoriaNula);
        assertNull(categoriaVacia);
        assertNull(numeroCero);
        assertNull(numeroNegativo);
    }
}
