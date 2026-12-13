
document.addEventListener("DOMContentLoaded", function () {

    var searchInput = document.getElementById("restaurantSearch");

    var cards = Array.prototype.slice.call(
        document.querySelectorAll(".restaurant-card")
    );

    var cuisineInputs = document.querySelectorAll('input[name="cuisine"]');

    var ratingInputs = document.querySelectorAll('input[name="rating"]');

    var quickDelivery = document.getElementById("quickDelivery");

    var sortSelect = document.getElementById("sortSelect");

    var resultCount = document.getElementById("resultCount");

    var emptyState = document.getElementById("emptyState");

    var restaurantGrid = document.getElementById("restaurantGrid");

    var urlParams = new URLSearchParams(window.location.search);

    var selectedCategory = urlParams.get("category");

    function applyFilters() {

        var term = searchInput.value.toLowerCase().trim();

        var selectedCuisines = [];

        var selectedRating = 0;

        var visibleCount = 0;

        Array.prototype.forEach.call(cuisineInputs, function (input) {
            if (input.checked) {
                selectedCuisines.push(input.value.toLowerCase());
            }
        });

        Array.prototype.forEach.call(ratingInputs, function (input) {
            if (input.checked) {
                selectedRating = parseFloat(input.value);
            }
        });

        cards.forEach(function (card) {

            var name = card.getAttribute("data-name").toLowerCase();

            var cuisine = card.getAttribute("data-cuisine").toLowerCase();

            var rating = parseFloat(card.getAttribute("data-rating"));

            var delivery = parseInt(card.getAttribute("data-delivery"), 10);

            var matchesSearch = !term ||
                name.indexOf(term) !== -1 ||
                cuisine.indexOf(term) !== -1;

            var matchesCategory = !selectedCategory ||
                cuisine.indexOf(selectedCategory.toLowerCase()) !== -1 ||
                name.indexOf(selectedCategory.toLowerCase()) !== -1;

            var matchesCuisine = selectedCuisines.length === 0 ||
                selectedCuisines.some(function (item) {
                    return cuisine.indexOf(item) !== -1;
                });

            var matchesRating = !selectedRating || rating >= selectedRating;

            var matchesDelivery = !quickDelivery.checked || delivery < 30;

            var visible = matchesSearch &&
                matchesCategory &&
                matchesCuisine &&
                matchesRating &&
                matchesDelivery;

            card.style.display = visible ? "" : "none";

            if (visible) {
                visibleCount++;
            }
        });

        resultCount.textContent = "Showing " + visibleCount +
            " restaurant" + (visibleCount === 1 ? "" : "s");

        emptyState.hidden = visibleCount !== 0;

        restaurantGrid.style.display = visibleCount === 0 ? "none" : "grid";
    }

    function clearFilters() {

        searchInput.value = "";

        Array.prototype.forEach.call(cuisineInputs, function (input) {
            input.checked = false;
        });

        Array.prototype.forEach.call(ratingInputs, function (input) {
            input.checked = false;
        });

        quickDelivery.checked = false;

        applyFilters();
    }

    searchInput.addEventListener("input", applyFilters);

    Array.prototype.forEach.call(cuisineInputs, function (input) {
        input.addEventListener("change", applyFilters);
    });

    Array.prototype.forEach.call(ratingInputs, function (input) {
        input.addEventListener("change", applyFilters);
    });

    quickDelivery.addEventListener("change", applyFilters);

    document.getElementById("clearFilters").addEventListener("click", clearFilters);

    document.getElementById("emptyClear").addEventListener("click", clearFilters);

    sortSelect.addEventListener("change", function () {

        var sorted = cards.slice();

        if (sortSelect.value === "rating") {

            sorted.sort(function (a, b) {
                return parseFloat(b.getAttribute("data-rating")) -
                    parseFloat(a.getAttribute("data-rating"));
            });

        } else if (sortSelect.value === "delivery") {

            sorted.sort(function (a, b) {
                return parseInt(a.getAttribute("data-delivery"), 10) -
                    parseInt(b.getAttribute("data-delivery"), 10);
            });
        }

        sorted.forEach(function (card) {
            restaurantGrid.appendChild(card);
        });

        cards = sorted;
    });

    var menuToggle = document.getElementById("menuToggle");

    var mainNav = document.getElementById("mainNav");

    if (menuToggle && mainNav) {
        menuToggle.addEventListener("click", function () {
            mainNav.classList.toggle("open");
        });
    }

    applyFilters();

});
