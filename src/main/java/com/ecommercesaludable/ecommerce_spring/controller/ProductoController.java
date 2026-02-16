package com.ecommercesaludable.ecommerce_spring.controller;

import com.ecommercesaludable.ecommerce_spring.model.Producto;
import com.ecommercesaludable.ecommerce_spring.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para gestionar los productos del catálogo
 * Reemplaza al antiguo ProductoServlet
 */
@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    /**
     * Muestra el catálogo de productos (GET)
     */
    @GetMapping
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.obtenerTodosActivos();
        model.addAttribute("productos", productos);
        return "catalog"; // catalog.jsp
    }

    /**
     * Busca productos por término (GET con parámetro)
     */
    @GetMapping("/buscar")
    public String buscarProductos(@RequestParam(required = false) String search, Model model) {
        List<Producto> productos;
        if (search != null && !search.isEmpty()) {
            productos = productoService.buscarPorNombre(search);
        } else {
            productos = productoService.obtenerTodosActivos();
        }
        model.addAttribute("productos", productos);
        model.addAttribute("searchQuery", search);
        return "catalog";
    }

    /**
     * Filtra productos por categoría (GET con parámetro)
     */
    @GetMapping("/categoria")
    public String filtrarPorCategoria(@RequestParam Long idCategoria, Model model) {
        List<Producto> productos;
        if (idCategoria == 0) {
            productos = productoService.obtenerTodosActivos();
        } else {
            productos = productoService.obtenerPorCategoria(idCategoria);
        }
        model.addAttribute("productos", productos);
        return "catalog";
    }

    /**
     * Muestra detalle de un producto
     */
    @GetMapping("/{id}")
    public String verProducto(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtenerPorId(id);
        model.addAttribute("producto", producto);
        return "detalle-producto";
    }
}
