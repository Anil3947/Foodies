
document.addEventListener("DOMContentLoaded", function () {

    var cart = JSON.parse(localStorage.getItem("foodiesCart")) || [];

    var cartItems = document.getElementById("cartItems");
    var emptyCart = document.getElementById("emptyCart");

    var subtotalElement = document.getElementById("subtotal");
    var deliveryElement = document.getElementById("deliveryFee");
    var taxesElement = document.getElementById("taxes");
    var totalElement = document.getElementById("total");

    var itemCount = document.getElementById("itemCount");
    var headerCartCount = document.getElementById("headerCartCount");
    var checkoutBtn = document.getElementById("checkoutBtn");

    var foodImages = {
        "Margherita Pizza": "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?auto=format&fit=crop&w=300&q=80",
        "Farmhouse Pizza": "https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?auto=format&fit=crop&w=300&q=80",
        "Paneer Pizza": "https://images.unsplash.com/photo-1593560708920-61dd98c46a4e?auto=format&fit=crop&w=300&q=80",
        "Cheese Burst Pizza": "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?auto=format&fit=crop&w=300&q=80"
    };

    function saveCart() {
        localStorage.setItem("foodiesCart", JSON.stringify(cart));
    }

    function renderCart() {

        cartItems.innerHTML = "";

        var subtotal = 0;
        var totalQuantity = 0;

        if (cart.length === 0) {
            emptyCart.style.display = "block";
            cartItems.style.display = "none";
            checkoutBtn.disabled = true;
        } else {
            emptyCart.style.display = "none";
            cartItems.style.display = "block";
            checkoutBtn.disabled = false;
        }

        cart.forEach(function (item, index) {

            var itemTotal = item.price * item.quantity;

            subtotal += itemTotal;
            totalQuantity += item.quantity;

			var image = item.image
			    ? window.location.origin + item.image
			    : "images/food-placeholder.jpg";
            var itemHTML = `
                <div class="cart-item">

                    <img src="${image}" alt="${item.name}">

                    <div class="item-details">
                        <h3>${item.name}</h3>
                        <p>₹${item.price} per item</p>

                        <div class="quantity-controls">
                            <button class="decrease-btn" data-index="${index}">−</button>
                            <span>${item.quantity}</span>
                            <button class="increase-btn" data-index="${index}">+</button>
                        </div>
                    </div>

                    <div class="item-actions">
                        <div class="item-price">₹${itemTotal}</div>
                        <button class="remove-btn" data-index="${index}">
                            Remove
                        </button>
                    </div>

                </div>
            `;

            cartItems.innerHTML += itemHTML;

        });

        var deliveryFee = subtotal > 0 ? 30 : 0;
        var taxes = Math.round(subtotal * 0.05);
        var total = subtotal + deliveryFee + taxes;

        subtotalElement.textContent = "₹" + subtotal;
        deliveryElement.textContent = "₹" + deliveryFee;
        taxesElement.textContent = "₹" + taxes;
        totalElement.textContent = "₹" + total;

        itemCount.textContent = totalQuantity + " items";
        headerCartCount.textContent = totalQuantity;

    }


    cartItems.addEventListener("click", function (event) {

        var index = Number(event.target.getAttribute("data-index"));

        if (event.target.classList.contains("increase-btn")) {

            cart[index].quantity++;

        } else if (event.target.classList.contains("decrease-btn")) {

            cart[index].quantity--;

            if (cart[index].quantity <= 0) {
                cart.splice(index, 1);
            }

        } else if (event.target.classList.contains("remove-btn")) {

            cart.splice(index, 1);

        } else {
            return;
        }

        saveCart();
        renderCart();

    });


    checkoutBtn.addEventListener("click", function () {

        if (cart.length > 0) {
            window.location.href = "checkout.jsp";
        }

    });

    renderCart();

});
