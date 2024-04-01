<template>
  <div>
    <nav-bar></nav-bar>
    <div class="lobby-container">
      <div class="header">
        <h1 v-if="selectedTab === 'lobby'" class="lobby-title">Your Lobby</h1>
        <h1 v-else class="lobby-title">Joinable Lobbies</h1>

        <div class="tab-container">
          <button class="tab" :class="{ 'active-tab': selectedTab === 'lobby' }" @click="selectedTab = 'lobby'">Your Lobby</button>
          <button class="tab" :class="{ 'active-tab': selectedTab === 'joinableGames', 'disabled-tab': tabDisabled }"
                  @click="selectedTab = 'joinableGames'" :disabled="tabDisabled">Joinable Games
          </button>
        </div>
      </div>

      <div v-if="selectedTab === 'lobby' || showLobby">
        <LobbyForm @lobby-created="lobbyCreated"></LobbyForm>
        <MadeLobby v-if="showLobby" :yourLobby="Lobby" @update-lobby="updateLobby"></MadeLobby>
      </div>
      <div v-else>
        <joinAbleLobbies></joinAbleLobbies>
      </div>
    </div>
  </div>
</template>

<script>
import MadeLobby from "@/components/lobbyComponents/MadeLobby.vue";
import LobbyForm from "@/components/lobbyComponents/LobbyForm.vue";
import JoinAbleLobbies from "@/components/lobbyComponents/JoinAbleLobbies.vue";
import NavBar from "@/components/NavBar.vue";

export default {
  components: {NavBar, JoinAbleLobbies, LobbyForm, MadeLobby},
  data() {
    return {
      selectedTab: 'lobby',
      showLobby: false,
      lobbyCreated: false,
      Lobby: null
    };
  },
  computed: {
    // Determine if the "Joinable Games" tab should be disabled
    tabDisabled() {
      return this.lobbyCreated;
    }
  },
  methods: {
    lobbyCreated(lobby) {
      this.Lobby = lobby;
      this.showLobby = true;
      this.lobbyCreated = true; // Set lobbyCreated to true when a lobby is created
    },
    updateLobby(updatedLobby) {
      this.Lobby = updatedLobby;
    }
  }
};
</script>

<style scoped>
.lobby-container {
  max-width: 800px;
  margin: 100px auto;
  padding: 20px;
  border-radius: 10px;
  background-image: url('../../assets/cardss.png'), url('../../assets/green-casino.jpg');
  color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.lobby-title {
  font-size: 28px;
  margin-bottom: 10px;
  color: #fff;
}

.tab-container {
  display: flex;
}

.tab {
  margin-right: 20px;
  padding: 10px 20px;
  background-color: #000;
  color: #fff;
  border: none;
  cursor: pointer;
  transition: background-color 0.3s ease;
  border-radius: 20px;
}
.disabled-tab {
  pointer-events: none;
  opacity: 0.5;
}
.tab:hover, .active-tab {
  background-color: #f00;
}
</style>
