
document.addEventListener("DOMContentLoaded", function () {

    var cart = JSON.parse(localStorage.getItem("foodiesCart")) || [];

    var cartCount = document.getElementById("cartCount");

    var addButtons = document.querySelectorAll(".add-btn");

    function updateCartCount() {

        var total = 0;

        cart.forEach(function (item) {
            total += Number(item.quantity);
        });

        if (cartCount) {
            cartCount.textContent = total;
        }
    }

    addButtons.forEach(function (button) {

        button.addEventListener("click", function () {

            var menuId = Number(button.getAttribute("data-id"));
            var name = button.getAttribute("data-name");
            var price = Number(button.getAttribute("data-price"));
            var image = button.getAttribute("data-image");
            var restaurantId = button.getAttribute("data-restaurant-id");

            if (!restaurantId) {
                alert("Restaurant information is missing.");
                return;
            }

            // Check whether the cart belongs to another restaurant
            if (cart.length > 0 &&
                String(cart[0].restaurantId) !== String(restaurantId)) {

                var replaceCart = confirm(
                    "Your cart contains items from another restaurant. " +
                    "Do you want to clear the existing cart and add this item?"
                );

                if (!replaceCart) {
                    return;
                }

                cart = [];
            }

            var existingItem = cart.find(function (item) {
                return Number(item.m_id) === menuId;
            });

            if (existingItem) {

                existingItem.quantity++;
                existingItem.image = image;

            } else {

                cart.push({
                    m_id: menuId,
                    name: name,
                    price: price,
                    quantity: 1,
                    image: image,
                    restaurantId: restaurantId
                });

            }

            localStorage.setItem("foodiesCart", JSON.stringify(cart));

            updateCartCount();

            button.textContent = "Added ✓";
            button.style.background = "#287a45";

        });

    });

    updateCartCount();

});
