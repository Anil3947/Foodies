
document.addEventListener("DOMContentLoaded", function () {

    var filterButtons = document.querySelectorAll(".filter-btn");
    var orderCards = document.querySelectorAll(".order-card");
    var emptyOrders = document.getElementById("emptyOrders");

    filterButtons.forEach(function (button) {

        button.addEventListener("click", function () {

            var selectedFilter = button.getAttribute("data-filter");
            var visibleCount = 0;

            filterButtons.forEach(function (btn) {
                btn.classList.remove("active");
            });

            button.classList.add("active");

            orderCards.forEach(function (card) {

                var orderStatus = card.getAttribute("data-status");

                if (selectedFilter === "all" ||
                    selectedFilter === orderStatus) {

                    card.style.display = "block";
                    visibleCount++;

                } else {

                    card.style.display = "none";

                }

            });

            if (visibleCount === 0) {
                emptyOrders.style.display = "block";
            } else {
                emptyOrders.style.display = "none";
            }

        });

    });

});
