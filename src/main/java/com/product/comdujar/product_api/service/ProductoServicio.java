package com.product.comdujar.product_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.comdujar.product_api.entity.Producto;
import com.product.comdujar.product_api.repository.ProductoRepository;

@Service
public class ProductoServicio {
    
    @Autowired
    private ProductoRepository productoRepository;

    /**
     * Obtiene todos los productos
     * @return Lista de productos
     */
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    /**
     * Busca un producto por su ID
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    public Optional<Producto> buscarProductoPorId(Long id) {
        return productoRepository.findById(id);
    }

    /**
     * Crea o actualiza un producto
     * @param producto Producto a crear o actualizar
     * @return Producto creado o actualizado
     */
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Elimina un producto por su ID
     * @param id ID del producto a eliminar
     */
    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }
}
