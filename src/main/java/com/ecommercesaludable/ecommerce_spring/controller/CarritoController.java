package com.ecommercesaludable.ecommerce_spring.controller;

import com.ecommercesaludable.ecommerce_spring.model.Producto;
import com.ecommercesaludable.ecommerce_spring.service.ProductoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador para gestionar el carrito de compras
 * Reemplaza al antiguo CarritoServlet
 */
@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private ProductoService productoService;

    /**
     * Muestra el contenido del carrito (GET)
     */
    @GetMapping
    public String verCarrito(HttpSession session, Model model) {
        Map<String, Object> carrito = (Map<String, Object>) session.getAttribute("carrito");
        
        if (carrito == null) {
            carrito = inicializarCarrito();
            session.setAttribute("carrito", carrito);
        }
        
        model.addAttribute("carrito", carrito);
        return "cart"; // cart.jsp
    }

    /**
     * Agrega un producto al carrito (POST)
     */
    @PostMapping("/agregar")
    public String agregarProducto(@RequestParam Long productoId, 
                                   @RequestParam(defaultValue = "1") Integer cantidad,
                                   HttpSession session) {
        
        Producto producto = productoService.obtenerPorId(productoId);
        
        Map<String, Object> carrito = (Map<String, Object>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = inicializarCarrito();
        }
        
        List<Map<String, Object>> items = (List<Map<String, Object>>) carrito.get("items");
        
        // Buscar si el producto ya está en el carrito
        boolean encontrado = false;
        for (Map<String, Object> item : items) {
            if (item.get("id").equals(productoId)) {
                int cantidadActual = (int) item.get("cantidad");
                item.put("cantidad", cantidadActual + cantidad);
                encontrado = true;
                break;
            }
        }
        
        // Si no está, agregarlo
        if (!encontrado) {
            Map<String, Object> nuevoItem = new HashMap<>();
            nuevoItem.put("id", producto.getId());
            nuevoItem.put("nombre", producto.getNombre());
            nuevoItem.put("precio", producto.getPrecio().doubleValue());
            nuevoItem.put("cantidad", cantidad);
            nuevoItem.put("descripcion", producto.getDescripcion());
            items.add(nuevoItem);
        }
        
        actualizarTotales(carrito);
        session.setAttribute("carrito", carrito);
        
        return "redirect:/carrito";
    }

    /**
     * Elimina un producto del carrito (POST)
     */
    @PostMapping("/eliminar")
    public String eliminarProducto(@RequestParam Long productoId, HttpSession session) {
        Map<String, Object> carrito = (Map<String, Object>) session.getAttribute("carrito");
        
        if (carrito != null) {
            List<Map<String, Object>> items = (List<Map<String, Object>>) carrito.get("items");
            items.removeIf(item -> item.get("id").equals(productoId));
            actualizarTotales(carrito);
            session.setAttribute("carrito", carrito);
        }
        
        return "redirect:/carrito";
    }

    /**
     * Aplica un cupón de descuento (POST)
     */
    @PostMapping("/cupon")
    public String aplicarCupon(@RequestParam String cupon, HttpSession session) {
        Map<String, Object> carrito = (Map<String, Object>) session.getAttribute("carrito");
        
        if (carrito != null && "SALUDABLE20".equals(cupon)) {
            int subtotal = (int) carrito.get("subtotal");
            int descuento = (int) (subtotal * 0.2);
            carrito.put("descuento", descuento);
            carrito.put("total", subtotal - descuento);
            session.setAttribute("carrito", carrito);
        }
        
        return "redirect:/carrito";
    }

    /**
     * Inicializa un carrito vacío
     */
    private Map<String, Object> inicializarCarrito() {
        Map<String, Object> carrito = new HashMap<>();
        carrito.put("items", new ArrayList<>());
        carrito.put("itemsCount", 0);
        carrito.put("subtotal", 0);
        carrito.put("total", 0);
        carrito.put("descuento", 0);
        carrito.put("shipping", 0);
        return carrito;
    }

    /**
     * Actualiza los totales del carrito
     */
    private void actualizarTotales(Map<String, Object> carrito) {
        List<Map<String, Object>> items = (List<Map<String, Object>>) carrito.get("items");
        int subtotal = 0;
        int itemsCount = 0;
        
        for (Map<String, Object> item : items) {
            double precio = (double) item.get("precio");
            int cantidad = (int) item.get("cantidad");
            subtotal += precio * cantidad;
            itemsCount += cantidad;
        }
        
        int descuento = (int) carrito.get("descuento");
        
        carrito.put("subtotal", subtotal);
        carrito.put("itemsCount", itemsCount);
        carrito.put("total", subtotal - descuento);
    }
}
