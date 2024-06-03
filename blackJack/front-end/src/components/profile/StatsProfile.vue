<template>
  <navBar></navBar>
  <article class="total">
    <div class="profile-page">

      <img :src="profilePicture ? `data:image/png;base64,${profilePicture}` : require('@/assets/defaultNPC.png')"
           alt="Profile image" class="round-image">
      <!--      <input type="file" @change="onFileChange" ref="fileInput" style="display: none">-->

    </div>
    <!--Friend request add    -->

    <div class="profile-container">
      <div class="profile-header">
      </div>
      <div class="profile-information">
        <h2 class="username">
          <span v-if="!editingName">Name: {{ this.displayName }}</span>
          <!--          <input v-else type="text" v-model="displayName" @blur="editingName = false; updateName()"/>-->
        </h2>
        <h2 class="user-detail">Mail: {{ this.email }}</h2>


        <div class="optionBar" style="display: flex; align-items: center;">
          <h3 class="country">Country</h3>
          <!--          <select class="selected" v-model="selectedCountry" @change="updateCountry">-->
          <!--            <option v-for="country in countries" :value="country.code" :key="country.code">-->
          <!--              {{ country.code }}-->
          <!--            </option>-->
          <!--          </select>-->
          <span class="selected"> {{ this.selectedCountry }} </span>
        </div>
        <!--        <button class="add-friend-btn" @click="friendRequest">-->
        <!--          Voeg toe als vriend-->
        <!--        </button>-->
        <div>
          <button v-if="!areFriends && ownProfile == false" class="add-friend-btn" @click="addFriend">Add Friend
          </button>
          <button v-else-if="areFriends && ownProfile == false" class="remove-friend-btn" @click="removeFriend">Remove
            Friend
          </button>
        </div>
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
        <div class="stat">
          <p>Created at:</p>
          <h2 class="account-created">{{ this.accountCreationDate }}</h2>
        </div>
      </div>
    </div>


  </article>


</template>

<script>
import navBar from "@/components/NavBar.vue";


export default {
  components: {navBar},
  inject: ['sessionService', 'notificationService', 'accountAdaptor'],
  name: "StatsProfile",
  data() {
    return {
      userId: this.$route.params.id,
      email: null,
      displayName: null,
      matchesWon: 0,
      credits: 0,
      totalGamesPlayed: 0,
      newEmail: '',
      profilePicture: null,
      selectedFile: null,
      editingName: false,
      age: 0,
      editingAge: false,
      selectedCountry: null,
      countries: null,
      accountCreationDate: null,
      areFriends: false,
      ownProfile: false,
    };
  },

  mounted() {
    this.fetchUserProfile();
  },
  async created() {
    await this.checkFriendship();
    // this.setAccount()
  },
  methods: {
    async checkFriendship() {

      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);

      // Access the id property of the account information object
      this.accountId = accountInfo.id;

      const friendId = this.userId; // define your friend ID

      if (this.accountId == friendId) {
        this.ownProfile = true;
      } else {
        this.ownProfile = false;
      }

      const result = await this.accountAdaptor.asyncHasFriend(this.accountId, friendId);
      if (result === true) {
        console.log("Zijn vrienden");
        this.areFriends = true
      } else {
        console.log("Zijn geen vrienden");
        this.areFriends = false
      }
    },
    async removeFriend() {
      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);

      // Access the id property of the account information object
      this.accountId = accountInfo.id;

      const friendId = this.userId; // define your friend ID
      await this.accountAdaptor.asyncRemoveFriend(this.accountId, friendId);
      this.areFriends = false;
    },
    async addFriend() {
      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);

      // Access the id property of the account information object
      this.accountId = accountInfo.id;

      const friendId = this.userId; // define your friend ID
      await this.accountAdaptor.asyncFriendRequest(this.accountId, friendId);
      this.areFriends = true;
    },
    friendRequest() {
      this.notificationService.notify("invite-" + this.userId)
    },

    triggerFileInput() {
      this.$refs.fileInput.click();
    },
    async fetchUserProfile() {
      try {
        const account = await this.sessionService.fetchUserProfile(this.userId);

        // Access the id property of the account information object
        this.email = account.email;
        this.displayName = account.displayName;
        this.age = account.age;
        this.selectedCountry = account.country;


        //Get the account information from the backend
        // access the gamesWon, credits and totalGamesPlayed properties of the account information object
        this.matchesWon = account.matchesWon;
        this.credits = account.credits;
        this.totalGamesPlayed = account.totalGamesPlayed;
        this.profilePicture = account.profilePicture; // Set the base64 string
        this.accountCreationDate = account.accountCreationDate;

        this.authenticatedUser = account;

        console.log("user: ", this.authenticatedUser)

        // this.authenticatedUser = await this.sessionService.fetchUserProfile(this.userId);
        console.log("user: ", this.authenticatedUser)
      } catch (error) {
        console.error('Error fetching user profile:', error);
      }
    },
    // setAccount() {
    //   this.notificationService.unsubscribe("invite")
    //   this.notificationService.subscribe("invite-" + this.userId)
    // }
  },
  computed: {
    profilePictureUrl() {
      return `data:image/png;base64,${this.profilePicture}`;
    }
  }
}
</script>


