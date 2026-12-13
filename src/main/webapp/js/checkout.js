
document.addEventListener("DOMContentLoaded", function () {

    var checkoutForm = document.getElementById("checkoutForm");

    var checkoutItems = document.getElementById("checkoutItems");
    var itemTotalElement = document.getElementById("itemTotal");
    var deliveryFeeElement = document.getElementById("deliveryFee");
    var taxAmountElement = document.getElementById("taxAmount");
    var grandTotalElement = document.getElementById("grandTotal");

    // Load cart from localStorage
    var cart = [];

    try {
        cart = JSON.parse(localStorage.getItem("foodiesCart")) || [];
    } catch (error) {
        cart = [];
    }

    // Display currency
    function formatPrice(amount) {
        return "₹" + amount.toFixed(2);
    }

    // Calculate and display order summary
    function displayOrderSummary() {

        checkoutItems.innerHTML = "";

        var subtotal = 0;

        if (cart.length === 0) {

            var emptyMessage = document.createElement("p");
            emptyMessage.textContent = "Your cart is empty.";
            checkoutItems.appendChild(emptyMessage);

        } else {

            cart.forEach(function (item) {

                var price = Number(item.price) || 0;
                var quantity = Number(item.quantity) || 0;

                var itemTotal = price * quantity;

                subtotal += itemTotal;

                var summaryItem = document.createElement("div");
                summaryItem.className = "summary-item";

                var itemDetails = document.createElement("div");

                var itemName = document.createElement("strong");
                itemName.textContent = item.name;

                var itemQuantity = document.createElement("small");
                itemQuantity.textContent = "Quantity: " + quantity;

                var itemPrice = document.createElement("span");
                itemPrice.textContent = formatPrice(itemTotal);

                itemDetails.appendChild(itemName);
                itemDetails.appendChild(itemQuantity);

                summaryItem.appendChild(itemDetails);
                summaryItem.appendChild(itemPrice);

                checkoutItems.appendChild(summaryItem);

            });

        }

        // Calculate delivery fee and taxes
        var deliveryFee = cart.length > 0 ? 30 : 0;

        var tax = Math.round(subtotal * 0.05);

        var grandTotal = subtotal + deliveryFee + tax;

        // Update summary amounts
        itemTotalElement.textContent = formatPrice(subtotal);

        deliveryFeeElement.textContent = formatPrice(deliveryFee);

        taxAmountElement.textContent = formatPrice(tax);

        grandTotalElement.textContent = formatPrice(grandTotal);

    }

    // Display summary when checkout page loads
    displayOrderSummary();
	
	console.log("Checkout JS is running");
	console.log("Cart items:", cart);
	console.log("Checkout items element:", checkoutItems);


    // Checkout form submission
    checkoutForm.addEventListener("submit", function (event) {

        // Check empty cart
        if (cart.length === 0) {

            event.preventDefault();

            alert("Your cart is empty. Please add items before placing an order.");

            return;

        }

        // Validate cart items
        for (var i = 0; i < cart.length; i++) {

            if (
                !Number.isInteger(Number(cart[i].m_id)) ||
                Number(cart[i].m_id) <= 0 ||

                !Number.isInteger(Number(cart[i].quantity)) ||
                Number(cart[i].quantity) <= 0
            ) {

                event.preventDefault();

                alert("Invalid cart item. Please update your cart.");

                return;

            }

        }

        // Remove previously generated hidden inputs
        checkoutForm.querySelectorAll(".cart-hidden-input").forEach(function (input) {

            input.remove();

        });

        // Add menu IDs and quantities to the form
        cart.forEach(function (item) {

            var menuIdInput = document.createElement("input");

            menuIdInput.type = "hidden";
            menuIdInput.name = "menuId";
            menuIdInput.value = item.m_id;
            menuIdInput.className = "cart-hidden-input";

            var quantityInput = document.createElement("input");

            quantityInput.type = "hidden";
            quantityInput.name = "quantity";
            quantityInput.value = item.quantity;
            quantityInput.className = "cart-hidden-input";

            checkoutForm.appendChild(menuIdInput);
            checkoutForm.appendChild(quantityInput);

        });

        // Allow normal form submission to CheckoutServlet

    });

});
