<template>
  <nav-bar></nav-bar>
  <div class="landing-page">
    <h1>what mode do you want to play</h1>
    <router-link to="/play" class="ssss">
      <button class="btn btn-primary">solo</button>
    </router-link>
    <router-link to="/lobby" class="ssss">
      <button class="btn btn-primary">multiplayer</button>
    </router-link>
  </div>
</template>

<script>
import NavBar from "@/components/NavBar.vue";

export default {
  components: {NavBar}

}
</script>

<style scoped>
.landing-page {
  text-align: center;
  background-image: url('../assets/cardss.png'), url('../assets/green-casino.jpg');
  background-blend-mode: darken;
  position: fixed;
  top: 57%;
  left: 43%;
  width: 600px;
  height: 400px;
  margin-top: -270px;
  margin-left: -200px;
  padding: 20px;
  border-radius: 20px;
  color: white;
  box-shadow: black 10px 10px 5px;
  font-family: 'Playfair Display', serif;
}

h1 {
  margin: 50px;
  font-size: 32px;
  color: white;
}

button {
  color: white;
  padding: 10px 20px;
  font-size: 18px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 35%;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

button:hover {
  background-color: blue;
}
</style>