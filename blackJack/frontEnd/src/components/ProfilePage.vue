<template>
  <navBar></navBar>
  <!--  <div class="profile-page">-->
  <!--    <div class="profile-information">-->
  <!--    <div class="profile-header">-->
  <!--      <div class="profile-image">-->
  <!--        <img src="https://i.imgur.com/4F4945H.png" alt="Profile image">-->
  <!--      </div>-->
  <!--      <div class="profile-info">-->
  <!--        <p class="text-decoration">Casiokir20</p>-->
  <!--        <p  class="text-decoration">25</p>-->
  <!--        <p  class="text-decoration">Turkiye</p>-->
  <!--      <p  class="text-decoration">ali77@gmail.com</p>-->
  <!--      </div>-->
  <!--    </div>-->
  <!--    <div class="profile-stats">-->
  <!--      <div class="stat">-->
  <!--        <p>Matches won</p>-->
  <!--        <h3>131</h3>-->
  <!--      </div>-->
  <!--      <div class="stat">-->
  <!--        <p>Credits</p>-->
  <!--        <h3>$2750</h3>-->
  <!--      </div>-->
  <!--      <div class="stat">-->
  <!--        <p>Matches loses</p>-->
  <!--        <h3>19</h3>-->
  <!--      </div>-->
  <!--    </div>-->
  <!--    </div>-->
  <!--    <div class="profile-actions">-->
  <!--    </div>-->
  <!--  </div>-->
  <div class="profile-page">
    <div class="profile-header">
      <div class="profile-image">
        <img src="../assets/Muhammad_Ali.jpg" alt="Profile image">
      </div>
      <div class="profile-information">
        <p class="text-decoration">CasinoKiller0229</p>
        <p class="text-decoration">45</p>
        <p class="text-decoration">Turkiye</p>
        <p class="text-decoration">ali77@gmail.com</p>
      </div>
    </div>
    <div class="profile-stats">
      <div class="stat">
        <p>Matches won</p>
        <h3>131</h3>
      </div>
      <div class="stat">
        <p>Credits</p>
        <h3>$2750</h3>
      </div>
      <div class="stat">
        <p>Total Games Played</p>
        <h3>200</h3>
      </div>
    </div>
  </div>
</template>

<script>
import navBar from "@/components/NavBar.vue";

export default {
  components: {navBar},

  // eslint-disable-next-line vue/multi-word-component-names
  name: "ProfilePage"
}
</script>

<style scoped>

.profile-page {
  margin: 50px auto;
  display: flex;
  flex-direction: column;
  align-items: center;
  border: 4px black solid;
  border-radius: 15px;
  width: 60%;
  height: 600px;
  /*margin: auto;*/
  gap: 10px;
  justify-content: center;
  background-image: url("../assets/achtergrond.jpg");
  background-repeat: no-repeat;
  background-size: 1200px;

}

.profile-header {
  display: flex;
  flex-direction: row;
  width: 1000px;
  justify-content: space-around;
  align-items: center;
}

.profile-image img {
  width: 300px;
  height: 300px;
  border-radius: 20%;
}

.profile-information {
  display: flex;
  flex-direction: column;
}

.text-decoration {
  border: 1px black solid;
  border-radius: 5px;
  background: black;
  color: white;
  width: 200px;
  height: 25px;
  display: flex;
  justify-content: center;
  margin-bottom: 20px;

}

.profile-stats {
  display: flex;
  width: 100%;
  max-width: 800px;
  margin-top: 20px;
  background: black;
  border: 3px solid black;
  border-radius: 15px;
}

.stat {
  flex: 1;
  text-align: center;
  padding: 1px;
  color: white;
}


/*.profile-header {*/
/*  display: flex;*/
/*  width: 100%;*/
/*  max-width: 800px;*/
/*  align-items: center;*/
/*  gap: 150px;*/
/*}*/

/*.profile-image {*/
/*  margin-right: 20px;*/
/*}*/

/*.profile-image img {*/
/*  width: 300px;*/
/*  height: 300px;*/
/*  border-radius: 20%;*/
/*}*/

/*.profile-info {*/
/*  flex: 1;*/
/*  text-align: left;*/
/*}*/

/*.profile-info h1 {*/
/*  font-size: 24px;*/
/*  margin-bottom: 5px;*/
/*}*/

/*.profile-info p {*/
/*  margin-bottom: 5px;*/
/*}*/

/*.profile-info a {*/
/*  color: #000;*/
/*  text-decoration: none;*/
/*}*/

/*.profile-stats {*/
/*  display: flex;*/
/*  width: 100%;*/
/*  max-width: 800px;*/
/*  margin-top: 20px;*/
/*  background: black;*/
/*}*/

/*.stat {*/
/*  flex: 1;*/
/*  text-align: center;*/
/*  padding: 1px;*/
/*  border: 3px solid black;*/
/*  color: white;*/
/*}*/

/*.stat h1 {*/
/*  font-size: 24px;*/
/*  margin-bottom: 5px;*/
/*}*/

/*.profile-actions {*/
/*  margin-top: 20px;*/
/*}*/

/*.profile-actions button {*/
/*  padding: 10px 20px;*/
/*  background-color: #000;*/
/*  color: #fff;*/
/*  border: none;*/
/*  cursor: pointer;*/
/*}*/

/*.text-decoration{*/
/*  border: 1px black solid;*/
/*  border-radius: 5px;*/
/*  background: black;*/
/*  color: white;*/
/*  max-width: 180px;*/
/*  padding: 10px;*/
/*}*/

/*.profile-information{*/
/*  display: flex;*/
/*  flex-direction: column;*/
/*}*/

</style>