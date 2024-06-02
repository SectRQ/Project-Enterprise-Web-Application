<template>
  <div v-if="lobbyMade === true">
    <div class="member-section">
      <h1>Lobby name: {{ this.yourLobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li>
          <div v-for="member in this.yourLobby.members" :key="member.id" class="member">
            {{ member.displayName }}<span v-if="member.id === this.lobbyMaker"> (host)</span>
            <button v-if="member.id !== this.lobbyMaker" @click="removeMember(member.id)" class="delete-button">❌</button>
          </div>
        </li>
      </ul>
      <button @click="openFriendsPopup(true)" class="add-button">+</button>
    </div>
    <button @click="deleteLobby(true)" class="delete-lobby-button">Delete Lobby</button>
    <button @click="startTable" class="green-button">start game</button>

  </div>
  <!-- Popup for inviting friends -->
  <div class="popup-overlay" v-if="selectedSlot !== null">
    <div class="popup">
      <h3>Invite Friends</h3>
      <ul class="friend-list">
        <li v-for="friend in friends" :key="friend.id" class="friend">
          {{ friend.displayName }}
          <button @click="inviteFriend(friend)" class="invite-button">Invite</button>
        </li>
      </ul>
      <button @click="selectedSlot = null" class="close-button">Close</button>
    </div>
  </div>

  <BlackJackComponentMultiplayer v-if="gameStarted === true && lobbyMade === false"></BlackJackComponentMultiplayer>
</template>

<script>
import BlackJackComponentMultiplayer from "@/components/game/BlackJackComponentMultiplayer.vue";

export default {
  components: {BlackJackComponentMultiplayer},
  inject: ['accountAdaptor', 'lobbyAdaptor', 'notificationService'],
  emits: ['update-lobby','delete-Lobby'],
  props: {yourLobby: Object},
  data() {
    return {
      lobbyId: sessionStorage.getItem("idLobby"),
      selectedSlot: null,
      friends: [],
      members: [],
      gameStarted: null,
      lobbyMade:true,
      currentAccount: null,
      lobbyMaker: this.yourLobby ? this.yourLobby.lobbyMaker : null
    };
  },
  async created() {

    const accountInfoString = sessionStorage.getItem('token_ACC');

    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    // Access the id property of the account information object
    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);
    this.friends = this.currentAccount.friends;

    // this.yourLobby = JSON.parse(this.lobbyData)
    console.log("MEMBERS: ", this.yourLobby.members)
    console.log("LOBBY MAKER: ", this.yourLobby.lobbyMaker)

  },
  methods: {

    startTable(){
      this.$router.push("/multiplayer")

    },
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    // rachid edited
    async inviteFriend(friend) {
      try {
        let updatedLobby = await this.accountAdaptor.asyncInvite(this.currentAccount.id, friend.id, this.lobbyId);


        if (!updatedLobby || typeof updatedLobby !== 'object') {
          throw new Error('Invalid lobby data returned');
        }

        this.$emit('update-lobby', updatedLobby.members);
        this.selectedSlot = null;
      } catch (error) {
        console.error('Error inviting friend:', error);
      }
    }, deleteLobby(newValue) {
      this.$emit('delete-Lobby',newValue);
      this.lobbyAdaptor.asyncDeleteById(this.lobbyId);
      sessionStorage.setItem('idLobby',null);
      sessionStorage.setItem('LobbyData',null);



    },
    removeMember(index) {
      this.lobbyAdaptor.asyncRemoveMember(sessionStorage.getItem("idLobby"), index);
      this.yourLobby.members.splice(index, 1);
    },
    // rachid added
    // async updateLobby() {
    //   // Fetch the updated lobby data from the server
    //   const updatedLobby = await this.lobbyAdaptor.asyncFindById(this.lobbyId);
    //   // Update the lobby state
    //   this.yourLobby.members = updatedLobby.members;
    //   this.$emit('update-lobby', updatedLobby);
    //
    // }
  }
};
</script>
<style scoped>
.member-list {
  color: white;
  list-style-type: none;
  padding: 0;
}

.member {
  color: white;
  margin-bottom: 8px;
  font-size: 18px;
  position: relative;
}

.delete-button {
  position: absolute;
  /*right: 0;*/
  top: 0;
  background-color: transparent;
  border: none;
  color: #fff;
  font-size: 16px;
  cursor: pointer;
}
.delete-lobby-button{
  color: white;
  font-size: 15px;
  margin: 10px;
  background-color: darkred;
  border: 1px solid black;
  width: 100px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
}

.friend-list {
  list-style-type: none;
  padding: 0;
}

.friend {
  margin-bottom: 8px;
  font-size: 18px;
  position: relative;
}

.invite-button {
  background-color: #f00; /* Red color */
  color: #fff;
  border: none;
  border-radius: 50%;
  width: 30px;
  height: 30px;
  font-size: 20px;
  cursor: pointer;
  margin-left: 10px;
}

.green-button {
  color: white;
  font-size: 15px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 100px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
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
}

.close-button {
  background-color: #f00; /* Red color */
  color: #fff;
  border: none;
  border-radius: 5px;
  padding: 10px 20px;
  margin-top: 20px;
  cursor: pointer;
}

.add-button {
  background-color: #000; /* Black color */
  color: #fff;
  border: none;
  border-radius: 50%;
  width: 30px;
  height: 30px;
  font-size: 20px;
  cursor: pointer;
  margin-right: 10px;
}
</style>