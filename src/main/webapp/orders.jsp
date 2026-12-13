
<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.tap.model.OrderTable" %>
<%@ page import="com.tap.model.OrderItem" %>
<%@ page import="com.tap.model.Menu" %>
<%@ page import="com.tap.model.Restaurant" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect("login.html");
        return;
    }

    if (request.getAttribute("orders") == null) {
        response.sendRedirect("my-orders");
        return;
    }
%>

<%!
    private String escapeHtml(String value) {
        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    List<OrderTable> orders =
        (List<OrderTable>) request.getAttribute("orders");

    List<List<OrderItem>> allOrderItems =
        (List<List<OrderItem>>) request.getAttribute("allOrderItems");

    List<List<Menu>> allMenus =
        (List<List<Menu>>) request.getAttribute("allMenus");

    List<Restaurant> restaurants =
        (List<Restaurant>) request.getAttribute("restaurants");

    SimpleDateFormat dateFormat =
        new SimpleDateFormat("dd MMMM yyyy");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Orders | Foodies</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
          rel="stylesheet">

    <link rel="stylesheet" href="css/orders.css">
</head>

<body>

<header class="site-header">

    <a href="index.html" class="brand">
        <span class="brand-mark">🍴</span>
        Foodies
    </a>

    <nav class="main-nav">
        <a href="index.html">Home</a>
        <a href="restaurants.html">Restaurants</a>
        <a href="my-orders" class="active">Orders</a>
        <a href="account.jsp">Account</a>
    </nav>

    <a href="cart.jsp" class="cart-link">🛒 Cart</a>

</header>

<main class="page-container">

    <!-- Page Heading -->

    <section class="page-heading">

        <div>
            <p class="eyebrow">YOUR FOOD JOURNEY</p>

            <h1>My Orders</h1>

            <p>Track your orders and revisit your favourite meals.</p>
        </div>

    </section>


    <!-- Order Filters -->

    <section class="order-filters">

        <button class="filter-btn active" data-filter="all">
            All Orders
        </button>

        <button class="filter-btn" data-filter="active">
            Active
        </button>

        <button class="filter-btn" data-filter="delivered">
            Delivered
        </button>

        <button class="filter-btn" data-filter="cancelled">
            Cancelled
        </button>

    </section>


    <!-- Orders List -->

    <section class="orders-list" id="ordersList">

        <%
            for (int i = 0; i < orders.size(); i++) {

                OrderTable order = orders.get(i);

                List<OrderItem> items = allOrderItems.get(i);
                List<Menu> menus = allMenus.get(i);

                Restaurant restaurant = restaurants.get(i);

                String status = order.getStatus() == null
                        ? "Pending"
                        : order.getStatus().trim();

                String normalizedStatus = status.toLowerCase();

                boolean cancelled = normalizedStatus.contains("cancel");
                boolean delivered = normalizedStatus.contains("deliver");

                String filterStatus = cancelled
                        ? "cancelled"
                        : delivered ? "delivered" : "active";

                String statusClass = cancelled
                        ? "cancelled-status"
                        : delivered ? "delivered-status" : "active-status";

                String orderDate = order.getOrderDate() == null
                        ? "Date unavailable"
                        : dateFormat.format(order.getOrderDate());
        %>

        <article class="order-card" data-status="<%= filterStatus %>">

            <div class="order-top">

                <div>
                    <span class="order-label">ORDER ID</span>
                    <h3><%= order.getOrderId() %></h3>
                </div>

                <span class="status <%= statusClass %>">
                    <%= escapeHtml(status) %>
                </span>

            </div>

            <div class="order-content">

                <img
                    src="<%= request.getContextPath() %>/<%= restaurant != null ? escapeHtml(restaurant.getImagePath()) : "" %>"
                    alt="<%= restaurant != null ? escapeHtml(restaurant.getName()) : "Restaurant" %>">

                <div class="order-info">

                    <h2>
                        <%= restaurant != null
                            ? escapeHtml(restaurant.getName())
                            : "Restaurant unavailable" %>
                    </h2>

                    <% for (int j = 0; j < items.size(); j++) {

                        OrderItem item = items.get(j);
                        Menu menu = menus.get(j);
                    %>

                    <p>
                        <%= menu != null
                            ? escapeHtml(menu.getItemName())
                            : "Food item unavailable" %>
                        &times; <%= item.getQuantity() %>
                    </p>

                    <% } %>

                    <span class="order-date">
                        <%= orderDate %>
                    </span>

                </div>

                <div class="order-price">

                    <span>Total Amount</span>

                    <strong>
                        &#8377;<%= String.format("%.2f", order.getTotalAmount()) %>
                    </strong>

                </div>

            </div>

            <div class="order-bottom">

                <p>
                    <%= cancelled
                        ? "This order was cancelled."
                        : delivered
                            ? "Your order was delivered successfully."
                            : "Your order is being processed." %>
                </p>

                <a href="restaurants.html" class="details-btn">
                    Order Again
                </a>

            </div>

        </article>

        <% } %>

    </section>


    <!-- Empty Orders Message -->

    <div class="empty-orders"
         id="emptyOrders"
         style="display:<%= orders.isEmpty() ? "block" : "none" %>;">

        <div class="empty-icon">🍽️</div>

        <h2>No Orders Found</h2>

        <p>You don't have any orders in this category.</p>

        <a href="restaurants.html" class="shop-btn">
            Explore Restaurants
        </a>

    </div>

</main>


<footer class="site-footer">

    <a href="index.html" class="brand">
        <span class="brand-mark">🍴</span>
        Foodies
    </a>

    <p>Good food. Good mood. Delivered with love.</p>

    <span>&copy; 2026 Foodies. All rights reserved.</span>

</footer>


<script src="js/orders.js"></script>

</body>
</html>
