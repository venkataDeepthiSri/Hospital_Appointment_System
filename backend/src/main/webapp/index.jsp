<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Healthcare Appointment System</title>
    <script>
        async function fetchAppointments() {
            const response = await fetch("appointments");
            const data = await response.json();
            const list = document.getElementById("appointmentsList");
            list.innerHTML = "";
            data.forEach(a => {
                const li = document.createElement("li");
                li.textContent = a.patientName + " → " + a.doctorName + " (" + a.date + " " + a.time + ")";
                list.appendChild(li);
            });
        }

        async function bookAppointment() {
            const patientName = document.getElementById("patientName").value;
            const doctorName = document.getElementById("doctorName").value;
            const specialization = document.getElementById("specialization").value;
            const date = document.getElementById("date").value;
            const time = document.getElementById("time").value;

            const appointment = { patientName, doctorName, specialization, date, time };

            await fetch("appointments", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(appointment)
            });

            document.getElementById("appointmentForm").reset();
            fetchAppointments();
        }

        window.onload = fetchAppointments;
    </script>
</head>
<body>
    <h1>Healthcare Appointment System</h1>

    <h2>Book Appointment</h2>
    <form id="appointmentForm" onsubmit="event.preventDefault(); bookAppointment();">
        <input type="text" id="patientName" placeholder="Patient Name" required /><br/>
        <input type="text" id="doctorName" placeholder="Doctor Name" required /><br/>
        <input type="text" id="specialization" placeholder="Specialization" required /><br/>
        <input type="date" id="date" required /><br/>
        <input type="time" id="time" required /><br/>
        <button type="submit">Book Appointment</button>
    </form>

    <h2>Appointments</h2>
    <ul id="appointmentsList"></ul>
</body>
</html>
