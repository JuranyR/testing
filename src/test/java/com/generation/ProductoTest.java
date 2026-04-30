package com.generation;


import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    @Test
    public void precioProducto() {
        double precio = 3500.0;
        Producto producto1 = new Producto("esfero", precio, 5);
        double precioConstructor = producto1.getPrecio();
        assertEquals(precio, precioConstructor);
     }
    @Test
    public void stock() {
        int stock = 3;
        Producto producto2 = new Producto("cartuchera", 20000.0, stock);
        boolean esMayor = producto2.estaDisponible();
        assertTrue(esMayor);
    }
    @Test
    public void noDisponible() {
        int stock = 0;
        Producto producto3 = new Producto("maleta", 150000.0, stock);
        boolean noStock = producto3.estaDisponible();
        assertEquals(false, noStock);
    }
    @Test
    public void reducirStock(){
        int stock = 3;
        Producto producto4 = new Producto("computador", 3500000.0, stock);
        producto4.reducirStock(2);
        assertEquals(1, producto4.getStock());
    }
    @Test
    public void reducirMasStock(){
        int stock = 5;
        Producto producto5 = new Producto("marcador", 2500.0, stock);
        assertThrows(IllegalArgumentException.class, () -> {
            producto5.reducirStock(10);
        }, "Retorna IllegalArgumentException cuando la cantidad supera el stock");
    }
    @Test
    void productoPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Producto Invalido", -100.0, 10);
        }, "Retorna IllegalArgumentException porque el precio no puede ser negativo");
    }
}
