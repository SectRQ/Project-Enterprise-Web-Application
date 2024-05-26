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
    <button @click="readyUp" class="button">ready-up</button>
    <button @click="leaveLobby" class="button">leave</button>
  </div>
</template>

<script>
import JoinAbleLobbies from "@/components/lobbyComponents/JoinAbleLobbies.vue";

export default {
  components: {JoinAbleLobbies},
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
    leaveLobby() {
      this.lobbyAdaptor.asyncRemoveMember(sessionStorage.getItem("joinedLobbyId"), this.currentAccountId);
      this.$emit("leave-lobby", false);

      try {
        sessionStorage.setItem("joinedLobbyId",null)

      }catch (e){
        console.log(e)
      }
    },
    async getData() {
      if (sessionStorage.getItem("joinedLobbyId")) {
        this.yourLobby = await this.lobbyAdaptor.asyncFindById(sessionStorage.getItem("joinedLobbyId"));
      }
    },
    readyUp() {
      alert("je bent ready");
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

.delete-button {
  position: absolute;
  right: 0;
  top: 0;
  background-color: transparent;
  border: none;
  color: #fff;
  font-size: 16px;
  cursor: pointer;
}

.friend-list {
  list-style-type: none;
  padding: 0;
}

.friend {
  margin-bottom: 8px;
  font-size: 18px;
  position: relative;
}

.invite-button {
  background-color: #f00; /* Red color */
  color: #fff;
  border: none;
  border-radius: 50%;
  width: 30px;
  height: 30px;
  font-size: 20px;
  cursor: pointer;
  margin-left: 10px;
}

.popup-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5); /* Semi-transparent black overlay */
  display: flex;
  justify-content: center;
  align-items: center;
}

.popup {
  background-color: #000; /* Black background */
  padding: 20px;
  border-radius: 10px;
}

.close-button {
  background-color: #f00; /* Red color */
  color: #fff;
  border: none;
  border-radius: 5px;
  padding: 10px 20px;
  margin-top: 20px;
  cursor: pointer;
}

.add-button {
  background-color: #000; /* Black color */
  color: #fff;
  border: none;
  border-radius: 50%;
  width: 30px;
  height: 30px;
  font-size: 20px;
  cursor: pointer;
  margin-right: 10px;
}
</style>