<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Your Cart | Foodies</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
          rel="stylesheet">

    <link rel="stylesheet" href="css/cart.css">
</head>

<body>

<header class="site-header">

    <a href="index.html" class="brand">
        <span class="brand-mark">ð´</span>
        Foodies
    </a>

    <nav class="main-nav">
        <a href="index.html">Home</a>
        <a href="restaurants.html">Restaurants</a>
        <a href="my-orders">Orders</a>
        <a href="account.jsp">Account</a>
    </nav>

    <a href="cart.jsp" class="cart-link">
        ð Cart <span id="headerCartCount">0</span>
    </a>

</header>


<main class="page-container">

    <section class="page-heading">
        <p class="eyebrow">ALMOST THERE!</p>
        <h1>Your Cart</h1>
        <p>Review your items before placing your order.</p>
    </section>


    <div class="cart-layout">

        <!-- Cart Items -->

        <section class="cart-section">

            <div class="cart-title">
                <h2>Cart Items</h2>
                <span id="itemCount">0 items</span>
            </div>

            <div id="cartItems">

                <!-- Items will be added using JavaScript -->

            </div>

            <div id="emptyCart" class="empty-cart" style="display:none;">

                <div class="empty-icon">ð</div>

                <h2>Your cart is empty</h2>

                <p>Looks like you haven't added anything yet.</p>

                <a href="restaurants.html" class="primary-btn">
                    Explore Restaurants
                </a>

            </div>

            <a href="restaurants.html" class="continue-link">
                â Continue Shopping
            </a>

        </section>


        <!-- Order Summary -->

        <aside class="summary-card">

            <h2>Order Summary</h2>

            <div class="summary-row">
                <span>Item Subtotal</span>
                <strong id="subtotal">â¹0</strong>
            </div>

            <div class="summary-row">
                <span>Delivery Fee</span>
                <strong id="deliveryFee">â¹0</strong>
            </div>

            <div class="summary-row">
                <span>Taxes</span>
                <strong id="taxes">â¹0</strong>
            </div>

            <div class="summary-divider"></div>

            <div class="summary-row total-row">
                <span>Total Amount</span>
                <strong id="total">â¹0</strong>
            </div>

            <button id="checkoutBtn" class="checkout-btn">
                Proceed to Checkout â
            </button>

            <p class="secure-note">
                ð Your order details are safe with Foodies.
            </p>

        </aside>

    </div>

</main>


<footer class="site-footer">

    <a href="index.html" class="brand">
        <span class="brand-mark">ð´</span>
        Foodies
    </a>

    <p>Good food. Good mood. Delivered with love.</p>

    <span>Â© 2026 Foodies. All rights reserved.</span>

</footer>


<script src="js/cart.js"></script>

</body>
</html>
