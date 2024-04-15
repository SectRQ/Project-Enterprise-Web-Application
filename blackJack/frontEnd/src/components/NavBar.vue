<template>
  <nav class="navbar navbar-expand-lg">
    <div class="container-fluid">
      <img class="second-icon navbar-toggler" data-bs-toggle="collapse" data-bs-target="#navbarToggleExternalContent" aria-controls="navbarToggleExternalContent" aria-expanded="false" aria-label="Toggle navigation" src="../assets/spade-symbol.png" alt="">
    </div>
    <div class="pos-f-t">
      <div class="sidebar collapse navbar-collapse" id="navbarToggleExternalContent">
        <img class="icon" src="../assets/nav_icon.png" alt="">
        <ul>
          <li>
            <router-link to="/gamelandingpage">
              <i :class="{ 'bi bi-play-fill': true, active: $route.path === '/gamelandingpage' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/profile">
              <i :class="{ 'bi bi-person-fill': true, active: $route.path === '/profile' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/friendList">
              <i :class="{ 'bi bi-people-fill': true, active: $route.path === '/friendList' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/statistics">
              <i :class="{ 'bi bi-bar-chart-fill': true, active: $route.path === '/statistics' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/settings">
              <i :class="{ 'bi bi-gear-fill': true, active: $route.path === '/settings' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/chat">
              <i :class="{ 'bi bi-chat-fill': true, active: $route.path === '/chat' }"></i>
            </router-link>
          </li>
          <li class="login-holder">
            <router-link to="/login" @click="signingOut">
              <i class="bi bi-box-arrow-right"></i>
            </router-link>
          </li>
        </ul>
      </div>
    </div>
  </nav>
</template>

<script>
export default {
  name: "NavBar",
  inject: ['sessionService'],
  methods:{
    signingOut() {
      this.sessionService.signOut();
      this.$router.push("/login");
    }
  }
}
</script>

<style scoped>
.bi.active {
  color: white;
}.bi {
  font-size: 30px;
  color: #777777;
}

.sidebar {
  border-right: 1px solid darkgreen;
  background: rgba(0,0,0,0.5);
  position: fixed;
  top: 0;
  bottom: 0;
  left: 0;
  width: 120px;
  overflow: clip;
  z-index: 1;
  border-radius: 100px;
}

.sidebar .bi:hover {
  color: white;
}

li {
  padding: 15px;
}

ul {
  display: flex;
  flex-direction: column;
  padding: 20%;
  list-style-type: none;
}

.login-holder{
  position: absolute; bottom: 0; left: 25%;
  margin-bottom:  30%;
}

.second-icon{
  position: absolute; left: 0; top: 0;
  border: none;
  height: 100px;
  width: 100px;
  z-index: 2;
}
.icon{
  position: absolute; top: 2%; right: 1%;
  height: 120px;
  width: 120px;
  border-bottom: 1px solid darkgreen;
  border-radius: 30%;
}

@media only screen and (max-width: 990px) {
  .sidebar {
    border-radius: 0;
    background: black;
    width: 100px;
  }
  ul{
    margin-top: 150%;
  }
  .icon {
    display: none;
  }
}
</style>
