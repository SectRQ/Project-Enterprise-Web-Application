<template>
  <div class="sidebar">
    <ul>
      <li>
        <router-link to="/home"><i class="bi bi-house-fill"></i></router-link>
      </li>
      <li>
        <router-link to="/play"><i class="bi bi-play-fill"></i></router-link>
      </li>
      <li>
        <router-link to="/profile"><i class="bi bi-person-fill"></i></router-link>
      </li>
      <li>
        <router-link to="/statistics"><i class="bi bi-bar-chart-fill"></i></router-link>
      </li>
      <li>
        <router-link to="/settings"><i class="bi bi-gear-fill"></i></router-link>
      </li>
    </ul>
    <div class="login-holder">
      <router-link class="logout-link" to="/logout">Logout</router-link>
    </div>
    =
  </div>
</template>

<script>
export default {
  name: "NavBar"
}
</script>

<style scoped>

.bi {
  font-size: 30px;
  color: #777777;
}

.sidebar {
  background-color: #261F1F;
  position: fixed;
  top: 0; /* Ensure the sidebar is fixed at the top */
  bottom: 0; /* Ensure the sidebar spans the entire height */
  left: 0;
  width: 90px;
  overflow: clip; /* Use auto to allow scrolling if content exceeds height */
  z-index: 1000; /* Ensure sidebar is above other content */
}

.logout-link {
  padding: 15px;
  text-decoration: none;
  color: white;
  font-size: 18px;
}

.sidebar .bi:hover {
  color: white;
}

li {
  padding: 15px;
}

ul {
  margin-top: 200%;
  margin-bottom: 330px;
  padding: 15%;
  list-style-type: none;
}

</style>