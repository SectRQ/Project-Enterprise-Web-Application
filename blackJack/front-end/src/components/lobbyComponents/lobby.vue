<template>
  <div>
    <div class="lobby-container">
      <div class="header">
        <h1 v-if="selectedTab === 'lobbyForm'" class="lobby-title">Your Lobby</h1>
        <h1 v-else class="lobby-title">Joined Lobby</h1>

        <div class="tab-container">
          <button class="tab" id="createdLobby"
                  :class="{ 'active-tab': selectedTab === 'lobbyForm'}">Your Lobby
          </button>

          <button class="tab" id="joinAbleLobbies"
                  :class="{ 'active-tab': selectedTab === 'joinedLobby'}">Joined Lobby
          </button>
        </div>
      </div>

      <div v-if="selectedTab === 'lobbyForm'">
        <LobbyForm @disableTab="tabDisabledLobbyCreated"></LobbyForm>
      </div>
      <div v-if="selectedTab === 'joinedLobby'">
<!--        <joined-lobby></joined-lobby>-->
        <joined-lobby @disableTab="tabDisabledLobbyJoined" @leaveLobby="leaveLobby"></joined-lobby>
      </div>
    </div>
  </div>
</template>

<script>
import LobbyForm from "@/components/lobbyComponents/LobbyForm.vue";
import JoinedLobby from "@/components/lobbyComponents/joinedLobby.vue";
import MadeLobby from "@/components/lobbyComponents/MadeLobby";

export default {
  components: {JoinedLobby, LobbyForm},
  inject: ['accountAdaptor', 'lobbyAdaptor'],
  data() {
    return {
      selectedTab: 'lobbyForm',
      lobbyCreated: null,
      lobbyJoined: null,
      currentAccount: null,
      sessionLobby: null,
      joinedLobby: false,

    };
  },
  async created() {

    const accountInfoString = sessionStorage.getItem('token_ACC');

    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    // Access the id property of the account information object
    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);

    const lobbyId = sessionStorage.getItem('idLobby');
    if (lobbyId) {
      const lobby = await this.lobbyAdaptor.asyncFindById(lobbyId);
      this.sessionLobby = lobby
      if (lobby && lobby.lobbyMaker !== this.currentAccount.id) {
        this.selectedTab = 'joinedLobby';
      } else {
        this.selectedTab = 'lobbyForm'
      }
    }
    console.log("SELECTED TAB: ", this.selectedTab)
  },
  computed: {
    isLobbyCreated() {
      return sessionStorage.getItem('idLobby') !== null;
    },
    isLobbyJoined() {
      return this.lobbyJoined !== null;
    },
  },
  methods: {
    tabDisabledLobbyCreated(value) {
      this.lobbyCreated = value;
      console.log("Lobby creation status:", value);
    },
    tabDisabledLobbyJoined(value) {
      this.lobbyJoined = value;
      sessionStorage.setItem('lobbyJoined', JSON.stringify(value)); // Save state to sessionStorage
      console.log("Joinable lobby status:", value);
    },
    // where to be when lobby leaved
    leaveLobby() {
      this.selectedTab = 'lobbyForm';
    },
  },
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
  pointer-events: none;
  opacity: 0.5;
}

.tab:hover, .active-tab {
  background-color: #f00;
}
</style>
