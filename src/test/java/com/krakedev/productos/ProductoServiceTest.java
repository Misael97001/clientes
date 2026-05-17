package com.krakedev.productos;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.clientes.productos.Producto;
import com.krakedev.productos.services.ProductoService;

public class ProductoServiceTest {

    private ProductoService service;

    // Se ejecuta antes de cada test para asegurar una nueva instancia limpia y vacía
    @BeforeEach
    public void setUp() {
        this.service = new ProductoService();
    }

    @Test
    public void testCrearProductoExitoso() {
        Producto nuevo = new Producto("Laptop", 101, 850.00, 10);
        
        Producto resultado = service.crear(nuevo);
        
        // Se espera que retorne el producto insertado (no nulo) y con los datos correctos
        assertNotNull(resultado);
        assertEquals(101, resultado.getCodigo());
        assertEquals("Laptop", resultado.getNombre());
    }

    @Test
    public void testCrearProductoDuplicado() {
        Producto p1 = new Producto("Teclado", 202, 25.00, 50);
        Producto p2 = new Producto("Mouse", 202, 15.00, 30); // Mismo código
        
        service.crear(p1);
        Producto resultado = service.crear(p2);
        
        // Se espera que retorne null porque el código 202 ya existe en la lista
        assertNull(resultado);
    }

    @Test
    public void testBuscarProductoExistente() {
        Producto p = new Producto("Monitor", 303, 200.00, 15);
        service.crear(p);
        
        Producto resultado = service.buscarPorCodigo(303);
        
        // Se espera encontrar el producto y que sus datos coincidan
        assertNotNull(resultado);
        assertEquals("Monitor", resultado.getNombre());
    }

    @Test
    public void testBuscarProductoNoExistente() {
        // Buscamos en una lista vacía o un código que no se ha agregado
        Producto resultado = service.buscarPorCodigo(999);
        
        // Se espera que retorne null al no encontrar coincidencia
        assertNull(resultado);
    }

    @Test
    public void testListarProductos() {
        Producto p1 = new Producto("Impresora", 404, 150.00, 5);
        Producto p2 = new Producto("Parlantes", 405, 45.00, 20);
        service.crear(p1);
        service.crear(p2);
        
        ArrayList<Producto> lista = service.listar();
        
        // Se espera que el tamaño de la lista sea exactamente 2
        assertEquals(2, lista.size());
    }

    @Test
    public void testActualizarProductoExistente() {
        Producto original = new Producto("Disco Duro", 505, 80.00, 12);
        service.crear(original);
        
        Producto datosNuevos = new Producto("Disco Duro SSD", 505, 95.00, 8);
        Producto resultado = service.actualizar(505, datosNuevos);
        
        // Se espera que retorne el producto modificado con los nuevos valores
        assertNotNull(resultado);
        assertEquals("Disco Duro SSD", resultado.getNombre());
        assertEquals(95.00, resultado.getPrecio());
        assertEquals(8, resultado.getStock());
    }

    @Test
    public void testActualizarProductoNoExistente() {
        Producto datosNuevos = new Producto("Audífonos", 606, 30.00, 10);
        Producto resultado = service.actualizar(606, datosNuevos);
        
        // Se espera que retorne null porque el producto con código 606 no existe
        assertNull(resultado);
    }

    @Test
    public void testEliminarProductoExistente() {
        Producto p = new Producto("Memoria RAM", 707, 45.00, 25);
        service.crear(p);
        
        boolean resultado = service.eliminar(707);
        
        // Se espera que retorne true confirmando la eliminación del elemento
        assertTrue(resultado);
        
        // Adicionalmente se verifica que ya no exista en el servicio
        assertNull(service.buscarPorCodigo(707));
    }

    @Test
    public void testEliminarProductoNoExistente() {
        boolean resultado = service.eliminar(808);
        
        // Se espera que retorne false porque el código 808 no existe para ser eliminado
        assertFalse(resultado);
    }
}