<style scoped>

.add-friend-btn {
  width: 25%;
  height: 35%;
  margin-left: 10%;
  margin-bottom: 10%;
  background-color: darkolivegreen;
  color: white;

}

.selected {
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
  margin-top: 22em;
}

.profile-information {
  font-size: 25px;
  color: white;
  margin-left: 25em;
  margin-top: 4em;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
}

.profile-stats {
  justify-content: center;
  align-items: center;
  margin-top: 10em;
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  grid-gap: 10px;
  font-size: 20px;
  color: white;

}

.stat {
  background-color: darkolivegreen;
  padding: 1.3em;
  border-radius: 5px;
  text-align: center;
  margin: auto auto auto 8em;
  width: 55%;
  height: 85%;
}

.profile-page {
  background-image: v-bind(profilePictureUrl);
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  border-radius: 50%;
}


.round-image {
  position: absolute;
  top: 10%;
  left: 10%;
  width: 20%;
  border-radius: 50%;
}

.profile-page::before {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 35%;
  background-image: url("../../assets/img.png");
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  z-index: -1;
}
.remove-friend-btn {
  width: 35%;
  height: 45%;
  margin-left: 10%;
  margin-bottom: 10%;
  background-color: darkred;
  color: white;
}

@media screen and (max-width: 1600px) {
  .profile-information {
    margin-left: 17em;
    margin-top: 30em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);

  }
}


@media screen and (min-width: 1600px) {
  .profile-information {
    margin-left: 15em;
    margin-top: 8em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);
  }

  .profile-stats {
    margin-top: 6em;
    margin-bottom: 4em;
    grid-gap: 2px;
    grid-template-columns: repeat(4, 1fr);
  }

}


@media screen and (min-width: 1400px) and (max-width: 1600px) {
  .profile-information {
    margin-left: 7em;
    margin-top: 20em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);
  }

  .profile-stats {
    margin-top: 6em;
    margin-bottom: 4em;
    grid-gap: 2px;
    grid-template-columns: repeat(4, 1fr);
  }
}
@media screen and (min-width: 2000px) {
  .profile-information{
    margin-left: 20em;
    margin-top: 28em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);
  }

  .profile-stats {
    margin-top: 6em;
    margin-bottom: 4em;
    grid-gap: 2px;
    grid-template-columns: repeat(4, 1fr);
  }
}

@media screen and (max-width: 1400px) {
  .profile-information {
    margin-left: 15em;
    margin-top: 10em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);
  }

  .profile-page::before {
    width: 140%;
  }

  .round-image {
    position: absolute;
    top: 10%;
    left: 20%;
    width: 30%;
    border-radius: 50%;
  }

  .profile-stats {
    margin-top: 6em;
    margin-left: 1em;
    margin-bottom: 4em;
    grid-gap: 2px;
    grid-template-columns: repeat(3, 1fr);
  }
}

@media screen and (max-width: 1200px) {
  .profile-information {
    margin-left: 15em;
    margin-top: 23em;
    grid-gap: 10px;
    grid-template-columns: repeat(1, 1fr);
  }
}

