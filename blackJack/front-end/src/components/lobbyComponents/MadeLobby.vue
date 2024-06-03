<template>
  <div v-if="lobbyMade === true">
    <div class="member-section">
      <h1>Lobby name: {{ this.yourLobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="member in this.members" :key="member.id" class="member">
          {{ member.displayName }}<span v-if="member.id === this.lobbyMaker.id"> (host)</span>
<!--          <button v-if="member.id !== this.lobbyMaker.id" @click="removeMember(member.id)" class="delete-button">❌</button>-->
        </li>
        <li v-if="friendAccount">{{this.friendAccount.displayName }}<span v-if="this.friendAccount === this.lobbyMaker"> (host)</span></li>
      </ul>
      <i @click="openFriendsPopup(true)" class="bi bi-plus-square"></i>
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
      newMembers: [],
      gameStarted: null,
      lobbyMade:true,
      currentAccount: null,
      friendAccount: null,
      lobbyMaker: this.yourLobby ? this.yourLobby.lobbyMaker : null,
    };
  },
  async created() {
    this.members = await this.lobbyAdaptor.getLobbyMembers(this.yourLobby.id)


    const accountInfoString = sessionStorage.getItem('token_ACC');
    const accountInfo = JSON.parse(accountInfoString);
    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);
    this.friends = this.currentAccount.friends;


    this.notificationService.subscribe("addedMembers", this.listenToMemberChange)
    this.memberDisplay()
    console.log("MEMBERS: ", this.members)
    console.log("LOBBY MAKER: ", this.yourLobby.lobbyMaker)
  },
  methods: {

    startTable(){
      this.$router.push("/play")

    },
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    // rachid edited
    async inviteFriend(friend) {
      try {
        await this.accountAdaptor.asyncInvite(this.currentAccount.id, friend.id, this.lobbyId);

        this.selectedSlot = null;
      } catch (error) {
        console.error('Error inviting friend:', error);
      }
    },
    // listen to addMembers change
    async listenToMemberChange(){
      const updatedLobby = await this.lobbyAdaptor.asyncFindById(this.yourLobby.id);
      this.$emit('update-lobby', updatedLobby);
      console.log("NOTI LOBBY: ", updatedLobby)
      console.log("UPDATED LOBBY MEMBER CHANGE: ", updatedLobby.members)
    },

    deleteLobby(newValue) {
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
    async memberDisplay(){
      // rachid - temporary fix for lobby members
      const friendAccountId = this.members[1]
      if (friendAccountId){
        this.friendAccount = await this.accountAdaptor.asyncFindById(friendAccountId)

        this.newMembers.push(this.friendAccount)
      }
      console.log("FRINED ACCOUNT: ", this.friendAccount)
    }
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
  margin-bottom: 5%;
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
  width: 50px;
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

.bi-plus-square{
  cursor: pointer;
  font-size: 25px;
}
</style>