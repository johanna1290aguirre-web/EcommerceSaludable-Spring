package com.ecommercesaludable.ecommerce_spring.controller;

import com.ecommercesaludable.ecommerce_spring.model.Usuario;
import com.ecommercesaludable.ecommerce_spring.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para gestionar autenticación de usuarios
 * Reemplaza al antiguo LoginServlet
 */
@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Muestra el formulario de login (GET)
     */
    @GetMapping("/login")
    public String mostrarLogin(HttpSession session) {
        // Si ya está logueado, redirigir al catálogo
        Boolean isLoggedIn = (Boolean) session.getAttribute("isLoggedIn");
        if (isLoggedIn != null && isLoggedIn) {
            return "redirect:/productos";
        }
        return "login"; // login.jsp
    }

    /**
     * Procesa el formulario de login (POST)
     */
    @PostMapping("/login")
    public String procesarLogin(@RequestParam String email,
                                 @RequestParam String password,
                                 @RequestParam(required = false) String remember,
                                 HttpSession session,
                                 Model model) {
        
        Usuario usuario = usuarioService.validarUsuario(email, password);
        
        if (usuario != null) {
            // Login exitoso
            session.setAttribute("isLoggedIn", true);
            session.setAttribute("usuario", usuario);
            session.setAttribute("usuarioNombre", usuario.getNombre());
            
            return "redirect:/productos";
        } else {
            // Login fallido
            model.addAttribute("error", "Correo o contraseña incorrectos");
            return "login";
        }
    }

    /**
     * Procesa el registro de nuevo usuario (POST)
     */
    @PostMapping("/registro")
    public String procesarRegistro(@RequestParam String fullname,
                                    @RequestParam String email,
                                    @RequestParam String password,
                                    @RequestParam String confirmPassword,
                                    Model model) {
        
        // Validar que las contraseñas coincidan
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Las contraseñas no coinciden");
            return "login";
        }
        
        // Crear nuevo usuario
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(fullname);
        nuevoUsuario.setEmail(email);
        nuevoUsuario.setPassword(password); // En producción, encriptar
        
        Usuario usuarioCreado = usuarioService.registrarUsuario(nuevoUsuario);
        
        if (usuarioCreado != null) {
            model.addAttribute("success", "Cuenta creada exitosamente. Por favor inicia sesión.");
        } else {
            model.addAttribute("error", "El correo ya está registrado");
        }
        
        return "login";
    }

    /**
     * Cierra la sesión del usuario
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
