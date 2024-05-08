<template>
  <div>
    <nav-bar></nav-bar>
    <div class="lobby-container">
      <div class="header">
        <h1 v-if="selectedTab === 'lobby'" class="lobby-title">Your Lobby</h1>
        <h1 v-else class="lobby-title">Joinable Lobbies</h1>

        <div class="tab-container">
          <button class="tab" :class="{ 'active-tab': selectedTab === 'lobby' ,'disabled-tab': tabDisabled}"
                  @click="selectedTab  = 'lobby'">Your Lobby
          </button>
          <button class="tab" :class="{ 'active-tab': selectedTab === 'joinableGames', 'disabled-tab': tabDisabled }"
                  @click="selectedTab = 'joinableGames'">Joinable Games
          </button>
        </div>
      </div>

      <div v-if="selectedTab === 'lobby'">
        <LobbyForm></LobbyForm>
      </div>
      <div v-if="selectedTab === 'joinableGames'">
        <joinAbleLobbies></joinAbleLobbies>
      </div>
    </div>
  </div>
</template>

<script>
import LobbyForm from "@/components/lobbyComponents/LobbyForm.vue";
import JoinAbleLobbies from "@/components/lobbyComponents/JoinAbleLobbies.vue";
import NavBar from "@/components/NavBar.vue";

export default {
  components: {NavBar, JoinAbleLobbies, LobbyForm},
  data() {
    return {
      selectedTab: 'lobby',
      lobbyCreated: false,
      lobbyJoined: false
    };
  }, created() {
    this.tabDisabled(); // Call the tabDisabled method when the component is created
  },
  methods: {
    tabDisabled() {
      if (sessionStorage.getItem("idLobby")) {
        this.lobbyCreated = true; // Set this.lobbyCreated based on some condition
        return false; // Return false to enable the tab for 'Your Lobby'
      } else if (sessionStorage.getItem("joinedLobbyId")) {
        this.lobbyJoined = true; // Set this.lobbyJoined based on some condition
        return false; // Return false to enable the tab for 'Joinable Games'
      }
      // Return true to disable the tabs if neither condition is met
      return true;
    }
  ,

  lobbyCreated(lobby) {
        this.Lobby = lobby;
        this.selectedTab = null;
      }

  }
}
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
