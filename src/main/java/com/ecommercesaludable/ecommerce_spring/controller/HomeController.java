package com.ecommercesaludable.ecommerce_spring.controller;

import com.ecommercesaludable.ecommerce_spring.model.Producto;
import com.ecommercesaludable.ecommerce_spring.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Controlador para la página principal
 */
@Controller
public class HomeController {

    @Autowired
    private ProductoService productoService;

    /**
     * Muestra la página principal con productos destacados
     */
    @GetMapping("/")
    public String home(Model model) {
        // Obtener productos para destacados (limitado a 4)
        List<Producto> productosDestacados = productoService.obtenerTodosActivos();
        if (productosDestacados.size() > 4) {
            productosDestacados = productosDestacados.subList(0, 4);
        }
        
        model.addAttribute("productosDestacados", productosDestacados);
        return "index"; // index.jsp
    }

    /**
     * Redirige a la página principal
     */
    @GetMapping("/index")
    public String index() {
        return "redirect:/";
    }
}
