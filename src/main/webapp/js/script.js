const menuToggle = document.getElementById("menuToggle");
const mainNav = document.getElementById("mainNav");

if (menuToggle && mainNav) {
  menuToggle.addEventListener("click", () => {
    const isOpen = mainNav.classList.toggle("open");
    menuToggle.setAttribute("aria-expanded", String(isOpen));
    menuToggle.setAttribute("aria-label", isOpen ? "Close navigation" : "Open navigation");
    menuToggle.textContent = isOpen ? "×" : "☰";
  });
}

const heroSearch = document.getElementById("heroSearch");
const searchInput = document.getElementById("searchInput");
const restaurantCards = [...document.querySelectorAll(".restaurant-card")];
const noResults = document.getElementById("noResults");

function filterRestaurants(value) {
  const query = value.trim().toLowerCase();
  let visibleCount = 0;

  restaurantCards.forEach((card) => {
    const searchableText = `${card.dataset.search} ${card.innerText}`.toLowerCase();
    const matches = !query || searchableText.includes(query);
    card.hidden = !matches;
    if (matches) visibleCount++;
  });

  if (noResults) noResults.hidden = visibleCount !== 0;
}


if (heroSearch && searchInput) {

    heroSearch.addEventListener("submit", function(event) {

        event.preventDefault();

        filterRestaurants(searchInput.value);

        var restaurantGrid = document.getElementById("restaurantGrid");

        if (restaurantGrid) {
            restaurantGrid.scrollIntoView({
                behavior: "smooth",
                block: "center"
            });
        }

    });

    searchInput.addEventListener("input", function() {

        if (!searchInput.value.trim()) {
            filterRestaurants("");
        }

    });

}


document.querySelectorAll(".heart-button").forEach((button) => {
  button.addEventListener("click", (event) => {
    event.preventDefault();
    event.stopPropagation();
    button.classList.toggle("saved");
    button.textContent = button.classList.contains("saved") ? "♥" : "♡";
    button.setAttribute("aria-pressed", String(button.classList.contains("saved")));
  });
});
