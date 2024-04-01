<template>
  <div v-if="yourLobby">
    <div class="member-section">
      <h1>Lobby name: {{ yourLobby.name }}</h1>
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="slot in yourLobby.capacity" :key="slot" class="member">
          <template v-if="slot < yourLobby.members.length">
            <!--            {{ yourLobby.members[slot].name }}--> komt er aan
            <button @click="removeMember(slot)" class="delete-button">❌</button>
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
  inject: ['accountAdaptor', 'lobbyAdaptor'],
  emits: ['update-lobby'],
  props: {yourLobby: Object},
  data() {
    return {
      selectedSlot: null,
      friends: [],
      members: [],
      currentAccountId: 1
    };
  },
  async created() {
    this.currentAccount = await this.accountAdaptor.asyncFindById(this.currentAccountId);
    this.friends = this.currentAccount.friends;
    console.log(this.yourLobby);
    // console.log('Your lobby members:', this.yourLobby.members);

  },
  methods: {
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    async inviteFriend(friendId) {
      try {
        let updatedLobby = await this.lobbyAdaptor.asyncAddMemberToLobby(sessionStorage.getItem('id'), friendId);
        if (!updatedLobby || typeof updatedLobby !== 'object') {
          throw new Error('Invalid lobby data returned');
        }

        this.$emit('update-lobby', updatedLobby.members);
        this.selectedSlot = null;
        
      } catch (error) {
        console.error('Error inviting friend:', error);
      }
    },
    removeMember(index) {
      this.yourLobby.members.splice(index, 1);
      // Emit an event to notify the parent component about the updated lobby
    }
  }
};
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