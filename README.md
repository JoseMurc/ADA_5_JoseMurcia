# ADA_5_JoseMurcia

## Descripcion general
El programa de Gestor Inventario es un sistema pequeño de gestion de inventario de una biblioteca que consta de 3 metodos:
- calcularPrecioFinal(): calcula el precio final de una adquisicion usando el precio base y descuento, si el cliente es frecuente, se aplica un descuento del 5%
- hayStockSuficiente(): Verifica si el stock actual es mayor o igual a la cantidad de libros solicitada
- generarCodigoLote(): Genera uun codigo de lote para una categora con el formato [CATEGORIA]-[NUMERO]

## Cambios

Originalmente el codigo tenia diversos errores que derivaban en fallos en plena ejecucion asi que se hicieron los siguientes cambios:

- Se añadio condicional en calcularPrecioFinal() para verificar que el descuento aplicao estuviera entre 0-100
- Se cambio numero magico de 0.05 por una constante en calcularPrecioFinal()
- Se modifico el operador del return en hayStockSuficiente(), de ser ">" a ">=" para evitar que diera false cuando habia igualdad
- Se añadio otro operador "||" para considerar el caso de que el numero de un codigo de lote fuera 0 o negativo (para que retornara null tambien)
- Se añadieron comentarios de javadoc en GestorInventario.java
- Se añadio una clase GestorInventarioTest.java con 6 tests que pasan actualmente
- Se añadio documentacion HTML en docs/,  accesible en docs/index.html
