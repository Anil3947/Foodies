
<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8"%>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect("login.html");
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
    String userName = escapeHtml((String) session.getAttribute("userName"));
    String userEmail = escapeHtml((String) session.getAttribute("userEmail"));
    String userPhone = escapeHtml((String) session.getAttribute("userPhone"));
    String userAddress = escapeHtml((String) session.getAttribute("userAddress"));
String userCity = escapeHtml((String) session.getAttribute("userCity"));
String userState = escapeHtml((String) session.getAttribute("userState"));
String userPincode = escapeHtml((String) session.getAttribute("userPincode"));

    String initial = userName.isEmpty()
            ? "U"
            : userName.substring(0, 1).toUpperCase();
%>

<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>My Account | Foodies</title>

<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link
	href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&display=swap"
	rel="stylesheet">

<link rel="stylesheet" href="css/account.css">
</head>

<body>

	<!-- Header -->
	<header class="site-header">

		<a href="index.html" class="brand"> <span class="brand-mark">🍴</span>
			Foodies
		</a>

		<nav class="main-nav">
			<a href="index.html">Home</a> <a href="restaurants.html">Restaurants</a>
			<a href="my-orders">Orders</a> <a href="account.jsp" class="active">Account</a>
		</nav>

		<a href="cart.jsp" class="cart-link">🛒 Cart</a>

	</header>


	<!-- Main Content -->
	<main class="page-container">

		<section class="page-heading">
			<p class="eyebrow">YOUR PERSONAL SPACE</p>
			<h1>My Account</h1>
			<p>Manage your personal information and preferences.</p>
		</section>


		<div class="account-layout">

			<!-- Sidebar -->
			<aside class="account-sidebar">

				<div class="profile-summary">

					<div class="profile-avatar">
						<%= initial %>
					</div>

					<h2><%= userName %></h2>
					<p><%= userEmail %></p>

				</div>


				<nav class="account-menu">

					<a href="#profile" class="menu-link active"> <span>👤</span>
						Personal Information
					</a> <a href="#address" class="menu-link"> <span>📍</span> Delivery
						Address
					</a> <a href="my-orders" class="menu-link"> <span>📦</span> My
						Orders
					</a> <a href="#security" class="menu-link"> <span>🔒</span> Account
						Security
					</a> <a href="logout" class="menu-link logout-link"> <span>↪</span>
						Logout
					</a>

				</nav>

			</aside>


			<!-- Account Content -->
			<section class="account-content">


				<!-- Personal Information -->
				<div class="account-card" id="profile">

					<div class="card-heading">

						<div>
							<h2>Personal Information</h2>
							<p>Update your basic account details.</p>
						</div>

						<span class="section-icon">👤</span>

					</div>


					<form id="profileForm">

						<div class="form-grid">

							<div class="form-group">

								<label for="fullName">Full Name</label> <input type="text"
									id="fullName" value="<%= userName %>" required>

							</div>


							<div class="form-group">

								<label for="email">Email Address</label> <input type="email"
									id="email" value="<%= userEmail %>" required>

							</div>


							<div class="form-group">

								<label for="phone">Phone Number</label> <input type="tel"
									id="phone" value="<%= userPhone %>" pattern="[0-9]{10}"
									required>

							</div>

						</div>


						<button type="submit" class="primary-btn">Save Changes</button>

					</form>

				</div>


<!-- Delivery Address -->
<div class="account-card" id="address">

    <div class="card-heading">
        <div>
            <h2>Delivery Address</h2>
            <p>Add or update your delivery address.</p>
        </div>
        <span class="section-icon">📍</span>
    </div>

    <form id="addressForm" action="updateAddress" method="post">

        <div class="form-grid">

            <div class="form-group full-width">
                <label for="address">Address Line</label>
                <textarea
                    id="address"
                    name="address"
                    rows="3"
                    maxlength="500"
                    placeholder="Enter your house number, street and area"
                    required><%= userAddress %></textarea>
            </div>

            <div class="form-group">
                <label for="city">City</label>
                <input
                    type="text"
                    id="city"
                    name="city"
                    value="<%= userCity %>"
                    placeholder="Enter your city"
                    maxlength="100"
                    required>
            </div>

            <div class="form-group">
                <label for="state">State</label>
                <input
                    type="text"
                    id="state"
                    name="state"
                    value="<%= userState %>"
                    placeholder="Enter your state"
                    maxlength="100"
                    required>
            </div>

            <div class="form-group">
                <label for="pincode">PIN Code</label>
                <input
                    type="text"
                    id="pincode"
                    name="pincode"
                    value="<%= userPincode %>"
                    placeholder="Enter 6-digit PIN code"
                    pattern="[0-9]{6}"
                    maxlength="6"
                    inputmode="numeric"
                    required>
            </div>

        </div>

        <button type="submit" class="primary-btn">
            Save Address
        </button>

        <p id="addressMessage"></p>

    </form>

</div>



				<!-- Account Security -->
				<div class="account-card" id="security">

					<div class="card-heading">

						<div>
							<h2>Account Security</h2>
							<p>Manage your account password.</p>
						</div>

						<span class="section-icon">🔒</span>

					</div>


					<div class="security-info">

						<div>
							<strong>Password</strong>
							<p>Keep your account secure with a strong password.</p>
						</div>

						<button type="button" class="secondary-btn" id="changePasswordBtn">

							Change Password</button>

					</div>

				</div>


			</section>

		</div>

	</main>


	<!-- Footer -->
	<footer class="site-footer">

		<a href="index.html" class="brand"> <span class="brand-mark">🍴</span>
			Foodies
		</a>

		<p>Good food. Good mood. Delivered with love.</p>

		<span>&copy; 2026 Foodies. All rights reserved.</span>

	</footer>


	<script src="js/account.js"></script>

</body>
</html>
