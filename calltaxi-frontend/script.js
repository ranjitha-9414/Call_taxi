document.getElementById("bookingForm")
.addEventListener("submit", function(e) {

    e.preventDefault();
    const from = document.getElementById("from").value;
    const to = document.getElementById("to").value;

    if (from === to) {
        document.getElementById("result").innerText =
            "Pickup and Drop point cannot be the same!";
        return;
    }

    const data = {
        customerId: parseInt(document.getElementById("customerId").value),
        from: from,
        to: to,
        pickupTime: parseInt(document.getElementById("pickupTime").value)
    };


    fetch("http://localhost:8080/api/taxi/book", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
    })
    .then(response => response.json())
    .then(result => {

    if (result.taxiId) {
        document.getElementById("loader").style.display = "none";

        document.getElementById("result").innerHTML = `
            <div style="background:white;padding:15px;border-radius:8px;">
                <h4>Taxi Allocated Successfully 🚖</h4>
                <p><b>Taxi ID:</b> ${result.taxiId}</p>
                <p><b>Current Location:</b> ${result.currentLocation}</p>
                <p><b>Free At:</b> ${result.freeTime} hrs</p>
                <p><b>Total Earnings:</b> ₹${result.totalEarnings}</p>
            </div>
        `;

    } else {
        document.getElementById("result").innerText = result;
    }

})

    .catch(error => {
        document.getElementById("loader").style.display = "none";

        document.getElementById("result").innerText = "Error occurred!";
        console.error(error);
    });
});
document.getElementById("viewTaxisBtn")
.addEventListener("click", function() {

    fetch("http://localhost:8080/api/taxi/all")
    .then(response => response.json())
    .then(data => {
        document.getElementById("loader").style.display = "none";

        let output = "";

        data.forEach(taxi => {
            output += `
                <div style="background:white;padding:10px;margin:10px 0;border-radius:8px;">
                    <b>Taxi ID:</b> ${taxi.taxiId} <br>
                    <b>Current Location:</b> ${taxi.currentLocation} <br>
                    <b>Free At:</b> ${taxi.freeTime} hrs <br>
                    <b>Total Earnings:</b> ₹${taxi.totalEarnings} <br>
                    <b>Total Bookings:</b> ${taxi.totalBookings}
                </div>
            `;
        });

        document.getElementById("taxiSummary").innerHTML = output;

    })
    .catch(error => {
        console.error(error);
    });

});
