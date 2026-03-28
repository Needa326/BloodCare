document.addEventListener("DOMContentLoaded", function() {
	let stockTableBody = document.getElementById("stockTableBody");

	fetch("http://localhost:2025/BloodSync/ManageBloodStock")
		.then((response) => response.json())
		.then((stockData) => {
			stockData.forEach((stock) => {
				let row = `<tr>
		            <td>${stock.bloodType}</td>
		            <td>${stock.availableUnits}</td>
					<td>${stock.donatedUnits}</td>
					<td>${stock.totalUnits}</td>
		        </tr>`;
				stockTableBody.innerHTML += row;
			});
		}).catch((error) => console.error("Error fetching data:", error));
});
