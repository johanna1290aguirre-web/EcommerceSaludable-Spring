package com.ecommercesaludable.ecommerce_spring.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommercesaludable.ecommerce_spring.model.Producto;

/**
 * Repositorio para operaciones CRUD de productos
 * Spring Data JPA implementa automáticamente los métodos básicos
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Busca productos activos
     */
    List<Producto> findByActivoTrue();

    /**
     * Busca productos activos ordenados por nombre
     */
    List<Producto> findByActivoTrueOrderByNombreAsc();

    /**
     * Busca productos por nombre (búsqueda parcial, sin importar mayúsculas)
     */
    List<Producto> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    /**
     * Busca productos por categoría
     */
    List<Producto> findByIdCategoriaAndActivoTrue(Integer idCategoria);

    /**
     * Busca productos con precio mayor a un valor
     */
    @Query("SELECT p FROM Producto p WHERE p.precio > :precioMin AND p.activo = true")
    List<Producto> findProductosConPrecioSuperior(@Param("precioMin") BigDecimal precioMin);
}
