<template>
  <div v-if="lobby">
    <div class="member-section">
      <h1>lobby name:{{ lobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="slot in lobby.players" :key="slot" class="member">
          <template v-if="lobby.players.length >= slot">
            {{ lobby.members[slot - 1].name }}
            <button @click="removeMember(slot - 1)" class="delete-button">❌</button>
          </template>
          <template v-else>
            <button @click="openFriendsPopup(slot)" class="add-button">+</button>
          </template>
        </li>
      </ul>
    </div>
  </div>
  <!-- Popup for inviting friends -->
  <div class="popup-overlay" v-if="selectedSlot !== null">
    <div class="popup">
      <h3>Invite Friends</h3>
      <ul class="friend-list">
        <li v-for="friend in friends" :key="friend.id" class="friend">
          {{ friend.displayName }}
          <button @click="inviteFriend(friend.id)" class="invite-button">Invite</button>
        </li>
      </ul>
      <button @click="selectedSlot = null" class="close-button">Close</button>
    </div>
  </div>
</template>

<script>
export default {
  inject: ['accountAdaptor','lobbyAdaptor'],
  props: {
    lobby: Object // Define the lobby prop
  },

  data() {
    return {
      selectedSlot: null,
      friends: [],
      currentAccountId: 1,
    };
  }, async created() {
    this.currentAccount = await this.accountAdaptor.asyncFindById(this.currentAccountId);
    this.friends = this.currentAccount.friends;
  },
  methods: {
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    inviteFriend(friendId) {
      this.lobbyAdaptor.asyncAddMemberToLobby(sessionStorage.getItem('id'),friendId)
      this.selectedSlot = null; // Close the popup after inviting
    },
    removeMember(index) {
      this.lobby.members.splice(index, 1);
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