
document.addEventListener("DOMContentLoaded", function () {

    var profileForm = document.getElementById("profileForm");
    var addressForm = document.getElementById("addressForm");
    var changePasswordBtn = document.getElementById("changePasswordBtn");
    var addressMessage = document.getElementById("addressMessage");

    // Profile form
    profileForm.addEventListener("submit", function (event) {

        event.preventDefault();

        alert("Profile details updated successfully! (Demo)");

    });

    // Delivery address form
    addressForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        addressMessage.textContent = "Saving address...";
        addressMessage.style.color = "#555";

		var formData = new URLSearchParams(new FormData(addressForm));

		
        try {

			var response = await fetch("updateAddress", {
					    method: "POST",
					    headers: {
					        "Content-Type": "application/x-www-form-urlencoded"
					    },
					    body: formData.toString()
					});

            var result = await response.text();

            if (response.ok) {

                addressMessage.textContent = result;
                addressMessage.style.color = "green";

            } else {

                addressMessage.textContent = result;
                addressMessage.style.color = "red";

            }

        } catch (error) {

            console.error("Address update error:", error);

            addressMessage.textContent =
                "Something went wrong. Please try again.";

            addressMessage.style.color = "red";

        }

    });

    // Change password
    changePasswordBtn.addEventListener("click", function () {

        alert("Password change functionality will be implemented later.");

    });

});
