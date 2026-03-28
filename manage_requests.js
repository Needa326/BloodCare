document.addEventListener("DOMContentLoaded", function() {
	let requestTableBody = document.getElementById("requestTableBody");

	fetch("http://localhost:2025/BloodSync/ManageBloodRequest")
		.then((response) => response.json())
		.then((requests) => {
			requests.forEach((request) => {
				let status = "Not Applicable";
				if (request.status === 'Pending') {
					status = `<button class="approve" id="${request.requestId}">Approve</button>
				              <button class="reject" id="${request.requestId}">Reject</button>`;
				}
				let row = `<tr>
		            <td>${request.requestId}</td>
		            <td>${request.hospitalName}</td>
		            <td>${request.bloodType}</td>
					<td>${request.requestedUnits}</td> 
		            <td>${request.urgency}</td>
		            <td>${request.status}</td>
					<td>${request.requestDate}</td>
		            <td>
		                ${status}
		            </td>
		        </tr>`;
				requestTableBody.innerHTML += row;
			});
		}).catch((error) => console.error("Error fetching data:", error))
		.finally(() => {
			allButtons = document.querySelectorAll("button");
			allButtons.forEach((button) => {
				button.addEventListener("click", (e) => {
					let status;
					if (e.target.innerText === "Reject") {
						status = "Rejected";
					} else {
						status = "Approved";
					}
					updateStatus(e.target.id, status);
				})
			});
		});

});

function updateStatus(id, status) {
	fetch("http://localhost:2025/BloodSync/ManageBloodRequest?id=" + id + "&status=" + status, {
		method: "PUT"
	}).then(response => response.json())
		.then(data => {
			if (data.result) {
				location.reload();
				alert("status successfully updated!");
			} else if (data.stock) {
				alert(data.message);
			} else {
				alert(data.error + " : " + data.message);
			}
		}).catch((error) => {
			alert(error);
		});
}
