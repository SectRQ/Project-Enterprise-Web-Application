<template>
  <div class="new-lobby-form" v-if="showNewLobbyForm">
    <h5>Add New Lobby:</h5>
    <form @submit.prevent="addNewLobby">
      <label for="lobbyName">Lobby Name:</label>
      <input type="text" id="lobbyName" v-model="newLobby.name" required>
      <label for="openLobby">Open Lobby:</label>
      <input type="checkbox" id="openLobby" v-model="newLobby.open">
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

</style>