<template>
  <navBar></navBar>
  <div class="profile-page">
    <div class="profile-container">
      <div class="profile-header">
        <div class="profile-image">
<!--          <img :src="loggedInUser.profilePicture" alt="Profile image">-->
          <img src="/flags/belgium.png" alt="Profile image">
        </div>
        <div class="profile-information">
<!--          Displayname-->
          <h2 class="username">{}}</h2>
<!--          Email-->
          <p class="user-detail">{}</p>
        </div>
      </div>
      <div class="profile-stats">
        <div class="stat">
          <p>Matches won</p>
<!--          Gameswon-->
          <h3>{}</h3>
        </div>
        <div class="stat">
          <p>Credits</p>
          <!--Credits-->

          <h3>${}</h3>
        </div>
        <div class="stat">
          <p>Total Games Played</p>
          <!--Total Games Playe-->
          <h3>{}</h3>
        </div>
      </div>
      <button class="saveData">Save</button>
    </div>
  </div>
</template>
<script>
import navBar from "@/components/NavBar.vue";
import { accountAdaptor } from "@/services/accountAdaptor";

export default {
  components: {navBar},

  name: "ProfilePage",
  data() {
    return {

    };
  },
  async created() {

  }
}
</script>
<style scoped>
.profile-page {
  padding: 20px;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-image: url("../assets/achtergrond.jpg");
  background-repeat: repeat;
  background-size: 0px;
}
.profile-container {
  width: 100%;
  max-width: 960px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}
.profile-header {
  display: flex;
  background-color: #4CAF50;
  color: white;
  padding: 20px;
  align-items: center;
}
.profile-image img {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  border: 4px solid white;
  object-fit: cover;
}
.profile-information {
  margin-left: 20px;
}
.username {
  margin: 0;
  font-size: 1.5em;
}
.user-detail {
  margin: 5px 0;
  font-size: 1em;
}
.profile-stats {
  display: flex;
  background: #f0f0f0;
  padding: 20px;
}
.stat {
  flex: 1;
  text-align: center;
}
.stat h3 {
  margin: 0;
  color: #4CAF50;
  font-size: 1.5em;
}
.editBtn {
  display: block;
  width: 100%;
  padding: 15px;
  text-align: center;
  background-color: #4CAF50;
  color: white;
  border: none;
  font-size: 1.1em;
  cursor: pointer;
  transition: background-color 0.3s;
}
.editBtn:hover {
  background-color: #367c39;
}
@media (max-width: 768px) {
  .profile-header {
    flex-direction: column;
    text-align: center;
  }
  .profile-image img {
    margin-bottom: 15px;
  }
  .profile-information {
    margin-left: 0;
  }
}
@media (max-width: 480px) {
  .profile-stats {
    flex-direction: column;
  }
  .stat {
    padding: 10px 0;
  }
}
</style>
