<template>
  <div v-if="yourLobby">
    <div class="member-section">
      <h1>Lobby name: {{ yourLobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="member in this.members"
            :key="member.id"
            class="member">
          {{ member.displayName }}
        </li>
        <li v-if="friendAccount">
          {{this.friendAccount.displayName}}
        </li>
      </ul>
    </div>
    <button @click="readyUp" class="button">Ready Up</button>
    <button @click="leaveLobby" class="button">Leave</button>
  </div>
</template>

<script>
export default {
  emits: ["leave-lobby"],
  inject: ['accountAdaptor', 'lobbyAdaptor', 'notificationService'],
  data() {
    return {
      yourLobby: null,
      selectedSlot: null,
      currentAccountId: null,
      friendAccount: null,
      leavedLobby: false,
      lobbyId: null,
      members: [],
      newMembers: []
    };
  },
  beforeUnmount() {
    this.getData();
  },
  async created() {
    const accountInfoString = sessionStorage.getItem('token_ACC');
    if (accountInfoString) {
      const accountInfo = JSON.parse(accountInfoString);
      this.currentAccountId = accountInfo.id;
    }
    await this.getData();
    this.memberDisplay()
    console.log("MEMBERS in joind: ", this.yourLobby.members)

    // added rachid
    // this.notificationService.subscribe("lobby", this.updateLobby);
  },
  methods: {
    async leaveLobby() {
      try {
        await this.lobbyAdaptor.asyncRemoveMember(this.yourLobby.id, this.currentAccountId);
        sessionStorage.setItem('idLobby', null)
        sessionStorage.setItem('LobbyData', null)

        this.$emit("leave-lobby", false);
      } catch (error) {
        console.error('Error leaving lobby:', error);
      }
    },
    async getData() {
      try {
        if (sessionStorage.getItem("idLobby")) {
          this.yourLobby = await this.lobbyAdaptor.asyncFindById(sessionStorage.getItem("idLobby"));
          this.members = await this.lobbyAdaptor.getLobbyMembers(this.yourLobby.id)
        }
      } catch (error) {
        console.error('Error fetching lobby data:', error);
      }
    },
    readyUp() {
      alert("You are ready! getting send to the table");
      this.$router.push("/multiplayer")
    },
    // added rachid
    async updateLobby() {
      // Fetch the updated lobby data from the server
      const updatedLobby = await this.lobbyAdaptor.asyncFindById(this.lobbyId);
      // Update the lobby state
      this.yourLobby.members.push(updatedLobby.members)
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
  }
}
</script>

<style scoped>
.member-list {
  color: white;
  list-style-type: none;
  padding: 0;
  margin-bottom: 10%;
}

.member {
  color: white;
  margin-bottom: 8px;
  font-size: 18px;
  position: relative;
}

.button {
  background-color: #1a713c;
  color: white;
  border: 1px solid black;
  width: 100px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
  margin-right: 10px;
}

.button:hover {
  background-color: #146f36;
}
</style>
