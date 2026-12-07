package src.main.java;
/**
 * Clase que gestiona el inventario y las operaciones relacionadas con los productos como calculo de precio final,
 * verificación de stock y generación de codigos de lote.
 * @author Jose Murcia
 * @version 1.0
 */
public class GestorInventario {

    private static final double DESCUENTO_CLIENTE_FRECUENTE = 0.05;
    
    /**
     * Calcula el precio final de un producto aplicando un descuento y un descuento adicional si el cliente es frecuente.
     * No acepta precios en 0 o negativos, ni descuentos fuera del rango 0-100, para evitar precios invalidos.
     * @param precioBase
     * @param porcentajeDescuento
     * @param esClienteFrecuente
     * @return total a pagar por el producto
     * @throws IllegalArgumentException si el precio es negativo o el descuento esta fuera del rango 0-100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * DESCUENTO_CLIENTE_FRECUENTE);
        }
        return total;
    }

    /**
     * Verifica si hay stock suficiente para una cantidad solicitada.
     * No acepta stock negativo ni cantidades solicitadas menores o iguales a 0, para evitar errores de validacion.
     * @param stockActual
     * @param cantidadSolicitada
     * @return true si hay stock suficiente, false en caso contrario o si cantidad solicitada es menor o igual a 0
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un codigo de lote a partir de una categoría y un numero.
     * No acepta categorías nulas o vacias, ni números menores o iguales a 0, para evitar codigos de lote invalidos.
     * @param categoria
     * @param numero
     * @return codigo de lote en formato "CATEGORIA-NUMERO" (String) o null si los parametros son invalidos
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}