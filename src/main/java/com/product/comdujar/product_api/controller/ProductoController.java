package com.product.comdujar.product_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.comdujar.product_api.entity.Producto;
import com.product.comdujar.product_api.service.ProductoServicio;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoServicio productoServicio;

    /**
     * Obtiene todos los productos
     * 
     * @return Lista de productos
     */
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoServicio.listarProductos();
        return new ResponseEntity<>(productos, HttpStatus.OK);
    }

    /**
     * Obtiene un producto por su ID
     * 
     * @param id ID del producto
     * @return Producto si existe, sino retorna 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProducto(@PathVariable Long id) {
        return productoServicio.buscarProductoPorId(id)
                .map(producto -> new ResponseEntity<>(producto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Crea un nuevo producto
     * 
     * @param producto Producto a crear
     * @return Producto creado
     */
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoServicio.crearProducto(producto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    /**
     * Actualiza un producto existente
     * 
     * @param id       ID del producto a actualizar
     * @param producto Datos parciales del producto a actualizar
     * @return Producto actualizado si existe, sino retorna 404
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id,
            @RequestBody Producto producto) {
        return productoServicio.buscarProductoPorId(id)
                .map(productoExistente -> {
                    if (producto.getNombre() != null) {
                        productoExistente.setNombre(producto.getNombre());
                    }
                    if (producto.getPrecio() != null) {
                        productoExistente.setPrecio(producto.getPrecio());
                    }
                    // Agregar más campos según sea necesario

                    Producto productoActualizado = productoServicio.crearProducto(productoExistente);
                    return new ResponseEntity<>(productoActualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Elimina un producto
     * 
     * @param id ID del producto a eliminar
     * @return 204 si se eliminó correctamente, 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        return productoServicio.buscarProductoPorId(id)
                .map(producto -> {
                    productoServicio.eliminarProducto(id);
                    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
