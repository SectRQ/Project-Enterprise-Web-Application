<!--<template>-->
<!--  <navBar></navBar>-->
<!--  <div class="profile-page">-->
<!--    <div class="profile-container">-->
<!--      <div class="profile-header">-->
<!--        <div class="profile-image">-->
<!--          <img :src="profilePictureUrl" alt="Profile image">-->

<!--          <form @submit.prevent="updateProfile">-->
<!--            &lt;!&ndash; ... &ndash;&gt;-->
<!--            <input type="file" @change="onFileChange">-->
<!--            <button type="submit">Updata image</button>-->

<!--            &lt;!&ndash; ... &ndash;&gt;-->
<!--          </form>-->
<!--        </div>-->
<!--        <div class="profile-information">-->
<!--          <h2 class="username">{{ this.displayName }}</h2>-->
<!--          <p class="user-detail">{{ this.email }}</p>-->
<!--        </div>-->
<!--      </div>-->
<!--      <div class="profile-stats">-->
<!--        <div class="stat">-->
<!--          <p>Matches won</p>-->
<!--          <h3>{{ this.matchesWon }}</h3>-->
<!--        </div>-->
<!--        <div class="stat">-->
<!--          <p>Credits</p>-->
<!--          <h3>${{ this.credits }}</h3>-->
<!--        </div>-->
<!--        <div class="stat">-->
<!--          <p>Total Games Played</p>-->
<!--          <h3>{{ this.totalGamesPlayed }}</h3>-->
<!--        </div>-->
<!--      </div>-->
<!--      <button class="saveData">Save</button>-->
<!--    </div>-->
<!--  </div>-->
<!--  <form @submit.prevent="updateEmail">-->
<!--    <input class="changeEmail" type="email" v-model="newEmail" required>-->
<!--    <button type="submit">Update Email</button>-->
<!--  </form>-->
<!--  &lt;!&ndash;  <form @submit.prevent="updateEmail">&ndash;&gt;-->
<!--  &lt;!&ndash;    <input class="changeEmail" type="email" v-model="newEmail" required>&ndash;&gt;-->
<!--  &lt;!&ndash;    <button type="submit">Update Email</button>&ndash;&gt;-->
<!--  &lt;!&ndash;  </form>&ndash;&gt;-->
<!--</template>-->
<template>
  <navBar></navBar>
  <article class="total">
    <div class="profile-page">
      <!--      <img :src="profilePictureUrl" alt="Profile image" class="round-image">-->

      <img :src="profilePictureUrl" alt="Profile image" class="round-image" @click="triggerFileInput">
      <input type="file" @change="onFileChange" ref="fileInput" style="display: none">
      <!--      <form @submit.prevent="updateProfile">-->
      <!--        <input type="file" @change="onFileChange" ref="fileInput">-->
      <!--      </form>-->

    </div>
    <div class="profile-container">
      <div class="profile-header">

      </div>
      <div class="profile-information">
        <h2 class="username">
          <img class="editIcon" src="@/assets/edit.png" alt="Edit icon" @click="editingName = !editingName"/>
          <span v-if="!editingName">Name: {{ this.displayName }}</span>
          <input v-else type="text" v-model="displayName" @blur="editingName = false; updateName()"/>
        </h2>
        <h2 class="user-detail">Mail: {{ this.email }}</h2>


        <h2 class="age">
          <img class="editIcon" src="@/assets/edit.png" alt="Coin icon" @click="editingAge = !editingAge"/>
          <span v-if="!editingAge" @click="editingAge = true">Age: {{ this.age }}</span>
          <input v-else type="number" v-model="age" @blur="editingAge = false; updateAge()" required>
        </h2>

        <div class="optionBar" style="display: flex; align-items: center;">
          <h3 class="country">Country</h3>
          <select class="selected" v-model="selectedCountry" @change="updateCountry">
            <option v-for="country in countries" :value="country.code" :key="country.code">
              {{ country.code }}
            </option>
          </select>
        </div>
<!--        <h3 class="country">Country</h3>-->
<!--        <div class="optionBar">-->
<!--        <select class="selected" v-model="selectedCountry" @change="updateCountry">-->
<!--          <option v-for="country in countries" :value="country.code" :key="country.code">-->
<!--           {{ country.code }}-->
<!--          </option>-->
<!--        </select>-->
<!--        </div>-->
      </div>
      <div class="profile-stats">
        <div class="stat">
          <p>Matches won</p>
          <h3>{{ this.matchesWon }}</h3>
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
    <!--    <form @submit.prevent="updateEmail">-->
    <!--      <input class="changeEmail" type="email" v-model="newEmail" required>-->
    <!--      <button type="submit">Update Email</button>-->
    <!--    </form>-->

  </article>
  <!--  <form @submit.prevent="updateEmail">-->
  <!--    <input class="changeEmail" type="email" v-model="newEmail" required>-->
  <!--    <button type="submit">Update Email</button>-->
  <!--  </form>-->


</template>

