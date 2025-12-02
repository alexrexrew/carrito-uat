package com.ejemplo.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void CA01_debeAgregarUnProductoAlCarrito() {
        // Dado un carrito vacío
        ShoppingCart cart = new ShoppingCart();
        Product productA = new Product("A", "Producto A", 10.0);
        
        // Cuando agrego 1 unidad del producto A
        cart.addProduct(productA, 1);
        
        // Entonces el carrito contiene A x1 y total = 10.0
        assertEquals(1, cart.getTotalItems());
        assertEquals(10.0, cart.getTotalAmount(), 0.001);
        assertFalse(cart.isEmpty());
    }

    @Test
    void CA02_debeActualizarCantidadDeUnProducto() {
        // Dado un carrito con A x1
        ShoppingCart cart = new ShoppingCart();
        Product productA = new Product("A", "Producto A", 10.0);
        cart.addProduct(productA, 1);
        
        // Cuando actualizo cantidad a 3
        cart.updateQuantity("A", 3);
        
        // Entonces total ítems = 3, total = 30.0
        assertEquals(3, cart.getTotalItems());
        assertEquals(30.0, cart.getTotalAmount(), 0.001);
    }

    @Test
    void CA03_debeEliminarProductoDelCarrito() {
        // Dado un carrito con A x1
        ShoppingCart cart = new ShoppingCart();
        Product productA = new Product("A", "Producto A", 10.0);
        cart.addProduct(productA, 1);
        
        // Cuando elimino A
        cart.removeProduct("A");
        
        // Entonces el carrito queda vacío
        assertTrue(cart.isEmpty());
        assertEquals(0, cart.getTotalItems());
        assertEquals(0.0, cart.getTotalAmount(), 0.001);
    }

    @Test
    void CA05_debeLanzarErrorAlEliminarProductoInexistente() {
        // Dado un carrito vacío
        ShoppingCart cart = new ShoppingCart();
        
        // Cuando intento eliminar producto que no existe
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> cart.removeProduct("X"));
            
        // Entonces se lanza mensaje de error
        assertTrue(exception.getMessage().contains("no está en el carrito"));
    }
}