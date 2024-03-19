<template>
  <navBar></navBar>
  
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

    <router-link  to="editProfile" class="editBtn">Edit Profile</router-link>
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
  background-repeat: repeat;
  background-size: 1200px;

}

.profile-header {
  display: flex;
  flex-direction: row;
  width: 100%;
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

.editBtn{
  text-decoration: none;
  color: white;
  border: 2px black solid;
  border-radius: 5px;
  background: black;
  padding: 0 30px;
  margin: 30px 0;
}


/* Responsiveness */

@media screen and (max-width: 600px) {



  .profile-page{
    height: 700px;
  }

.profile-header{
  display: flex;
  flex-flow: column nowrap;

}

  .profile-image img{
    width: 150px;
    height: 150px;
    margin-bottom: 20px;

  }

  .profile-stats{
    display: flex;
    flex-flow: column nowrap;
  }
  .stat{
    margin-bottom: 5px;
  }

  .editBtn{
    margin: 0;
  }

}

@media screen and (min-width: 601px ) and (max-width: 870px){

  .profile-header img{
    width: 200px;
    height: 200px;

  }

  .text-decoration{
    width: 150px;
  }
}





</style>