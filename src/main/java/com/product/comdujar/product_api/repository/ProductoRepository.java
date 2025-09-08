package com.product.comdujar.product_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product.comdujar.product_api.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Aquí puedes añadir métodos personalizados de consulta si los necesitas
    // Por ejemplo:
    // List<Producto> findByPrecioLessThan(Double precio);
    // Optional<Producto> findByNombre(String nombre);
}
