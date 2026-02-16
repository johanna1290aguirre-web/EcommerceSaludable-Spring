<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.ecommercesaludable.ecommerce_spring.model.Producto" %>
<%
    // Obtener productos del Servlet (Spring los pasa automáticamente)
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    
    // Si no hay productos, mostrar mensaje
    if(productos == null) {
        productos = new ArrayList<>();
    }
    
    // Parámetros para filtros
    String searchQuery = request.getParameter("search");
    String categoriaFilter = request.getParameter("categoria");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Catálogo Completo - Ecommerce Saludable</title>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <link rel="stylesheet" href="../css/style.css">
    <style>
        /* Estilos específicos del catálogo */
        .catalog-hero {
            background: linear-gradient(135deg, #27ae60 0%, #2ecc71 100%);
            color: white;
            padding: 3rem 2rem;
            text-align: center;
            margin-bottom: 2rem;
            border-radius: 0 0 20px 20px;
        }
        
        .catalog-hero h2 {
            font-size: 2.5rem;
            margin-bottom: 1rem;
        }
        
        .catalog-filters {
            max-width: 1200px;
            margin: 0 auto 2rem;
            padding: 0 2rem;
        }
        
        .filters-container {
            background: linear-gradient(145deg, #1A1A1A 0%, #2D2D2D 100%);
            padding: 1.5rem;
            border-radius: 15px;
            display: flex;
            gap: 1rem;
            align-items: center;
            flex-wrap: wrap;
        }
        
        .filter-group {
            flex: 1;
            min-width: 200px;
        }
        
        .filter-group label {
            display: block;
            margin-bottom: 0.5rem;
            color: #FFD700;
        }
        
        .filter-group select {
            width: 100%;
            padding: 0.8rem;
            background: #333;
            border: 1px solid #555;
            border-radius: 5px;
            color: white;
        }
        
        .filter-btn {
            background: #E02B59;
            color: white;
            border: none;
            padding: 0.8rem 2rem;
            border-radius: 50px;
            cursor: pointer;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        
        .filter-btn:hover {
            background: #C01A4A;
            transform: translateY(-2px);
        }
        
        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            gap: 2rem;
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 2rem 3rem;
        }
        
        .producto {
            background: linear-gradient(145deg, #1A1A1A 0%, #2D2D2D 100%);
            border-radius: 15px;
            padding: 1.5rem;
            text-align: center;
            transition: transform 0.3s ease;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.6);
        }
        
        .producto:hover {
            transform: translateY(-10px);
        }
        
        .product-icon {
            width: 80px;
            height: 80px;
            background: linear-gradient(135deg, #27ae60 0%, #2ecc71 100%);
            border-radius: 50%;
            margin: 0 auto 1rem;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 2rem;
            color: white;
        }
        
        .producto h3 {
            color: #FFFFFF;
            margin-bottom: 0.5rem;
            font-size: 1.2rem;
        }
        
        .producto .description {
            color: #CCCCCC;
            font-size: 0.9rem;
            margin-bottom: 1rem;
        }
        
        .producto .price {
            color: #FFD700;
            font-size: 1.3rem;
            font-weight: 700;
            margin-bottom: 1rem;
        }
        
        .producto .shipping {
            color: #27ae60;
            font-size: 0.9rem;
            margin-bottom: 1rem;
        }
        
        .producto button {
            background: #E02B59;
            color: white;
            border: none;
            padding: 0.8rem 1.5rem;
            border-radius: 50px;
            cursor: pointer;
            font-weight: 600;
            transition: all 0.3s ease;
            width: 100%;
        }
        
        .producto button:hover {
            background: #C01A4A;
        }
        
        .no-products {
            grid-column: 1 / -1;
            text-align: center;
            padding: 3rem;
            background: linear-gradient(145deg, #1A1A1A 0%, #2D2D2D 100%);
            border-radius: 15px;
            color: #CCCCCC;
        }
    </style>
</head>
<body>
    <header>
        <div class="header-content">
            <h1><i class="fas fa-heartbeat"></i> ECOMMERCE SALUDABLE</h1>
            
            <!-- FORMULARIO CON MÉTODO GET -->
            <form action="productos" method="get" class="search-bar">
                <input type="text" name="search" placeholder="Buscar productos saludables..." 
                       value="<%= searchQuery != null ? searchQuery : "" %>">
                <button type="submit" class="search-btn">
                    <i class="fas fa-search"></i>
                </button>
            </form>

            <nav>
                <a href="index"><i class="fas fa-home"></i> Inicio</a>
                <a href="productos" class="active"><i class="fas fa-store"></i> Catálogo</a>
                <a href="#"><i class="fas fa-spa"></i> Bienestar</a>
                <a href="#"><i class="fas fa-seedling"></i> Orgánico</a>
            </nav>

            <div class="header-actions">
                <a href="login" class="login-btn">
                    <i class="fas fa-user"></i> Ingresar
                </a>
                
                <div class="cart-icon">
                    <a href="carrito" style="color: inherit; text-decoration: none;">
                        <i class="fas fa-shopping-cart"></i>
                        <span class="cart-count">0</span>
                    </a>
                </div>
            </div>
        </div>
    </header>

    <main>
        <section class="catalog-hero">
            <div class="catalog-hero-content">
                <h2><i class="fas fa-store"></i> Catálogo de Productos</h2>
                <p>Descubre nuestra selección de productos saludables</p>
            </div>
        </section>

        <section class="catalog-filters">
            <div class="filters-container">
                <!-- FORMULARIO FILTROS CON MÉTODO GET -->
                <form action="productos" method="get" style="display: contents;">
                    <div class="filter-group">
                        <label for="categoria"><i class="fas fa-filter"></i> Categoría:</label>
                        <select id="categoria" name="idCategoria">
                            <option value="0">Todos los productos</option>
                            <option value="1">Orgánicos</option>
                            <option value="2">Sin Gluten</option>
                            <option value="3">Veganos</option>
                            <option value="4">Suplementos</option>
                        </select>
                    </div>

                    <button type="submit" class="filter-btn">
                        <i class="fas fa-sliders-h"></i> Aplicar Filtros
                    </button>
                </form>
            </div>
        </section>

        <section class="catalog-products">
            <div class="products-grid">
                <% if(productos.isEmpty()) { %>
                    <div class="no-products">
                        <i class="fas fa-box-open" style="font-size: 3rem; color: #E02B59; margin-bottom: 1rem;"></i>
                        <h3>No hay productos disponibles</h3>
                        <p>Pronto tendremos nuevos productos saludables para ti</p>
                    </div>
                <% } else { %>
                    <% for(Producto producto : productos) { %>
                        <div class="producto">
                            <div class="product-icon">
                                <i class="fas fa-seedling"></i>
                            </div>
                            <h3><%= producto.getNombre() %></h3>
                            <p class="description"><%= producto.getDescripcion() %></p>
                            <p class="price">$<%= String.format("%,.2f", producto.getPrecio()) %> COP</p>
                            <p class="shipping"><i class="fas fa-truck"></i> Envío gratis</p>
                            <form action="carrito/agregar" method="post">
                                <input type="hidden" name="productoId" value="<%= producto.getId() %>">
                                <input type="hidden" name="cantidad" value="1">
                                <button type="submit">
                                    <i class="fas fa-cart-plus"></i> Agregar al Carrito
                                </button>
                            </form>
                        </div>
                    <% } %>
                <% } %>
            </div>
        </section>
    </main>

    <footer>
        <div class="footer-content">
            <p>&copy; 2025 Ecommerce Saludable. Todos los derechos reservados.</p>
            <div class="social-icons">
                <a href="#"><i class="fab fa-facebook"></i></a>
                <a href="#"><i class="fab fa-instagram"></i></a>
                <a href="#"><i class="fab fa-whatsapp"></i></a>
                <a href="#"><i class="fab fa-tiktok"></i></a>
            </div>
        </div>
    </footer>
</body>
</html>