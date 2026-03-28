function validateForm() {
    let hospitalName = document.getElementById("hospital_name").value.trim();
	let units = document.getElementById("units").value;

    // Validate Hospital Name
    if (hospitalName === "") {
        alert("Please enter the hospital name.");
        return false;
    }
	//Validate units
	if(units<=0){
		alert("Please enter valid units");
		return false;
	}

    return true; // Allow form submission
}