<template xmlns="http://www.w3.org/1999/html">
  <nav-bar></nav-bar>
  <div class="lobby-container">
    <div class="header">
      <h1 v-if="selectedTab === 'lobby'" class="lobby-title">your lobby</h1>
      <h1 v-else class="lobby-title">joinable lobbies</h1>

      <div class="tab-container">
        <button class="tab" :class="{ 'active-tab': selectedTab === 'lobby' }" @click="selectedTab = 'lobby'">Lobby
        </button>
        <button class="tab" :class="{ 'active-tab': selectedTab === 'joinableGames' }"
                @click="selectedTab = 'joinableGames'">Joinable Games
        </button>
      </div>
    </div>

    <div v-if="selectedTab === 'lobby'">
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

<!--    <div v-if="selectedTab === 'joinableGames'">-->
<!--      <div v-for="(game, index) in joinableGames" :key="index" class="joinable-game">-->
<!--        <h5 class="lobby-name">{{ game.name }} Lobby</h5>-->
<!--        <h6 class="player-count">Players: {{ game.members.length }}</h6>-->
<!--        <button @click="joinGame(index)" class="join-button">Join</button>-->
<!--      </div>-->
<!--    </div>-->
    <div v-if="selectedTab === 'joinableGames'">
      <table class="joinable-games-table">
        <thead>
        <tr>
          <th>Lobby Name</th>
          <th>Players</th>
          <th></th> <!-- Empty header for the join button -->
        </tr>
        </thead>
        <tbody>
        <tr v-for="(game, index) in joinableGames" :key="index">
          <td>{{ game.name }} Lobby</td>
          <td>{{ game.members.length }}</td>
          <td>
            <button @click="joinGame(index)" class="join-button">Join</button>
          </td>
        </tr>
        </tbody>
      </table>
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
  </div>
</template>

<script>
import NavBar from "@/components/NavBar.vue";

export default {
    components: {NavBar},
  data() {
    return {
      lobby: {
        name: "Blackjack Lobby",
        capacity: 4,
        members: [],
      },
      friends: [
        {id: 1, name: "Friend 1"},
        {id: 2, name: "Friend 2"},
        {id: 3, name: "Friend 3"},
      ],
      selectedSlot: null,
      joinableGames: [
        {
          name: "jdjdnb",
          members: [
            {id: 1, name: "Player 1"},
            {id: 2, name: "Player 2"},
          ],
        },
        {
          name: "xvxkd",
          members: [
            {id: 3, name: "Player 3"},
            {id: 4, name: "Player 4"},
          ],
        },
        // Add more joinable games as needed
      ],
      selectedTab: 'lobby' // Default selected tab is 'lobby'
    }
  },
  methods: {
    joinGame(gameIndex) {
      const game = this.joinableGames[gameIndex];
      this.lobby = {name: game.name, members: [...game.members]};
      this.selectedTab = 'lobby'
    },
    openFriendsPopup(slot) {
      this.selectedSlot = slot;
    },
    inviteFriend(friend) {
      this.lobby.members.push(friend);
      this.selectedSlot = null; // Close the popup after inviting
    },
    removeMember(index) {
      this.lobby.members.splice(index, 1);
    },
  }

  ,
}
;
</script>

<style scoped>

.lobby-container {
  max-width: 800px;
  margin: 100px auto;
  padding: 20px;
  border-radius: 10px;
  background-image: url('../assets/cardss.png'), url('../assets/green-casino.jpg');
  color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}

.join-button{
  color: white;
  font-size: 15px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 100px;
  height: 30px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.lobby-title {
  font-size: 28px;
  margin-bottom: 10px;
  color: #000; /* Red color */
}

.tab-container {
  display: flex;
}

.tab {
  margin-right: 20px;
  padding: 10px 20px;
  background-color: #000; /* Red color */
  color: #fff;
  border: none;
  cursor: pointer;
  transition: background-color 0.3s ease;
  border-radius: 20px;
}

.tab:hover, .active-tab {
  background-color: #f00; /* Darker shade of red */
}

/* Member Section */
.member-section {
  color: black;
  width: 100px;
  height: 200px;
  margin-bottom: 20px;
}
.joinable-game{
  color: red;
  display: flex;
  align-items: center;
  margin-right: 10px;
}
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

.joinable-games-table {
  width: 100%;
  border-collapse: collapse;
}

.joinable-games-table th, .joinable-games-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}

.joinable-games-table th {
color: #f2f2f2;
}

.joinable-games-tab button {
  padding: 6px 12px;
  background-color: #1a713c;
  color: white;
  border: none;
  width: 100px;
  height: 36px;
  margin-left: 30%;
  border-radius: 4px;
  cursor: pointer;
}

.joinable-games-table td button:hover {
  background-color: #146f36;
}

</style>
