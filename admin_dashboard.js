document.addEventListener("DOMContentLoaded", function () {

  fetch("http://localhost:2025/BloodSync/AdminDashboard")
      .then((response) => response.json())
      .then((data) => {
		console.log(data);
		document.getElementById("donorCount").innerText = data.total_donors;
		document.getElementById("requestCount").innerText = data.blood_request;
		document.getElementById("bloodStock").innerText = data.stock_units;
      })
      .catch((error) => console.error("Error fetching data:", error));
});
