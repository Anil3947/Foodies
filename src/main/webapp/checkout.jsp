
<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8"%>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    // Get saved customer details from the session
    String customerName = (String) session.getAttribute("userName");
    String phone = (String) session.getAttribute("userPhone");
    String address = (String) session.getAttribute("userAddress");
    String city = (String) session.getAttribute("userCity");
    String state = (String) session.getAttribute("userState");
    String pincode = (String) session.getAttribute("userPincode");

    String checkoutError = (String) request.getAttribute("checkoutError");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Checkout | Foodies</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

    <link
        href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
        rel="stylesheet">

    <link rel="stylesheet" href="css/checkout.css">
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
            <a href="cart.jsp">Cart</a>
            <a href="my-orders">Orders</a>
        </nav>

        <span class="secure-label">🔒 Secure Checkout</span>

    </header>


    <main class="page-container">

        <div class="page-heading">
            <p class="eyebrow">ALMOST THERE!</p>
            <h1>Complete Your Order</h1>
            <p>Enter your delivery details and confirm your order.</p>
        </div>


        <div class="checkout-layout">

            <!-- Delivery Details -->
            <section class="checkout-form">

                <div class="form-card">

                    <h2>Delivery Address</h2>

                    <% if (checkoutError != null) { %>

                        <p class="error-message">
                            <%= checkoutError %>
                        </p>

                    <% } %>


                    <form id="checkoutForm" action="checkout" method="post">

                        <label for="customerName">Full Name</label>

                        <input
                            type="text"
                            id="customerName"
                            name="customerName"
                            placeholder="Enter your full name"
                            value="<%= customerName != null ? customerName : "" %>"
                            maxlength="100"
                            required>


                        <label for="phone">Phone Number</label>

                        <input
                            type="tel"
                            id="phone"
                            name="phone"
                            placeholder="Enter 10-digit phone number"
                            value="<%= phone != null ? phone : "" %>"
                            pattern="[0-9]{10}"
                            maxlength="10"
                            required>


                        <label for="address">Delivery Address</label>

                        <textarea
                            id="address"
                            name="address"
                            placeholder="House number, street, area"
                            maxlength="255"
                            required><%= address != null ? address : "" %></textarea>


                        <label for="city">City</label>

                        <input
                            type="text"
                            id="city"
                            name="city"
                            placeholder="Enter your city"
                            value="<%= city != null ? city : "" %>"
                            maxlength="100"
                            required>


                        <label for="state">State</label>

                        <input
                            type="text"
                            id="state"
                            name="state"
                            placeholder="Enter your state"
                            value="<%= state != null ? state : "" %>"
                            maxlength="100"
                            required>


                        <label for="pincode">PIN Code</label>

                        <input
                            type="text"
                            id="pincode"
                            name="pincode"
                            placeholder="Enter 6-digit PIN code"
                            value="<%= pincode != null ? pincode : "" %>"
                            pattern="[0-9]{6}"
                            maxlength="6"
                            required>


                        <div class="form-divider"></div>

                        <h2>Payment Method</h2>


                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="COD"
                                checked>

                            <span>
                                <strong>Cash on Delivery</strong>
                                <small>Pay when your food arrives</small>
                            </span>

                        </label>


                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="UPI">

                            <span>
                                <strong>UPI</strong>
                                <small>Pay using your UPI app</small>
                            </span>

                        </label>


                        <button type="submit" class="place-order-btn">
                            Place Order
                        </button>

                    </form>

                </div>

            </section>


            <!-- Order Summary -->
            <aside class="summary-card">

                <h2>Order Summary</h2>

                <div id="checkoutItems">
                    <!-- Cart items will be displayed here using JavaScript -->
                </div>

                <div class="summary-divider"></div>

                <div class="price-row">
                    <span>Item Total</span>
                    <span id="itemTotal">₹0</span>
                </div>

                <div class="price-row">
                    <span>Delivery Fee</span>
                    <span id="deliveryFee">₹30</span>
                </div>

                <div class="price-row">
                    <span>Taxes</span>
                    <span id="taxAmount">₹0</span>
                </div>

                <div class="summary-divider"></div>

                <div class="total-row">
                    <strong>Grand Total</strong>
                    <strong id="grandTotal">₹0</strong>
                </div>

                <p class="summary-note">
                    Thank you for choosing Foodies!
                    Your delicious food is just a few steps away.
                </p>

            </aside>

        </div>

    </main>


    <footer class="site-footer">

        <a href="index.html" class="brand">
            <span class="brand-mark">🍴</span>
            Foodies
        </a>

        <p>Good food. Good mood. Delivered with love.</p>

        <span>© 2026 Foodies. All rights reserved.</span>

    </footer>


    <script src="<%= request.getContextPath() %>/js/checkout.js"></script>

</body>
</html>
