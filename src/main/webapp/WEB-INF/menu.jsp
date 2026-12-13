
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>
<%@ page import="com.tap.model.Menu" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    private String getImageUrl(String path, String contextPath) {
        if (path == null || path.trim().isEmpty()) {
            return "";
        }

        if (path.startsWith("http://") || path.startsWith("https://")) {
            return escapeHtml(path);
        }

        if (path.startsWith("/")) {
            if (path.startsWith(contextPath + "/")) {
                return escapeHtml(path);
            }
            return escapeHtml(contextPath + path);
        }

        return escapeHtml(contextPath + "/" + path);
    }
%>

<%
    Restaurant restaurant =
        (Restaurant) request.getAttribute("restaurant");

    List<Menu> menus =
        (List<Menu>) request.getAttribute("menus");

    if (restaurant == null || menus == null) {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
    }

    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title><%= escapeHtml(restaurant.getName()) %> Menu | Foodies</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
          rel="stylesheet">

    <link rel="stylesheet" href="<%= contextPath %>/css/menu.css">
</head>

<body>

<header class="site-header">

    <a href="<%= contextPath %>/index.html" class="brand">
        <span class="brand-mark">🍴</span>
        Foodies
    </a>

    <nav class="main-nav">
        <a href="<%= contextPath %>/index.html">Home</a>
        <a href="<%= contextPath %>/restaurants.html">Restaurants</a>
        <a href="<%= contextPath %>/my-orders">Orders</a>
        <a href="<%= contextPath %>/account.jsp">Account</a>
    </nav>

    <a href="<%= contextPath %>/cart.jsp" class="cart-link">
        🛒 Cart <span id="cartCount">0</span>
    </a>

</header>

<main class="page-container">

    <!-- Restaurant Details -->

    <section class="restaurant-banner">

        <div class="restaurant-photo">

            <img src="<%= getImageUrl(restaurant.getImagePath(), contextPath) %>"
                 alt="<%= escapeHtml(restaurant.getName()) %>">

        </div>

        <div class="restaurant-details">

            <p class="eyebrow">WELCOME TO FOODIES</p>

            <h1><%= escapeHtml(restaurant.getName()) %></h1>

            <p class="restaurant-category">
                <%= escapeHtml(restaurant.getCuisineType()) %>
            </p>

            <div class="restaurant-meta">

                <span>
                    ⭐ <%= restaurant.getRating() %> Rating
                </span>

                <span>
                    ◷ <%= restaurant.getDeliveryTime() %> min
                </span>

                <span>
                    ₹₹ Moderate
                </span>

            </div>

            <p class="restaurant-description">
                Explore delicious food prepared fresh for you.
                Order your favourites from Foodies!
            </p>

        </div>

    </section>


    <!-- Menu Heading -->

    <section class="menu-heading">

        <div>
            <p class="eyebrow">MADE FRESH FOR YOU</p>

            <h2>Explore Our Menu</h2>

            <p>Choose your favourite food and add it to your cart.</p>
        </div>

    </section>


    <!-- Dynamic Menu Items -->

    <section class="menu-grid" id="menuGrid">

        <% if (menus.isEmpty()) { %>

            <p>No menu items are currently available.</p>

        <% } else { %>

            <% for (Menu menu : menus) { %>

                <% if (menu.isAvailable()) { %>

                    <article class="food-card">

                        <img src="<%= getImageUrl(menu.getImagePath(), contextPath) %>"
                             alt="<%= escapeHtml(menu.getItemName()) %>">

                        <div class="food-info">

                            <h3>
                                <%= escapeHtml(menu.getItemName()) %>
                            </h3>

                            <p>
                                <%= escapeHtml(menu.getDescription()) %>
                            </p>

                            <div class="food-bottom">

                                <strong>
                                    ₹<%= String.format("%.0f", menu.getPrice()) %>
                                </strong>

                                <button class="add-btn"
        data-id="<%= menu.getM_id() %>"
        data-name="<%= escapeHtml(menu.getItemName()) %>"
        data-price="<%= menu.getPrice() %>"
		data-restaurant-id="<%= restaurant.getR_id() %>"
        data-image="<%= getImageUrl(menu.getImagePath(), contextPath) %>">
    Add +
</button>

                            </div>

                        </div>

                    </article>

                <% } %>

            <% } %>

        <% } %>

    </section>

</main>


<footer class="site-footer">

    <a href="<%= contextPath %>/index.html" class="brand">
        <span class="brand-mark">🍴</span>
        Foodies
    </a>

    <p>Good food. Good mood. Delivered with love.</p>

    <span>© 2026 Foodies. All rights reserved.</span>

</footer>


<script src="<%= contextPath %>/js/menu.js"></script>

</body>
</html>
