<template>
  <div>
    <div class="new-lobby-form" v-if="showNewLobbyForm">
      <h5>Add New Lobby:</h5>

<!--   prevent reload after submitting-->
      <form @submit.prevent="addNewLobby">
        <label for="lobbyName">Lobby Name:</label>
        <input type="text" id="lobbyName" v-model="Lobby.name" required>

        <label for="openLobby">Open Lobby:</label>
        <input type="checkbox" id="openLobby" v-model="Lobby.openOrClosed">

        <label for="lobbySize">Lobby Size (2, 3, or 4):</label>
        <input type="number" id="lobbySize" v-model="Lobby.capacity" min="2" max="4" step="1" required>

        <button type="submit">Create Lobby</button>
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
      Lobby: {name:"", openOrClosed: null, capacity: null, members: [], lobbyMaker: null},
      LobbyId: 0,
      currentAccount:null,
    };
  },
  // rachid edited
  async created() {
    const accountInfoString = sessionStorage.getItem('token_ACC');

    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    // Access the id property of the account information object
    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);


    this.navigateNormalPlayerToLobby();
    await this.sessionWork()
  },

  methods: {
    async addNewLobby() {

      // save the lobbymaker in the members of the new lobby list -rachid

      // Save the new lobby
      await this.lobbyAdaptor.asyncSave(this.currentAccount.id, this.Lobby);
      await this.lobbyAdaptor.asyncAddMemberToLobby(this.Lobby.id, this.currentAccount.id)

      // set the lobbymaker -rachid
      this.lobbyMaker = this.Lobby.lobbyMaker

      this.showNewLobbyForm = false;
      sessionStorage.setItem("idLobby", this.Lobby.id);
      sessionStorage.setItem("LobbyData", JSON.stringify(this.Lobby));

      // this.Lobby = { name: "", openOrClosed: null, capacity: null, members: [] }; - commented by rachid
      this.$emit("disableTab",true)
    },
    changeToForm(value){
      //changing to LobbyForm component
      this.showNewLobbyForm=value

      // set the Lobby values to null after deleting it - rachid
      this.Lobby = {name:"", openOrClosed: null, capacity: null, members: [], lobbyMaker: null}
    },
    updateLobby(updatedLobby) {
      try {

        console.log('Received updated lobby:', updatedLobby);

        // Replace the members list with the updated members
        this.Lobby = updatedLobby;

      }catch (e){
        console.log(e)
      }
    },

    // send a normal player to the normal lobby instead of edit/invite lobby - rachid
    navigateNormalPlayerToLobby(){
      if (this.Lobby && this.currentAccount.id !== this.Lobby.lobbyMaker){
        this.$emit('navigateToJoinedLobby')
      }
    },

    // rachid added
    async sessionWork(){

      // Load lobby state from sessionStorage when the application is created
      const lobbyCreatedId = sessionStorage.getItem('idLobby');

      if (lobbyCreatedId) {
        this.LobbyId = JSON.parse(lobbyCreatedId);
        const foundLobbyInSession = await this.lobbyAdaptor.asyncFindById(this.LobbyId)

        // If the lobby was found in the session, show the lobby edit menu
        if (foundLobbyInSession) {
          const lobbyData = sessionStorage.getItem('LobbyData')
          this.Lobby = JSON.parse(lobbyData);
          this.showNewLobbyForm = false;
        }
        console.log("FOUND lobby maker IN SESSION: ", foundLobbyInSession ? foundLobbyInSession.lobbyMaker: 'No lobby found')
        console.log("SESSION ACCOUNT: ", this.currentAccount.id)
        console.log("SHOW FORM TRUE OR NOT: ", this.showNewLobbyForm)
      } else {
        this.showNewLobbyForm = true;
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