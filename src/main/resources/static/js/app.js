// Show or hide password
function togglePassword(inputId, button) {
    const passwordInput = document.getElementById(inputId);

    if (!passwordInput) return;

    if (passwordInput.type === "password") {
        passwordInput.type = "text";
        button.textContent = "🙈";
        button.setAttribute("aria-label", "Hide password");
    } else {
        passwordInput.type = "password";
        button.textContent = "👁";
        button.setAttribute("aria-label", "Show password");
    }
}

// Display welcome message
function showWelcome(role) {
    alert("Welcome to the " + role + " dashboard!");
}

// Confirm logout
function logout() {
    window.location.href = "/";
}