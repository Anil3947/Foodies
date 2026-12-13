
<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.tap.model.OrderTable" %>
<%@ page import="com.tap.model.OrderItem" %>
<%@ page import="com.tap.model.Menu" %>
<%@ page import="com.tap.model.Restaurant" %>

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
    OrderTable order = (OrderTable) request.getAttribute("order");
    List<OrderItem> orderItems =
            (List<OrderItem>) request.getAttribute("orderItems");
    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
    Restaurant restaurant =
            (Restaurant) request.getAttribute("restaurant");

    if (order == null || orderItems == null ||
        menus == null || restaurant == null) {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
    }

    double itemSubtotal = 0;

    for (OrderItem item : orderItems) {
        itemSubtotal += item.getItemTotal();
    }

    double deliveryFee = 30;
    double tax = order.getTotalAmount() - itemSubtotal - deliveryFee;

    if (tax < 0) {
        tax = 0;
    }

    String paymentMethod = order.getPaymentMethod();

    if ("COD".equalsIgnoreCase(paymentMethod)) {
        paymentMethod = "Cash on Delivery";
    }

    String customerName = order.getCustomerName();
    String phone = order.getPhone();
    String address = order.getDeliveryAddress();
    String city = order.getCity();
    String state = order.getState();
    String pincode = order.getPincode();
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Order Confirmed | Foodies</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
          rel="stylesheet">

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/order-success.css">
</head>

<body>

<header class="site-header">

    <a href="<%= request.getContextPath() %>/index.html" class="brand">
        <span class="brand-mark">🍴</span>
        Foodies
    </a>

    <nav class="main-nav">
        <a href="<%= request.getContextPath() %>/index.html">Home</a>

        <a href="<%= request.getContextPath() %>/restaurants.html">
            Restaurants
        </a>

        <a href="<%= request.getContextPath() %>/my-orders">Orders</a>

        <a href="<%= request.getContextPath() %>/account.jsp">Account</a>
    </nav>

    <a href="<%= request.getContextPath() %>/cart.jsp"
       class="cart-link">🛒 Cart</a>

</header>


<main class="page-container">

    <!-- Success Message -->

    <section class="success-card">

        <div class="success-icon">✓</div>

        <p class="eyebrow">ORDER CONFIRMED</p>

        <h1>Your Order Has Been Placed!</h1>

        <p class="success-message">
            Thank you for choosing Foodies.
            Your delicious food is being prepared.
        </p>

        <div class="order-number">

            <span>Order ID</span>

            <strong id="orderId">
                FD<%= order.getOrderId() %>
            </strong>

        </div>

    </section>


    <!-- Delivery Information -->

    <section class="delivery-card">

        <div class="delivery-heading">

            <div>
                <p class="eyebrow">DELIVERY UPDATE</p>
                <h2>Estimated Delivery</h2>
            </div>

            <span class="delivery-time">30–40 min</span>

        </div>

        <div class="progress-track">

            <div class="progress-step active">

                <div class="step-icon">✓</div>

                <strong>Order Placed</strong>

                <small>Confirmed</small>

            </div>

            <div class="progress-line"></div>

            <div class="progress-step">

                <div class="step-icon">🍳</div>

                <strong>Preparing</strong>

                <small>Coming soon</small>

            </div>

            <div class="progress-line"></div>

            <div class="progress-step">

                <div class="step-icon">🛵</div>

                <strong>On the Way</strong>

                <small>Coming soon</small>

            </div>

            <div class="progress-line"></div>

            <div class="progress-step">

                <div class="step-icon">🏠</div>

                <strong>Delivered</strong>

                <small>Coming soon</small>

            </div>

        </div>

    </section>


    <!-- Order Details -->

    <div class="details-layout">

        <section class="details-card">

            <h2>Order Details</h2>

            <div class="restaurant-name">

                <span>🍕</span>

                <strong>
                    <%= escapeHtml(restaurant.getName()) %>
                </strong>

            </div>

            <%
                for (int i = 0; i < orderItems.size(); i++) {

                    OrderItem item = orderItems.get(i);
                    Menu menu = menus.get(i);
            %>

                <div class="order-item">

                    <div>

                        <strong>
                            <%= escapeHtml(menu.getItemName()) %>
                        </strong>

                        <small>
                            Quantity: <%= item.getQuantity() %>
                        </small>

                    </div>

                    <span>
                        ₹<%= String.format("%.2f", item.getItemTotal()) %>
                    </span>

                </div>

            <%
                }
            %>

            <div class="summary-divider"></div>

            <div class="price-row">

                <span>Item Total</span>

                <span>
                    ₹<%= String.format("%.2f", itemSubtotal) %>
                </span>

            </div>

            <div class="price-row">

                <span>Delivery Fee</span>

                <span>
                    ₹<%= String.format("%.2f", deliveryFee) %>
                </span>

            </div>

            <div class="price-row">

                <span>Taxes</span>

                <span>
                    ₹<%= String.format("%.2f", tax) %>
                </span>

            </div>

            <div class="summary-divider"></div>

            <div class="total-row">

                <strong>Total Paid / Payable</strong>

                <strong>
                    ₹<%= String.format("%.2f", order.getTotalAmount()) %>
                </strong>

            </div>

            <p class="payment-info">
                Payment Method:
                <%= escapeHtml(paymentMethod) %>
            </p>

        </section>


        <!-- Delivery Address -->

        <section class="details-card address-card">

            <h2>Delivery Address</h2>

            <div class="address-icon">📍</div>

            <strong>
                <%= escapeHtml(customerName) %>
            </strong>

            <p>
                <%= escapeHtml(address) %><br>

                <%= escapeHtml(city) %>,
                <%= escapeHtml(state) %> -
                <%= escapeHtml(pincode) %>
            </p>

            <p class="phone-number">
                ☎ <%= escapeHtml(phone) %>
            </p>

        </section>

    </div>


    <!-- Action Buttons -->

    <section class="action-section">

        <a href="<%= request.getContextPath() %>/restaurants.html"
           class="primary-btn">
            Continue Shopping
        </a>

        <a href="<%= request.getContextPath() %>/my-orders"
           class="secondary-btn">
            View My Orders
        </a>

    </section>

</main>


<footer class="site-footer">

    <a href="<%= request.getContextPath() %>/index.html"
       class="brand">

        <span class="brand-mark">🍴</span>
        Foodies

    </a>

    <p>Good food. Good mood. Delivered with love.</p>

    <span>© 2026 Foodies. All rights reserved.</span>

</footer>


<script>
    // Clear the cart only after successful order confirmation.
    localStorage.removeItem("foodiesCart");
</script>

</body>
</html>
