<template>
  <div class="sidebar">
    <div class="iconHolder">
      <img src="../assets/icon.png" alt="">
    </div>
    <ul>
      <li :class="{ active: $route.path === '/gamelandingpage' }">
        <router-link to="/gamelandingpage">
          <i class="bi bi-play-fill"></i>
        </router-link>
      </li>
      <li :class="{ active: $route.path === '/profile' }">
        <router-link to="/profile">
          <i class="bi bi-person-fill"></i>
        </router-link>
      </li>
      <li :class="{ active: $route.path === '/friendList' }">
        <router-link to="/friendList">
          <i class="bi bi-people-fill"></i>
        </router-link>
      </li>
      <li :class="{ active: $route.path === '/statistics' }">
        <router-link to="/statistics">
          <i class="bi bi-bar-chart-fill"></i>
        </router-link>
      </li>
      <li :class="{ active: $route.path === '/settings' }">
        <router-link to="/settings">
          <i class="bi bi-gear-fill"></i>
        </router-link>
      </li>
    </ul>
    <div class="login-holder">
      <router-link class="logout-link" to="/logout">Logout</router-link>
    </div>
  </div>
</template>

<script>
export default {
  name: "NavBar"
}
</script>

<style scoped>
.active {
  /* Your active state styles */
  color: #007bff; /* Change the color to your active color */
}
.bi {
  font-size: 30px;
  color: #777777;
}

.sidebar {
  background-color: #261F1F;
  position: fixed;
  top: 0;
  bottom: 0;
  left: 0;
  width: 90px;
  overflow: clip;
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
  padding: 15%;
  list-style-type: none;
}
.login-holder{
  margin-top: 20%;
}
.iconHolder{
  margin-left: 13%;
  margin-top: 50%;
  width: 100px;
  height: 100px;
}
img{
  width: 65%;
  height: 65%;
}
</style>