<template>
  <div>
    <div class="new-lobby-form" v-if="showNewLobbyForm">
      <h5>Add New Lobby:</h5>
      <form>
        <label for="lobbyName">Lobby Name:</label>
        <input type="text" id="lobbyName" v-model="Lobby.name" required>

        <label for="openLobby">Open Lobby:</label>
        <input type="checkbox" id="openLobby" v-model="Lobby.openOrClosed">

        <label for="lobbySize">Lobby Size (2, 3, or 4):</label>
        <input type="number" id="lobbySize" v-model="Lobby.capacity" min="2" max="4" step="1" required>

        <button @click="addNewLobby">Create Lobby</button>
      </form>
    </div>
    <div v-if=!showNewLobbyForm>
    <MadeLobby  :yourLobby="Lobby" @update-lobby="updateLobby" @delete-Lobby="changeToForm"></MadeLobby>
    </div>
  </div>
</template>

<script>
import MadeLobby from "@/components/lobbyComponents/MadeLobby.vue";

export default {
  inject: ['lobbyAdaptor','accountAdaptor'],
  components: {MadeLobby},
  emits:['disableTab'],
  data() {
    return {
      showNewLobbyForm: true,
      Lobby: {name:"", openOrClosed: null, capacity: null, members: []},
      newLobby: null,
      currentAccount:null
    };
  },
  async created() {
    const accountInfoString = sessionStorage.getItem('token_ACC');

    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    // Access the id property of the account information object
    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);
  },

  methods: {
    async addNewLobby() {
      // Save the new lobby
      await this.lobbyAdaptor.asyncSave(this.Lobby);
      await this.lobbyAdaptor.asyncAddMemberToLobby(this.Lobby.id,this.currentAccount.id)
      this.showNewLobbyForm = false;
      sessionStorage.setItem("idLobby", this.Lobby.id);
      this.Lobby = { name: "", openOrClosed: null, capacity: null, members: [] };
      sessionStorage.setItem('joinedLobbyId',false)
      this.$emit("disableTab",true)

    },changeToForm(value){
      //changing to LobbyForm component
      this.showNewLobbyForm=value
    }, updateLobby(updatedLobby) {
      try {


        // Handle the updated lobby here
        console.log('Received updated lobby:', updatedLobby);
        // Optionally, you can update any local state related to the lobby
        for (let i = 0; i < updatedLobby.length; i++) {
        this.Lobby.members[i] = updatedLobby[i];

      }}catch (e){
        console.log(e)
      }
    }
  }

}
</script>


<style scoped>
.new-lobby-form {
  margin-top: 20px;
}

.new-lobby-form h5 {
  margin-bottom: 10px;
}

.new-lobby-form form {
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.new-lobby-form label {
  display: block;
  margin-bottom: 6px;
  font-weight: bold;
}

.new-lobby-form input[type="text"],
.new-lobby-form input[type="number"] {
  width: 100%;
  padding: 10px;
  margin-bottom: 12px;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}

.new-lobby-form input[type="checkbox"] {
  margin-right: 6px;
}

.new-lobby-form button {
  color: white;
  font-size: 15px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 200px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.new-lobby-form button:hover {
  background-color: #0056b3;
}
</style>