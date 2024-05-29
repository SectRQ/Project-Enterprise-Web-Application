<template>
  <navBar></navBar>
  <router-link to="/rules">
    <img src="../../assets/rules.png" alt="Rules" class="rules-icon">
  </router-link>
  <div class="container d-flex flex-column justify-content-between align-items-center vh-100">
    <!-- Dealer's Hand -->
    <div class="row justify-content-center" v-if="gameStarted">
      <div class="col-md-6">
        <h2>Dealer's Hand</h2>
        <div class="cards">
          <div class="hand">
            <Card v-for="(card, index) in dealerHand" :key="index" :value="card.value" :suit="card.suit"/>
          </div>
          <div>
            <p>Total: {{ calculateHandValue(dealerHand) }}</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Player's Hand -->
    <div v-if="gameStarted" class="container" v-for="member in lobby.members" :key="member">
      <div class="row justify-content-center">
        <div class="col-md-6">
          <h2>{{ member.displayName }}'s Hand</h2>
          <div class="cards">
            <div class="hand">
              <Card v-for="(card, index) in playerHand" :key="index" :value="card.value" :suit="card.suit"/>
            </div>
            <div>
              <p>Total: {{ calculateHandValue(playerHand) }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Turn Timer Display -->
    <div class="row" v-if="gameStarted">
      <div class="col-md-12">
        <h3>Time remaining: {{ turnTime }} seconds</h3>
      </div>
    </div>

    <!-- Game Controls -->
    <div class="row" v-if="gameStarted && !gameOver && isCurrentPlayer">
      <div class="col-md-12">
        <div class="row">
          <div class="col-md-6">
            <button class="btn btn-primary" @click="hit">Hit</button>
          </div>
          <div class="col-md-6">
            <button class="btn btn-primary" @click="stand">Stand</button>
          </div>
        </div>
      </div>
    </div>

    <!-- Betting Section -->
    <div class="row" v-if="!gameStarted">
      <div class="col-md-12 betBox">
        <div class="row">
          <div class="col-md-6">
            <h1>Place Your Bet!</h1>
            <p>Your Credits: {{ playerCredits }}</p>
            <p>Current Bet: <span class="current-bet">{{ currentBet }}</span></p>
          </div>
          <div class="col-md-6 text-right"></div>
        </div>
        <div class="row betButtons">
          <div class="col-md-6">
            <button class="btn btn-primary" @click="placeBet(50)">Bet 50</button>
          </div>
          <div class="col-md-6">
            <button class="btn btn-primary" @click="placeBet(250)">Bet 250</button>
          </div>
          <div class="col-md-6">
            <button class="btn btn-primary" @click="placeBet(500)">Bet 500</button>
          </div>
          <div class="col-md-6">
            <button class="btn btn-primary" @click="placeBet(1000)">Bet 1000</button>
          </div>
        </div>
        <div class="row">
          <div class="col-md-12">
            <button v-if="betPlaced && !gameStarted && currentBet !== 0" class="btn btn-deal-cards" @click="dealCards">
              Deal cards
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- Result Display -->
    <div class="row" v-if="gameOver">
      <div class="col-md-12">
        <h3>{{ result }}</h3>
        <button class="btn btn-primary" @click="playAgain">Play Again</button>
      </div>
    </div>
  </div>
</template>

<script>
import Card from './PlayingCard.vue';
import navBar from "@/components/NavBar.vue";
import {lobbyAdaptor} from "@/services/lobbyAdaptor";

export default {
  components: {
    navBar,
    Card
  },
  inject: ['sessionService', "accountAdaptor", "lobbyAdaptor", 'notificationService'],
  data() {
    return {
      playerHand: [],
      dealerHand: [],
      gameStarted: false,
      gameOver: false,
      result: '',
      betPlaced: false,
      currentBet: 0,
      playerCredits: 0,
      deck: [],
      userId: null,
      matchesWon: 0,
      lobby: null,
      lobbyId: null,
      currentPlayerIndex: 0,
      turnTime: 60,
      timer: null
    };
  },
  async beforeMount() {
  },
  unmounted() {
    this.notificationService.unsubscribeAll();
    clearInterval(this.timer);
  },
  mounted() {
    this.fetchUserProfile();
    this.notificationService.unsubscribeAll();
    if (this.lobby && this.lobby.id) {
      this.notificationService.subscribe("lobby" + this.lobby.id, this.handleNotification);
    }
  },
  async created() {
    this.lobbyId = sessionStorage.getItem("idLobby")

    try {
      this.lobby = await this.lobbyAdaptor.asyncFindById(this.lobbyId);
      if (this.lobby && this.lobby.id) {
        await this.notificationService.subscribe("lobby" + this.lobby.id, this.handleNotification);
      }
    } catch (error) {
      console.error("Error fetching lobby:", error);
    }

    const accountInfoString = sessionStorage.getItem('token_ACC');
    if (accountInfoString) {
      const accountInfo = JSON.parse(accountInfoString);
      this.userId = accountInfo.id;
      this.playerHand = accountInfo.playerHand
    } else {
      console.error("No account info found in session storage.");
    }
  },
  methods: {
    placeBet(amount) {
      if (this.playerCredits >= amount) {
        this.currentBet += amount;
        this.playerCredits -= amount;
        this.betPlaced = true;
      } else {
        alert("You don't have enough credits to place this bet!");
      }
    },
    updateCredits() {
      if (this.userId) {
        this.accountAdaptor.updateCredits(this.userId, this.playerCredits);
        if (this.lobby && this.lobby.id) {
          this.notificationService.notify("lobby" + this.lobby.id);
        }
      }
    },
    updateWins() {
      this.matchesWon++;
      if (this.userId) {
        this.accountAdaptor.updateWins(this.userId, this.matchesWon);
        if (this.lobby && this.lobby.id) {
          this.notificationService.notify("lobby" + this.lobby.id);
        }
      }
    },
    async fetchUserProfile() {
      const accountInfoString = sessionStorage.getItem('token_ACC');
      if (accountInfoString) {
        const accountInfo = JSON.parse(accountInfoString);
        this.userId = accountInfo.id;
        const account = await this.sessionService.fetchUserProfile(this.userId);
        this.playerCredits = account.credits;
        this.matchesWon = account.matchesWon;
      } else {
        console.error("No account info found in session storage.");
      }
    },
    handleNotification() {
      // Handle the notification and update the game state
      this.fetchGameState();
    },
    async fetchGameState() {
      // Fetch the latest game state from the server
      try {
        this.lobby = await this.lobbyAdaptor.asyncFindById(this.lobbyId);
        // Update the game state based on the fetched data
        // e.g., update playerHand, dealerHand, currentPlayerIndex, etc.
      } catch (error) {
        console.error("Error fetching game state:", error);
      }
    },
    async initializeDeck() {
      try {
        this.player = await this.lobbyAdaptor.asyncInititializeDeck(this.lobby.id);
        this.deck = this.player.deck;
      } catch (e) {
        console.log("Error initializing deck:", e);
      }
    },
    shuffleDeck() {
      try {
        for (let i = this.deck.length - 1; i > 0; i--) {
          const j = Math.floor(Math.random() * (i + 1));
          [this.deck[i], this.deck[j]] = [this.deck[j], this.deck[i]];
        }
      } catch (e) {
        console.log(e);
      }
    },
    drawCard() {
      return this.deck.pop();
    },
    startTimer() {
      this.timer = setInterval(() => {
        this.turnTime--;
        if (this.turnTime <= 0) {
          this.switchTurn();
        }
      }, 1000);
    },
    stopTimer() {
      clearInterval(this.timer);
      this.turnTime = 60; // Reset turn time
    },
    switchTurn() {
      this.stopTimer();
      this.currentPlayerIndex = (this.currentPlayerIndex + 1) % this.lobby.members.length;
      this.startTimer();
      this.notificationService.notify("lobby" + this.lobby.id); // Notify other players about the turn switch
    },
    async dealCards() {
      if (this.currentBet === 0) {
        alert("Please place a bet before dealing cards.");
        return;
      }
      this.gameStarted = true;
      await this.initializeDeck();
      this.shuffleDeck();
      this.playerHand = [];
      this.dealerHand = [];
      this.updateCredits();
      try {
        for (let i = 0; i < this.lobby.members.length; i++) {
          for (let i = 0; i < 2; i++) {
            await this.accountAdaptor.setPlayerHand(this.userId, this.drawCard());
            console.log(this.drawCard(),this.playerHand)
          }
        }
      } catch (e) {
        console.log(e);
      }
      this.dealerHand.push(this.drawCard());
      this.dealerHand.push({value: 'Hidden', suit: 'Hidden'});

      this.currentPlayerIndex = 0; // Start with the first player
      this.startTimer(); // Start the turn timer
    },
    async stand() {
      if (!this.isCurrentPlayer) {
        alert("It's not your turn!");
        return;
      }

      this.dealerHand.splice(1, 1, this.drawCard());
      while (this.calculateHandValue(this.dealerHand) < 17) {
        this.dealerHand.push(this.drawCard());
      }
      this.determineWinner();
      this.switchTurn();
    },
    async hit() {
      if (!this.isCurrentPlayer) {
        alert("It's not your turn!");
        return;
      }

      try {
        if (this.calculateHandValue(this.playerHand) < 21) {
          const drawnCard = this.drawCard();
          if (drawnCard) {
            this.playerHand.push(drawnCard); // Push the drawn card to playerHand

            if (this.calculateHandValue(this.playerHand) > 21) {
              await this.stand();
            }
          } else {
            console.error('No card drawn. Deck might be empty or not initialized properly.');
          }
        }

        if (this.lobby && this.lobby.id) {
          this.notificationService.notify("lobby" + this.lobby.id);
        } else {
          console.error('Lobby ID is missing.');
        }
        this.switchTurn();
        this.notificationService.notify("lobby" + this.lobby.id) // Switch turn after hit
      } catch (error) {
        console.error('Error in hit method:', error);
      }
    },
    calculateHandValue(hand) {
      if (!hand) {
        console.error('Hand is null or undefined.');
        return 0;
      }
      let value = 0;
      let numAces = 0;

      for (let i = 0; i < hand.length; i++) {
        const card = hand[i];
        if (card && card.value === 'A') {
          numAces++;
        } else if (card && (card.value === 'J' || card.value === 'Q' || card.value === 'K')) {
          value += 10;
        } else if (card && card.value !== 'Hidden') {
          value += parseInt(card.value);
        }
      }
      for (let i = 0; i < numAces; i++) {
        if (value + 11 <= 21) {
          value += 11;
        } else {
          value += 1;
        }
      }
      return value;
    },
    determineWinner() {
      const playerValue = this.calculateHandValue(this.playerHand);
      const dealerValue = this.calculateHandValue(this.dealerHand);

      if (playerValue > 21) {
        this.result = 'Player Busts! Dealer wins.';
        this.updateCredits();
      } else if (dealerValue > 21) {
        this.result = 'Dealer Busts! Player wins.';
        this.playerCredits += this.currentBet * 2;
        this.updateCredits();
        this.updateWins();
      } else if (playerValue === 21 && this.playerHand.length === 2) {
        this.result = 'Blackjack! Player wins!';
        this.playerCredits += this.currentBet * 2.5;
        this.updateCredits();
        this.updateWins();
      } else if (playerValue === dealerValue) {
        this.result = 'It\'s a tie!';
        this.playerCredits += this.currentBet;
        this.updateCredits();
      } else if (playerValue > dealerValue) {
        this.result = 'Player wins!';
        this.playerCredits += this.currentBet * 2;
        this.updateCredits();
        this.updateWins();
      } else {
        this.result = 'Dealer wins!';
        this.updateCredits();
      }
      this.gameOver = true;
      this.notificationService.notify("lobby" + this.lobby.id);
      this.stopTimer(); // Stop the timer when the game is over
    },
    playAgain() {
      this.gameStarted = false;
      this.gameOver = false;
      this.result = '';
      this.betPlaced = false;
      this.currentBet = 0;
      this.playerHand = [];
      this.dealerHand = [];
      this.stopTimer(); // Ensure timer is stopped when playing again
    }
  },
  computed: {
    isCurrentPlayer() {
      return this.lobby?.members[this.currentPlayerIndex]?.id === this.userId;
    }
  }
};
</script>

<style scoped>
/* Your CSS here */
.container {
  position: relative;
  height: 100vh;
}

.betBox {
  position: absolute;
  bottom: 0;
  left: 0;
  margin-bottom: 50px;
}

.cards {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

h1, h2, h3, p {
  color: white;
}

.hand {
  display: flex;
  justify-content: center;
}

.hand > * {
  margin-right: 10px;
}

.betBox {
  margin-bottom: 50px;
}

.betButtons {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
}

.btn {
  color: white;
  padding: 10px 20px;
  font-size: 18px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 35%;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn:hover {
  background-color: #238741;
  border: 1px solid black;
}

.btn:last-child {
  margin-bottom: 20px;
}

.btn-deal-cards {
  background-color: #1a713c;
}

.btn-deal-cards:hover {
  background-color: #238741;
  color: white;
}

.rules-icon {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 30px;
  height: 30px;
  border: none;
  background: transparent;
  cursor: pointer;
}

.container {
  display: flex;
  flex-direction: row;
}
</style>
