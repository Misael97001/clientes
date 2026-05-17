package com.krakedev.productos.controller;

import java.util.ArrayList;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.clientes.productos.Producto;
import com.krakedev.productos.services.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    // Dependencia del servicio
    private final ProductoService productoService;

    // Inyección de dependencias por constructor (Spring se encarga de proveerlo sin usar 'new')
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // 1. POST /productos (Crear producto)
    @PostMapping
    public Producto crear(@RequestBody Producto nuevoProducto) {
        return productoService.crear(nuevoProducto);
    }

    // 2. GET /productos (Listar todos)
    @GetMapping
    public ArrayList<Producto> listar() {
        return productoService.listar();
    }

    // 3. GET /productos/{codigo} (Buscar por código)
    @GetMapping("/{codigo}")
    public Producto buscarPorCodigo(@PathVariable int codigo) {
        return productoService.buscarPorCodigo(codigo);
    }

    // 4. PUT /productos/{codigo} (Actualizar producto)
    @PutMapping("/{codigo}")
    public Producto actualizar(@PathVariable int codigo, @RequestBody Producto productoActualizado) {
        return productoService.actualizar(codigo, productoActualizado);
    }

    // 5. DELETE /productos/{codigo} (Eliminar producto)
    @DeleteMapping("/{codigo}")
    public boolean eliminar(@PathVariable int codigo) {
        return productoService.eliminar(codigo);
    }
}