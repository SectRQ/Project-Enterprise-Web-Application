<template>
  <article class="total">
    <div class="profile-page">

      <img :src="profilePicture ? `data:image/png;base64,${profilePicture}` : require('@/assets/defaultNPC.png')"
           alt="Profile image" class="round-image" @click="triggerFileInput">
      <input type="file" @change="onFileChange" ref="fileInput" style="display: none">

    </div>
    <div class="profile-container">
      <div class="profile-header">

      </div>
      <div class="delete-container">
        <button @click="deleteProfile(true)" class="delete-profile-btn">Delete profile</button>

        <!--         Popup for Deleting profile -->
        <div class="popup-overlay" v-if="showDeleteModal !== false">
          <div class="popup">
            <h3 class="verwijder-warning">Are you sure you want to delete your profile?</h3>
            <div class="verwijder-buttons">
              <button @click="confirmDelete" class="confirm-delete-btn">Yes, delete</button>
              <button @click="showDeleteModal = false" class="cancel-btn">Cancel</button>
            </div>
          </div>
        </div>


        <article class="verwijderd-popup">
          <!-- andere template code -->
          <div v-if="profileDeleted" class="success-message">
            Your profile has been successfully deleted
          </div>
          <!-- andere template code -->
        </article>

      </div>
      <div class="profile-information">
        <h2 class="username">
          <img class="editIcon" src="../../assets/edit.png" alt="Edit icon" @click="editingName = !editingName"/>
          <span v-if="!editingName">Name: {{ this.displayName }}</span>
          <input v-else type="text" v-model="displayName" @blur="editingName = false; updateName()"/>
        </h2>
        <h2 class="email user-detail">Mail: {{ this.email }}</h2>

        <div class="optionBar" style="display: flex; align-items: center;">
          <h3 class="country">Country</h3>

          <select v-model="selectedCountry" @change="updateCountry" class="selected">
            <option v-for="country in countries">{{ country.code }}</option>
          </select>

        </div>

      </div>


      <!--      <div class="delete-container">-->
      <!--        <button @click="showDeleteModal = true" class="delete-profile-btn">Je profiel verwijderen</button>-->
      <!--      </div>-->
      <!--      <div v-if="showDeleteModal" class="modal-overlay">-->
      <!--        <div class="modal">-->
      <!--          <h3>Weet je zeker dat je je profiel wilt verwijderen?</h3>-->
      <!--          <button @click="confirmDelete" class="confirm-delete-btn">Ja, verwijder</button>-->
      <!--          <button @click="showDeleteModal = false" class="cancel-btn">Annuleren</button>-->
      <!--        </div>-->
      <!--      </div>-->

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
// import axios from "axios";
import {router} from "@/router";

export default {
  inject: ['sessionService', 'accountAdaptor'],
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
      profilePicture: null,
      selectedFile: null,
      editingName: false,
      age: 0,
      editingAge: false,
      accountCreationDate: null,
      selectedCountry: null,
      userId: null,
      profileDeleted: false,


      showDeleteModal: false,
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
      ],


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
        this.accountCreationDate = account.accountCreationDate;

        this.authenticatedUser = account;

        console.log("user: ", this.authenticatedUser)

        // this.authenticatedUser = await this.sessionService.fetchUserProfile(this.userId);
        console.log("user: ", this.authenticatedUser)
      } catch (error) {
        console.error('Error fetching user profile:', error);
      }
    },
    async updateName() {
      try {
        await this.accountAdaptor.updateName(this.userId, this.displayName);
        // Update the displayName with the displayName property of the updated user profile

        // Get the account info from the session storage
        const accountInfoString = sessionStorage.getItem('token_ACC');
        const accountInfo = JSON.parse(accountInfoString);

        // Update the displayName in the account info
        accountInfo.displayName = this.displayName;

        // Store the updated account info back in the session storage
        sessionStorage.setItem('token_ACC', JSON.stringify(accountInfo));
      } catch (error) {
        console.error('Error updating name:', error);
      }
    },
    onFileChange(e) {
      this.selectedFile = e.target.files[0];
      this.profilePicture = URL.createObjectURL(this.selectedFile);
      this.updateProfile(); // Call the updateProfile method immediately after file selection
    },
    async updateProfile() {
      try {
        // Get the token from the session storage
        const accountInfoString = sessionStorage.getItem('token_ACC');
        const accountInfo = JSON.parse(accountInfoString);
        const token = accountInfo.token;

        await this.accountAdaptor.updateProfilePicture(this.userId, this.selectedFile, token);
        // Clear the selectedFile field
        this.selectedFile = null;
        // Fetch the user's profile data again to update the authenticatedUser object
        await this.fetchUserProfile();
      } catch (error) {
        console.error('Error updating profile picture:', error);
      }
    },
    async updateCountry() {
      try {
        await this.accountAdaptor.updateCountry(this.userId, this.selectedCountry);

        // Get the account info from the session storage
        const accountInfoString = sessionStorage.getItem('token_ACC');
        const accountInfo = JSON.parse(accountInfoString);

        // Update the country in the account info
        accountInfo.country = this.selectedCountry;

        // Store the updated account info back in the session storage
        sessionStorage.setItem('token_ACC', JSON.stringify(accountInfo));
      } catch (error) {
        console.error('Error updating country:', error);
      }
    },


    /**
     * Delete profile pop-up method
     */
    deleteProfile(slot) {
      this.showDeleteModal = slot;
    },
    async confirmDelete() {
      this.showDeleteModal = false;
      try {
        await this.accountAdaptor.asyncDeleteById(this.userId);
        console.log("Profiel verwijderd.");
        this.profileDeleted = true;  // Zet profileDeleted op true
        setTimeout(() => {
          router.push("/home");
        }, 2000);  // Wacht 2 seconden voordat je naar de home pagina gaat
      } catch (error) {
        console.error('Error bij het verwijderen van profiel:', error);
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
  },
}
</script>


<style scoped>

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
  margin-top: 10em;
}

.profile-information {
  font-size: 25px;
  color: white;
  margin-left: 25em;
  margin-top: 10px;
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
  /* other styles... */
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
  margin: 10px 13px;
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

@media screen and (max-width: 1600px) {
  .profile-information {
    margin-left: 17em;
    margin-top: 30em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);

  }
}

@media screen and (min-width: 1400px) {
  .profile-information {
    margin-left: 7em;
    margin-top: 4em;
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
    margin-left: 7em;
    margin-top: 5em;
    grid-gap: 20px;
    grid-template-columns: repeat(2, 1fr);
  }

  .profile-page::before {
    width: 140%;
  }
}

@media screen and (max-width: 1200px) {
  .profile-information {
    margin-left: 15em;
    margin-top: 3em;
    grid-gap: 20px;
    grid-template-columns: repeat(1, 1fr);

  }
}

@media screen and (max-width: 768px) {
  .profile-information {
    grid-template-columns: 1fr;
    margin-left: 12em;
    margin-top: 4em;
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
    font-size: 53px;
  }

  .email.user-detail {
    font-size: 53px;
  }

  .country {
    font-size: 53px;
  }

  .stat {
    margin-right: 140px;
    width: 17em;
    font-size: 35px;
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
    font-size: 9px;
  }

  .email {
    font-size: 20px;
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
      margin-top: 10em;
      margin-bottom: 4em;
      margin-left: 30em;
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
