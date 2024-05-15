<template>
  <div v-if="!joinedLobby">
    <table class="joinable-games-table">
      <thead>
      <tr>
        <th>Lobby Name</th>
        <th>Players</th>
        <th>open/closed</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="(game, index) in joinableGames" :key="index">
        <td>{{ game.name }} Lobby</td>
        <td>{{ game.members.length }}/{{ game.capacity }}</td>
        <td>
          <button v-if="game.openOrClosed" @click="joinGame(index)" class="join-button">Join</button>
          <button v-else @click="showPopup" class="join-button">🔒</button>
        </td>
      </tr>
      </tbody>
    </table>

    <div v-if="showModal" class="modal">
      <div class="modal-content">
        <span class="close" @click="hidePopup">&times;</span>
        <p>This game is private.</p>
      </div>
    </div>
  </div>

  <div v-if="joinedLobby">
  <joinedLobby @leave-lobby="leaveLobby" ></joinedLobby>
  </div>
</template>

<script>
import JoinedLobby from "@/components/lobbyComponents/joinedLobby.vue";

export default {
  components: {JoinedLobby},
  inject: ['lobbyAdaptor'],
  emits:['disableTab'],
  data() {
    return {
      joinedLobby: false,
      joinableGames: [],
      showModal: false,
    };
  },

  async created() {
    try {
      this.joinableGames = await this.lobbyAdaptor.asyncFindAll();

    } catch (error) {
      console.error('Error fetching joinable games:', error);
    }
  },
  methods: {
    async getAllLobbies() {
      this.joinableGames = await this.lobbyAdaptor.asyncFindAll();

    },leaveLobby(value){
      this.joinedLobby=value
      console.log(value)
   },
    showPopup() {
      // Show the pop-up when the button is clicked
      this.showModal = true;
    },
    hidePopup() {
      // Hide the pop-up when the close button is clicked
      this.showModal = false;
    },
    joinGame(gameIndex) {
      const game = this.joinableGames[gameIndex];
      this.joinedLobby = true

      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);

      this.lobbyAdaptor.asyncAddMemberToLobby(game.id, accountInfo.id)
      sessionStorage.setItem('idLobby',null)
      this.$emit('disableTab',true)

      // Perform the action to join the game here
      console.log("Joining game:", game.id);
      sessionStorage.setItem("joinedLobbyId", game.id)
    },
  },
};

</script>

<style scoped>
/* Styles for the component */

.joinable-games-table {
  width: 100%;
  border-collapse: collapse;
}

.joinable-games-table th,
.joinable-games-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}

.joinable-games-table th {
  color: #f2f2f2;
}

.join-button {
  color: white;
  font-size: 15px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 100px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.joinable-games-table td button:hover {
  background-color: #146f36;
}

/* Modal styles */
.modal {
  display: block;
  position: fixed;
  z-index: 1;
  left: 0;
  top: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5); /* Semi-transparent black overlay */
}

.modal-content {
  background-color: black;
  margin: 15% auto;
  padding: 20px;
  border: 1px solid #888;
  width: 80%;
  border-radius: 5px;
}

.close {
  color: #aaa;
  float: right;
  font-size: 28px;
  font-weight: bold;
}

.close:hover,
.close:focus {
  color: black;
  text-decoration: none;
  cursor: pointer;
}
</style>
