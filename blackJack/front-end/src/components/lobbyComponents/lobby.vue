<template>
  <div>
    <nav-bar></nav-bar>
    <div class="lobby-container">
      <div class="header">
        <h1 v-if="selectedTab === 'lobby'" class="lobby-title">Your Lobby</h1>
        <h1 v-else class="lobby-title">Joinable Lobbies</h1>

        <div class="tab-container">
          <button class="tab" id="createdLobby" :class="{ 'active-tab': selectedTab === 'lobby'}"
                  @click="selectedTab  = 'lobby'">Your Lobby
          </button>
          <button class="tab" id="joinAbleLobbies" :class="{ 'active-tab': selectedTab === 'joinableGames',  }"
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
import {getElement} from "bootstrap/js/src/util";

export default {
  components: {NavBar, JoinAbleLobbies, LobbyForm},
  data() {
    return {
      selectedTab: 'lobby',
      lobbyCreated: false,
      lobbyJoined: false
    };
  }, created() {
    if (sessionStorage.getItem("idLobby")) {
      this.lobbyCreated = true; // Set this.lobbyCreated based on some condition
    }
    if (sessionStorage.getItem("joinedLobbyId")) {
      this.lobbyJoined = true;

    }
  },
  methods: {
    tabDisabled() {
      if (this.lobbyCreated && !this.lobbyJoined){
        document.getElementById('createdLobby').setAttribute("class",'tab-disabled')
      }
      if (this.lobbyJoined && !this.lobbyCreated){
        document.getElementById('joinAbleLobbies').setAttribute("class",'tab-disabled')
      }
    },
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
