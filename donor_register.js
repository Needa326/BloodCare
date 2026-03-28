function validateForm() {
    let name = document.getElementById("name").value.trim();
    let city = document.getElementById("city").value.trim();
    let contact = document.getElementById("contact").value.trim();

    // Validate Name
    if (name === "") {
        alert("Please enter your full name.");
        return false;
    }

    // Validate City
    if (city === "") {
        alert("Please enter your city.");
        return false;
    }

    // Validate Contact Number
    if (contact.length !== 10) {
        alert("Please enter a valid 10-digit contact number.");
        return false;
    }

    return true; // Allow form submission
}