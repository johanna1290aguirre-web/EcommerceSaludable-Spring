package com.ecommercesaludable.ecommerce_spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommercesaludable.ecommerce_spring.model.Producto;
import com.ecommercesaludable.ecommerce_spring.repository.ProductoRepository;

/**
 * Capa de servicio para la lógica de negocio de productos
 */
@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    /**
     * Obtiene todos los productos activos
     */
    public List<Producto> obtenerTodosActivos() {
        return productoRepository.findByActivoTrueOrderByNombreAsc();
    }

    /**
     * Busca un producto por su ID
     */
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    /**
     * Busca productos por nombre
     */
    public List<Producto> buscarPorNombre(String termino) {
        return productoRepository.findByNombreContainingIgnoreCaseAndActivoTrue(termino);
    }

    /**
     * Obtiene productos por categoría
     */
    public List<Producto> obtenerPorCategoria(Long idCategoria) {
        return productoRepository.findByIdCategoriaAndActivoTrue(idCategoria.intValue());
    }

    /**
     * Guarda un nuevo producto
     */
    public Producto guardar(Producto producto) {
        producto.setActivo(true);
        return productoRepository.save(producto);
    }

    /**
     * Actualiza un producto existente
     */
    public Producto actualizar(Long id, Producto producto) {
        Producto existente = obtenerPorId(id);
        
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());
        existente.setIdCategoria(producto.getIdCategoria());
        
        return productoRepository.save(existente);
    }

    /**
     * Elimina lógicamente un producto (lo desactiva)
     */
    public void eliminar(Long id) {
        Producto producto = obtenerPorId(id);
        producto.setActivo(false);
        productoRepository.save(producto);
    }
}
