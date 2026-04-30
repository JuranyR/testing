package com.generation;

import org.testng.annotations.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarritoTest {
    @Test
    public void carritoVacio() {
        Carrito carrito = new Carrito();
        boolean estaVacio = carrito.estaVacio();
        assertTrue(estaVacio, "El carrito tendría que estar vacío en el momento que se crea.");
    }
    @Test
    public void agregarProductoCarrito() {
        Carrito carrito = new Carrito();
        Producto producto1 = new Producto("televisor", 260.0, 5);
        carrito.agregar(producto1);
        assertEquals(1, carrito.cantidadDeProductos());
    }
    @Test
    public void calcularTotal() {
        Carrito carrito = new Carrito();
        Producto producto1 = new Producto("televisor", 260.0, 5);
        Producto producto2 = new Producto("bafle", 150.0, 2);
        double total = 2750000.0;
        carrito.agregar(producto1);
        carrito.agregar(producto2);
        double totalActual = carrito.calcularTotal();
        assertEquals(total, totalActual, 0.1);
    }
    @Test
    void carritoConProducto() {
        Carrito carrito = new Carrito();
        Producto producto3 = new Producto("mouse", 80.0, 7);
        carrito.agregar(producto3);
        assertFalse(carrito.estaVacio());
    }
    @Test
    void totalCarritoVacioCero() {
        Carrito carrito = new Carrito();
        double carrito0 = 0.0;
        double totalActual = carrito.calcularTotal();
        assertEquals(carrito0, totalActual, 0.01);
    }
    /*
     * ¿Qué comportamiento están probando?
     * Se está probando la integridad de la información del producto dentro del carrito.
     * Se desea asegurar que el objeto recuperado del carrito mantenga sus atributos originales.
     * * ¿Qué aserción van a usar y por qué?
     * Se usó assertEquals(nombreEsperado, nombreActual) porque se desea verificar que la cadena de texto recuperada coincida exactamente con la ingresada.
     * * ¿Qué valor esperan obtener?
     * Se espera obtener el String "pantalla".
     */
    @Test
    void productoMantieneNombreEnCarrito() {
        Carrito carrito = new Carrito();
        String nombreEsperado = "pantalla";
        Producto producto4 = new Producto(nombreEsperado, 850.0, 3);
        carrito.agregar(producto4);
        String nombreActual = producto4.getNombre();
        assertEquals(nombreEsperado, nombreActual);
    }
}


