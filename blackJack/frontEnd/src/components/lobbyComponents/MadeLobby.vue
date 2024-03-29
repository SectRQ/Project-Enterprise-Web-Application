<template>
  <div v-if="selectedTab === 'yourLobby'">
    <div class="member-section">
      <h5>Members:</h5>
      <ul class="member-list">
        <li v-for="slot in lobby.capacity" :key="slot" class="member">
          <template v-if="lobby.members.length >= slot">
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
          {{ friend.name }}
          <button @click="inviteFriend(friend)" class="invite-button">Invite</button>
        </li>
      </ul>
      <button @click="selectedSlot = null" class="close-button">Close</button>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      selectedTab: 'yourLobby',
      selectedSlot: null,
      friends: [
        { id: 1, name: "Friend 1" },
        { id: 2, name: "Friend 2" },
        { id: 3, name: "Friend 3" },
      ],
      lobby: {
        capacity: 5, // Example capacity
        members: [
          { id: 1, name: "Player 1" },
          { id: 2, name: "Player 2" },
        ]
      }
    };
  },
  methods: {
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    inviteFriend(friend) {
      this.lobby.members.push(friend);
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