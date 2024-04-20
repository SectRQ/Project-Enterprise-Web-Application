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
          <h2 class="username">{{ this.displayName }}</h2>
          <p class="user-detail">{{ this.email }}</p>
        </div>
      </div>
      <div class="profile-stats">
        <div class="stat">
          <p>Matches won</p>
          <h3>{{ this.gamesWon}}</h3>
        </div>
        <div class="stat">
          <p>Credits</p>
          <h3>${{ this.credits }}</h3>
        </div>
        <div class="stat">
          <p>Total Games Played</p>
          <h3>{{ this.totalGamesPlayed }}</h3>
        </div>
      </div>
      <button class="saveData">Save</button>
    </div>
  </div>
  <form @submit.prevent="updateEmail">
    <input class="changeEmail" type="email" v-model="newEmail" required>
    <button type="submit">Update Email</button>
  </form>
<!--  <form @submit.prevent="updateEmail">-->
<!--    <input class="changeEmail" type="email" v-model="newEmail" required>-->
<!--    <button type="submit">Update Email</button>-->
<!--  </form>-->
</template>
<script>
import navBar from "@/components/NavBar.vue";
import {accountAdaptor} from "@/services/accountAdaptor";
// import axios from "axios";
export default {
  components: {navBar},
  inject: ['sessionService'],
  name: "ProfilePage",
  data() {
    return {
      authenticatedUser: null,
      email: null,
      displayName: null,
      gamesWon: 0,
      credits: 0,
      totalGamesPlayed: 0,
      newEmail: ''
    };
  },
  mounted() {
    this.fetchUserProfile();
  },
  methods: {
    async fetchUserProfile() {
      try {
        const accountInfoString = sessionStorage.getItem('token_ACC');

        // Parse the JSON string into a JavaScript object to use the info
        const accountInfo = JSON.parse(accountInfoString);

        // Access the id property of the account information object
        this.userId = accountInfo.id;
        this.email = accountInfo.email;
        this.displayName = accountInfo.displayName;

        this.authenticatedUser = await this.sessionService.fetchUserProfile(this.userId);
        console.log("user: ", this.authenticatedUser)
      } catch (error) {
        console.error('Error fetching user profile:', error);
      }
    },
    async updateEmail() {
      try {
        const response = await this.sessionService.updateMailProfile(this.userId, this.newEmail);

        // Update the email in the frontend
        this.email = this.newEmail;

        // Clear the newEmail field
        this.newEmail = '';
      } catch (error) {
        console.error('Error updating email:', error);
      }
    }
    // async updateEmail() {
    //   try {
    //     const response = await axios.put(`http://localhost:8085/authentication/updateEmail/${this.userId}`, {
    //       email: this.newEmail
    //     });
    //
    //     // Update the email in the frontend
    //     this.email = this.newEmail;
    //
    //     // Clear the newEmail field
    //     this.newEmail = '';
    //   } catch (error) {
    //     console.error('Error updating email:', error);
    //   }
    // }
  }
}
</script>
<style scoped>
.changeEmail{
  margin-bottom: 90px;
  margin-left: 300px;
  width: 50%;
}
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
