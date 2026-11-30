<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Event Management System</title>
<style>
body {
  font-family: Arial, sans-serif;
  margin: 0;
  background: #f4f4f8;
  color: #222;
}
header {
  background: #5b35a5;
  color: white;
  text-align: center;
  padding: 30px 15px;
}
nav {
  background: #39216b;
  padding: 12px;
  text-align: center;
}
nav a {
  color: white;
  text-decoration: none;
  margin: 10px;
}
.container {
  max-width: 850px;
  margin: auto;
  padding: 20px;
}
.card {
  background: white;
  padding: 20px;
  border-radius: 12px;
  margin: 15px 0;
  box-shadow: 0 2px 8px #ddd;
}
button {
  background: #5b35a5;
  color: white;
  border: none;
  padding: 12px 20px;
  border-radius: 7px;
}
input, select {
  width: 100%;
  padding: 12px;
  margin: 8px 0;
  box-sizing: border-box;
}
footer {
  text-align: center;
  background: #39216b;
  color: white;
  padding: 18px;
}
</style>
</head>
<body>

<header>
  <h1>Event Management System</h1>
  <p>Plan • Organize • Celebrate</p>
</header>

<nav>
  <a href="#home">Home</a>
  <a href="#events">Events</a>
  <a href="#booking">Booking</a>
</nav>

<div class="container" id="home">
  <div class="card">
    <h2>Welcome!</h2>
    <p>Welcome to our Event Management System.
    Explore events and make your booking.</p>
  </div>

  <h2 id="events">Our Events</h2>

  <div class="card">
    <h3>Birthday Party</h3>
    <p>Celebrate your special day with us!</p>
  </div>

  <div class="card">
    <h3>Wedding Event</h3>
    <p>Make your wedding memorable.</p>
  </div>

  <div class="card">
    <h3>Seminar</h3>
    <p>Join educational and professional seminars.</p>
  </div>

  <div class="card" id="booking">
    <h2>Book an Event</h2>
    <form id="bookingForm">
      <input type="text" placeholder="Your Name" required>
      <select required>
        <option value="">Select Event</option>
        <option>Birthday Party</option>
        <option>Wedding Event</option>
        <option>Seminar</option>
      </select>
      <input type="date" required>
      <button type="submit">Submit Booking</button>
    </form>
    <p id="message"></p>
  </div>
</div>

<footer>
  <p>Event Management System | My First Project</p>
</footer>

<script>
document.getElementById("bookingForm")
.addEventListener("submit", function(event) {
  event.preventDefault();
  document.getElementById("message").innerText =
  "Booking submitted successfully!";
  this.reset();
});
</script>

</body>
</html>
