<template>
  <div class="new-lobby-form" v-if="showNewLobbyForm">
    <h5>Add New Lobby:</h5>
    <form>
      <label for="lobbyName">Lobby Name:</label>
      <input type="text" id="lobbyName" v-model="newLobby.name" required>

      <label for="openLobby">Open Lobby:</label>
      <input type="checkbox" id="openLobby" v-model="newLobby.openOrClosed">

      <label for="lobbySize">Lobby Size (2, 3, or 4):</label>
      <input type="number" id="lobbySize" v-model="newLobby.players" min="2" max="4" step="1" required>

      <button @click="addNewLobby" type="submit">Create Lobby</button>
    </form>
  </div>
  <MadeLobby v-else></MadeLobby>
</template>

<script>
import MadeLobby from "@/components/lobbyComponents/MadeLobby.vue";

export default {
  inject: ['lobbyAdaptor'],
  components: {MadeLobby},
  data() {
    return {
      selectedTab: '',
      showNewLobbyForm: true, // Initially show the form
      newLobby: {name: '', open: false},
    };

  },

  methods: {
    async addNewLobby() {
      await this.lobbyAdaptor.asyncSave(this.newLobby);
      console.log('New Lobby:', this.newLobby);
      // Reset the form after submission
      this.resetForm();
    },
    resetForm() {
      // Reset form fields and hide the form after submission
      this.newLobby.name = '';
      this.newLobby.open = false;
      this.showNewLobbyForm = false;
    },
  },
};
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
  background-color: #007bff;
  color: #fff;
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.new-lobby-form button:hover {
  background-color: #0056b3;
}
</style>