<script>
import navBar from "@/components/NavBar.vue";
import {accountAdaptor} from "@/services/accountAdaptor";
import axios from "axios";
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
      matchesWon: 0,
      credits: 0,
      totalGamesPlayed: 0,
      newEmail: '',
      profilePicture: null,  // Default image
      selectedFile: null,
      editingName: false,
      age: 0,
      editingAge: false,
      selectedCountry: null,
      countries: [
        {code: 'TR'},
        {code: 'US'},
        {code: 'UK'},
        {code: 'DE'},
        {code: 'FR'},
        {code: 'ES'},
        {code: 'IT'},
        {code: 'RU'},
        {code: 'JP'},
        {code: 'CN'},
        {code: 'BR'},
        {code: 'CA'},
        {code: 'AU'},
        {code: 'IN'},
        {code: 'KR'},
        {code: 'MX'},
        {code: 'ID'},
        {code: 'NL'},
        {code: 'SA'},
        {code: 'SE'},
        {code: 'CH'},
      ]
    };
  },
  mounted() {
    this.fetchUserProfile();
  },
  methods: {
    triggerFileInput() {
      this.$refs.fileInput.click();
    },
    async fetchUserProfile() {
      try {
        const accountInfoString = sessionStorage.getItem('token_ACC');

        // Parse the JSON string into a JavaScript object to use the info
        const accountInfo = JSON.parse(accountInfoString);

        // Access the id property of the account information object
        this.userId = accountInfo.id;
        this.email = accountInfo.email;
        this.displayName = accountInfo.displayName;
        this.age = accountInfo.age;
        this.selectedCountry = accountInfo.country;

        //Get the account information from the backend
        const account = await this.sessionService.fetchUserProfile(this.userId);
        // access the gamesWon, credits and totalGamesPlayed properties of the account information object
        this.matchesWon = account.matchesWon;
        this.credits = account.credits;
        this.totalGamesPlayed = account.totalGamesPlayed;
        this.profilePicture = account.profilePicture; // Set the base64 string

        this.authenticatedUser = account;

        console.log("user: ", this.authenticatedUser)

        // this.authenticatedUser = await this.sessionService.fetchUserProfile(this.userId);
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
    },
    async updateName() {
      try {
        const updatedUser = await this.sessionService.updateName(this.userId, this.displayName);
        // Update the displayName with the updated user profile
        this.displayName = updatedUser.displayName;
      } catch (error) {
        console.error('Error updating name:', error);
      }
    },
    // onFileChange(e) {
    //   this.selectedFile = e.target.files[0];
    //   this.profilePicture = URL.createObjectURL(this.selectedFile);
    // },
    onFileChange(e) {
      this.selectedFile = e.target.files[0];
      this.profilePicture = URL.createObjectURL(this.selectedFile);
      this.updateProfile(); // Call the updateProfile method immediately after file selection
    },
    async updateProfile() {
      try {
        await this.sessionService.updateProfilePicture(this.userId, this.selectedFile);
        // Clear the selectedFile field
        this.selectedFile = null;
        // Fetch the user's profile data again to update the authenticatedUser object
        await this.fetchUserProfile();
      } catch (error) {
        console.error('Error updating profile picture:', error);
      }
    },
    async updateAge() {
      try {
        const response = await this.sessionService.updateAge(this.userId, this.age);
        // Update the age in the frontend
        this.age = response.age;
      } catch (error) {
        console.error('Error updating age:', error);
      }
    },
    async updateCountry() {
      try {
        // Send the selected country to the server
        await this.sessionService.updateCountry(this.userId, this.selectedCountry);
      } catch (error) {
        console.error('Error updating country:', error);
      }
    }
  },
  computed: {
    profilePictureUrl() {
      return `data:image/png;base64,${this.profilePicture}`;
    }
  }



  // onFileChange(e) {
  //   const file = e.target.files[0];
  //   this.profilePicture = URL.createObjectURL(file);
  // },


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
</script>


<style scoped>

.selected{
  width: 27em;
  height: 30px;
  border-radius: 5px;
  background-color: darkolivegreen;
  color: white;
  font-size: 20px;
  margin-left: 10px;
}
.optionBar {
  margin-top: 3%;
width: 60%;
  height: 20%;
}
.editIcon {
  margin-bottom: 7px;
  width: 28px;
  height: 30px;
  margin-right: 10px;
}

.profile-header {
  font-size: 25px;
  color: white;
  margin-left: 30em;
  margin-top: 10em;
}

.profile-information {
  font-size: 25px;
  color: white;
  margin-left: 25em;
  margin-top: 14em;
  display: grid;
  grid-template-columns: repeat(2, 1fr); /* adjust as needed */
}

.profile-stats {
  justify-content: center;
  align-items: center; /* vertically aligns the grid items */
  margin-top: 10em;
  display: grid;
  grid-template-columns: repeat(3, 1fr); /* adjust as needed */
  font-size: 20px;
  color: white;
}

.stat {
  background-color: darkolivegreen;
  padding: 1em;
  border-radius: 5px;
  text-align: center;
  width: 50%;
  margin: auto; /* centers the div in its grid cell */
}

.profile-page {
  /* other styles... */
  background-image: v-bind(profilePictureUrl);
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  border-radius: 50%;
}


.round-image {
  position: absolute;
  top: 10%; /* adjust as needed */
  left: 10%; /* adjust as needed */
  width: 20%;
  border-radius: 50%;
}

.profile-page::before {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 35%; /* covers only top half of the page */
  background-image: url("../assets/img.png");
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center; /* centers the background image */
  z-index: -1; /* ensure the background is behind the content */
}

.changeEmail {
  margin-top: 30em;
  margin-left: 300px;
  width: 50%;
}

.changeEmail {
  margin-bottom: 90px;
  margin-left: 300px;
  width: 50%;
}


</style>
