package com.krakedev.productos.services;


import java.util.ArrayList;
import org.springframework.stereotype.Service;

import com.krakedev.clientes.productos.Producto;

@Service
public class ProductoService {

    // Lista en memoria para almacenar los productos
    private ArrayList<Producto> productos;

    // Constructor que inicializa la lista
    public ProductoService() {
        this.productos = new ArrayList<>();
    }

    // 1. Crear producto
    public Producto crear(Producto nuevoProducto) {
        if (nuevoProducto == null) {
            return null;
        }

        Producto productoExistente = buscarPorCodigo(nuevoProducto.getCodigo());
        
        if (productoExistente != null) {
            return null;
        }

        productos.add(nuevoProducto);
        return nuevoProducto;
    }

    // 2. Listar todos los productos
    public ArrayList<Producto> listar() {
        return this.productos;
    }

    // 3. Buscar por código
    public Producto buscarPorCodigo(int codigo) {
        for (Producto prod : productos) {
            if (prod.getCodigo() == codigo) {
                return prod;
            }
        }
        return null;
    }

    // 4. Actualizar producto
    public Producto actualizar(int codigo, Producto productoActualizado) {
        if (productoActualizado == null) {
            return null;
        }

        Producto productoExistente = buscarPorCodigo(codigo);

        if (productoExistente != null) {
            productoExistente.setNombre(productoActualizado.getNombre());
            productoExistente.setPrecio(productoActualizado.getPrecio());
            productoExistente.setStock(productoActualizado.getStock());
            return productoExistente;
        }

        return null;
    }

    // 5. Eliminar producto
    public boolean eliminar(int codigo) {
        Producto productoExistente = buscarPorCodigo(codigo);

        if (productoExistente != null) {
            productos.remove(productoExistente);
            return true;
        }

        return false;
    }
}