@media screen and (max-width: 768px) {
  .profile-information {
    grid-template-columns: 1fr;
    margin-left: 12em;
    margin-top: 23em;
  }

  .profile-stats {
    margin-left: 8em;
    grid-template-columns: repeat(1, 1fr);
    margin-top: 5em;
    grid-gap: 10px;
  }

  .profile-page::before {
    width: 250%;
  }
}

/* For mobile phones: */
@media screen and (max-width: 480px) {
  .profile-information {
    grid-template-columns: 1fr;
    margin-left: 12em;
    margin-top: 10em;
    font-size: 18px;
  }

  .username {
    font-size: 23px;
  }

  .email.user-detail {
    font-size: 23px;
  }

  .country {
    font-size: 23px;
  }

  .stat {
    margin-right: 10em;
  }
}

@media screen and (max-width: 700px) {
  .profile-stats {
    grid-template-columns: repeat(1, 1fr);
    margin-top: 5em;
    grid-gap: 10px;
  }

}

@media screen and (max-width: 1030px) {
  .profile-page::before {
    width: 130%;
  }
}

@media screen and (max-width: 630px) {
  .profile-page::before {
    width: 250%;
  }
}


@media screen and (max-width: 530px) {
  .profile-page::before {
    width: 150%;
  }

  .profile-information {
    margin-top: 30em;
    margin-left: 8em;
    grid-gap: 10px;
    grid-template-columns: repeat(1, 1fr);
  }

  .round-image {
    width: 50%;
  }

  .selected {
    width: 20em;
    height: 30px;
    font-size: 20px;
    margin-left: 10px;
  }

  .delete-container {
    display: flex;
    flex-direction: row;
    height: 200px;
    justify-content: flex-end;
    flex-wrap: nowrap;
    align-items: flex-end;
    padding: 0px 100px;
  }

  .delete-profile-btn {
    background-color: #dc3545;
    color: white;
    border: none;
    padding: 10px 35px;
    cursor: pointer;
    border-radius: 3px;
    margin: 0px 13px;
    font-size: 1.5em;
  }

  .delete-profile-btn:hover {
    background-color: #c82333;
  }

  .popup-overlay {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.5); /* Semi-transparent black overlay */
    display: flex;
    justify-content: center;
    align-items: center;
  }

  .popup {
    background-color: #000; /* Black background */
    padding: 20px;
    border-radius: 10px;
    display: flex;
    flex-direction: column;
    justify-content: space-around;
  }

  .verwijder-buttons {
    display: flex;
    flex-direction: row;
    justify-content: space-around;
  }

  .verwijder-warning {
    color: white;
  }

  .confirm-delete-btn {
    background-color: #f00; /* Red color */
    color: #fff;
    border: none;
    border-radius: 5px;
    padding: 10px 20px;
    margin-top: 20px;
    cursor: pointer;
  }

  .cancel-btn {
    background-color: green;
    color: white;
    border: none;
    border-radius: 5px;
    padding: 10px 20px;
    margin-top: 20px;
    cursor: pointer;
  }


  .success-message {
    position: fixed;
    top: 30%;
    left: 10%;
    width: 80%;
    height: 20%;
    display: flex;
    justify-content: center;
    align-items: center;


    background-color: #d4edda;
    color: #155724;
    border: 1px solid #c3e6cb;
    padding: 50px;
    margin: 50px;
    text-align: center;
    border-radius: 5px;
    font-size: 50px;
  }

  @media screen and (max-width: 400px) {
    .profile-page::before {
      width: 250%;
    }

    .profile-information {
      margin-top: 35em;
      margin-bottom: 4em;
      margin-left: 20em;
      grid-gap: 5em;
    }

    .round-image {
      position: absolute;
      top: 10%;
      left: 50%;
      width: 40%;
      border-radius: 50%;
    }

    .profile-stats {
      margin-top: 5em;
      margin-bottom: 4em;
      margin-left: 21em;
      grid-gap: 2px;
      grid-template-columns: repeat(1, 1fr);
    }
  }
}


</style>
