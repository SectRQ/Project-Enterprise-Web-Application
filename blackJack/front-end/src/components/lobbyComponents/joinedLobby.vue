<template>
  <div v-if="yourLobby">
    <div class="member-section">
      <h1>Lobby name: {{ yourLobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="member in yourLobby.members" :key="member.id" class="member">
          {{ member.displayName }}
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
  inject: ['accountAdaptor', 'lobbyAdaptor'],
  data() {
    return {
      yourLobby: null,
      selectedSlot: null,
      currentAccountId: null,
      leavedLobby: false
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
  },
  methods: {
    async leaveLobby() {
      try {
        await this.lobbyAdaptor.asyncRemoveMember(sessionStorage.getItem("joinedLobbyId"), this.currentAccountId);
        this.$emit("leave-lobby", false);
        sessionStorage.setItem("joinedLobbyId", null);
      } catch (error) {
        console.error('Error leaving lobby:', error);
      }
    },
    async getData() {
      try {
        if (sessionStorage.getItem("joinedLobbyId")) {
          this.yourLobby = await this.lobbyAdaptor.asyncFindById(sessionStorage.getItem("joinedLobbyId"));
        }
      } catch (error) {
        console.error('Error fetching lobby data:', error);
      }
    },
    readyUp() {
      alert("You are ready! getting send to the table");
      this.$router.push("/multiplayer")
    }

  }
}
</script>

<style scoped>
.member-list {
  color: white;
  list-style-type: none;
  padding: 0;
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
  margin: 10px;
}

.button:hover {
  background-color: #146f36;
}
</style>
