
document.addEventListener("DOMContentLoaded", function () {

    var loginForm = document.getElementById("loginForm");

    // Display registration success message
    var urlParams = new URLSearchParams(window.location.search);

    if (urlParams.get("registered") === "true") {
        alert("Account created successfully! You can now log in.");

        window.history.replaceState(
            {},
            document.title,
            window.location.pathname
        );
    }

    // Login form validation
    if (loginForm) {
        loginForm.addEventListener("submit", function (event) {

            var email = document.getElementById("email").value.trim();
            var password = document.getElementById("password").value;

            if (email === "" || password === "") {
                event.preventDefault();
                alert("Please enter email and password.");
            }

        });
    }

    // Forgot password
    var forgotPassword = document.getElementById("forgotPassword");

    if (forgotPassword) {
        forgotPassword.addEventListener("click", function (event) {
            event.preventDefault();
            alert("Forgot password functionality will be added later.");
        });
    }

});
