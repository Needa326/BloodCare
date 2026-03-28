document.addEventListener("DOMContentLoaded", function() {
	let donorTableBody = document.getElementById("donorTableBody");

	fetch("http://localhost:2025/BloodSync/ManageDonors")
		.then((response) => response.json())
		.then((donors) => {
			donors.forEach((donor) => {
				let action;
				if (donor.bloodUnit === 0) {
					action = `<td><button class="approve" id="${donor.donorId}">Enter Unit</button></td>
							  <td><button class="reject" id="${donor.donorId}">Delete</button></td>`;
				} else {
					action = `<td>${donor.bloodUnit}</td><td>Not Applicable</td>`;
				}
				let row = `<tr>
			            <td>${donor.donorId}</td>
			            <td>${donor.name}</td>
			            <td>${donor.bloodType}</td>
			            <td>${donor.city}</td>
						<td>${donor.contact}</td>
			            ${action}
			               </tr>`;
				donorTableBody.innerHTML += row;
			});
		}).catch((error) => {
			console.error("Error fetching data:", error);
		})
		.finally(() => {
			allButtons = document.querySelectorAll("button");
			allButtons.forEach((button) => {
				button.addEventListener("click", (e) => {
					if (e.target.innerText === "Delete") {
						deleteDonor(e.target.id);
					} else {
						let unit = prompt("Enter blood unit between 1 and 15 ");
						if (unit == null) {
							return;
						}
						let ans = isValidUnit(unit);
						if (ans)
							updateUnit(e.target.id, unit);
						else {
							alert("Please enter a vaid unit");
						}
					}
				})
			});

		});

});


//Deleting donor request
function deleteDonor(id) {
	fetch("http://localhost:2025/BloodSync/ManageDonors?id=" + id, {
		method: "DELETE"
	}).then((response) => response.json())
		.then((data) => {
			if (data.result) {
				location.reload();
				alert("Donor deleted successfully");
			} else {
				alert("Donor deletion failed! Please try again");
			}
		}).catch((error) => {
			alert(error);
		});
}

//validating the prompt value
function isValidUnit(unit) {
	let ans = isNaN(unit);
	if (ans)
		return false;
	unit = Number(unit);
	if (unit >= 1 && unit <= 15) {
		return true;
	} else {
		return false;
	}
}

//Updating donor unit
function updateUnit(id, unit) {
	fetch("http://localhost:2025/BloodSync/ManageDonors?id=" + id + "&unit=" + unit, {
		method: "PUT"
	})
		.then((response) => response.json())
		.then((data) => {
			if (data.result) {
				location.reload();
				alert("Donor unit updated successfully");
			} else {
				alert("Donor updation failed! Please try again");
			}
		}).catch((error) => {
			alert(error);
		});
}






