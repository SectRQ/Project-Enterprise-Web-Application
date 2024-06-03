<template>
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
            <Card v-for="(card, index) in dealerHand" :key="index" :value="card.value" :suit="card.suit" />
          </div>
          <div>
            <p>Total: {{ calculateHandValue(dealerHand) }}</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Player's Hand -->
    <div class="row justify-content-center" v-if="gameStarted">
      <div class="col-md-6">
        <h2>Your Hand</h2>
        <div class="cards">
          <div class="hand">
            <Card v-for="(card, index) in playerHand" :key="index" :value="card.value" :suit="card.suit" />
          </div>
          <div>
            <p>Total: {{ calculateHandValue(playerHand) }}</p>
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
            <p>Streak: {{this.streak}}</p>
          </div>
          <div class="col-md-6 text-right">

          </div>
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
            <button v-if="betPlaced && !gameStarted && currentBet !== 0" class="btn btn-deal-cards" @click="dealCards">Deal cards</button>


          </div>
        </div>
      </div>
    </div>

    <!-- Game Controls -->
    <div class="row" v-if="gameStarted && !gameOver">
      <div class="col-md-12">
        <div class="row">
          <div class="col-md-6">
            <button class="btn-play" @click="hit">Hit</button>
          </div>
          <div class="col-md-6">
            <button class="btn-play" @click="stand">Stand</button>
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


export default {
  components: {
    Card
  },
  inject: ['sessionService', "accountAdaptor","lobbyAdaptor"],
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
      totalGamesPlayed: 0,
      // streak variabele en win boolean - added
      streak: 0,
      won: false
    }
  },

  mounted() {
    this.fetchUserProfilee();

  },
  created() {
    if (sessionStorage.getItem("idLobby")) {
      this.lobby=this.lobbyAdaptor.asyncFindById(sessionStorage.getItem("idLobby"))
    }
    else{this.lobby= this.lobbyAdaptor.asyncFindById(sessionStorage.getItem("joinedLobbyId"))}
  }
  ,

  methods: {
    placeBet(amount) {
      if (this.playerCredits >= amount) {
        this.currentBet += amount;
        this.playerCredits -= amount;
        this.betPlaced = true; // Added to enable the deal cards button after placing a bet
      } else {
        alert("You don't have enough credits to place this bet!");
      }
    },


    async fetchUserProfilee(){
      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);

      // zet session id naar userId
      this.userId = accountInfo.id;

      const account = await this.sessionService.fetchUserProfile(this.userId);
      this.playerCredits = account.credits
      this.matchesWon = account.matchesWon
      this.totalGamesPlayed = account.totalGamesPlayed

      // fetch de streak van de bijbehorende account - added
      this.streak = account.streak
    },

    async updateWins() {
      this.matchesWon++;
      await this.accountAdaptor.updateWins(this.userId, this.matchesWon);
    },

    async updateGamesPlayed() {
      this.totalGamesPlayed++;
      await this.accountAdaptor.updateGamesPlayed(this.userId, this.totalGamesPlayed);
    },

    // als "won" true is dan streak +1, als "won" false is dan streak reset - added
    async updateTheStreak() {
      if (this.won) {
        this.streak++;
      } else {
        this.streak = 0;
      }
      // update streak request sturen naar backend na elke potje
      await this.accountAdaptor.updateStreak(this.userId, this.streak);
    },

    async updateCredits() {
      await this.accountAdaptor.updateCredits(this.userId, this.playerCredits);
    },



    initializeDeck() {
      const suits = ['Hearts', 'Diamonds', 'Clubs', 'Spades'];
      const values = ['2', '3', '4', '5', '6', '7', '8', '9', '10', 'J', 'Q', 'K', 'A'];

      let deck = [];
      for (let suit of suits) {
        for (let value of values) {
          deck.push({ value, suit });
        }
      }
      this.deck = deck;
    },
    shuffleDeck() {
      for (let i = this.deck.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [this.deck[i], this.deck[j]] = [this.deck[j], this.deck[i]];
      }
    },
    drawCard() {
      return this.deck.pop();
    },
    dealCards() {
      if (this.currentBet === 0) { // Check if the current bet is zero
        alert("Please place a bet before dealing cards.");
        return;
      }
      this.gameStarted = true;
      this.initializeDeck();
      this.shuffleDeck();
      this.playerHand = [];
      this.dealerHand = [];
      this.updateCredits();
      // Deal 2 cards to the player
      for (let i = 0; i < 2; i++) {
        this.playerHand.push(this.drawCard());
      }
      // Deal 2 cards to the dealer, hiding one
      this.dealerHand.push(this.drawCard());
      this.dealerHand.push({ value: 'Hidden', suit: 'Hidden' });
    },

    stand() {
      // Reveal the hidden card
      this.dealerHand.splice(1, 1, this.drawCard());
      // Dealer's turn
      while (this.calculateHandValue(this.dealerHand) < 17) {
        this.dealerHand.push(this.drawCard());
      }
      // Determine winner
      this.determineWinner();
    },
    hit() {
      if (this.calculateHandValue(this.playerHand) < 21) {
        this.playerHand.push(this.drawCard());
        if (this.calculateHandValue(this.playerHand) > 21) {
          this.stand(); // Automatically trigger stand if player busts
        }
      }
    },
    calculateHandValue(hand) {
      let value = 0;
      let numAces = 0;

      for (let i = 0; i < hand.length; i++) {
        const card = hand[i];
        if (card && card.value === 'A') {
          numAces++;
        } else if (card && (card.value === 'J' || card.value === 'Q' || card.value === 'K')) {
          value += 10;
        } else if (card && card.value !== 'Hidden') { // Skip the "Hidden" card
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

    async determineWinner() {
      const playerValue = this.calculateHandValue(this.playerHand);
      const dealerValue = this.calculateHandValue(this.dealerHand);

      // als de streak >= 5 dan reset de streak - added
      if (this.streak >= 5) {
        this.streak = 0;

        // zet de claimed credits naar false (want nieuwe streak = niks geclaimed in shop) - added
        this.claimedThousand = false;
        this.claimedTwoThousand = false;
        await this.accountAdaptor.updateClaimed(this.userId, this.claimedThousand, this.claimedTwoThousand);
        await this.accountAdaptor.updateStreak(this.userId, this.streak)
      }

      // Update total games played
      await this.updateGamesPlayed();

      if (playerValue > 21) {
        this.result = 'Player Busts! Dealer wins.';
        // als dealer wint dan word "won" false, en await voor UpdateStreak, credits en wins
        this.won = false



      } else if (dealerValue > 21) {
        this.result = 'Dealer Busts! Player wins.';
        await this.updateWins()
        this.playerCredits += this.currentBet * 2;

        this.won = true


      } else if (playerValue === 21 && this.playerHand.length === 2) { // Check for blackjack
        this.result = 'Blackjack! Player wins!';
        await this.updateWins()
        this.playerCredits += this.currentBet * 2.5; // Blackjack pays 3:2

        this.won = true


      } else if (playerValue === dealerValue) {
        this.result = 'It\'s a tie!';
        this.playerCredits += this.currentBet;

      } else if (playerValue > dealerValue) {
        this.result = 'Player wins!';
        await this.updateWins()
        this.playerCredits += this.currentBet * 2;

        this.won = true


      } else {
        this.result = 'Dealer wins!';

        this.won = false


      }
      // Update Streak
      await this.updateTheStreak()
      // Update Credits
      await this.updateCredits()

      this.gameOver = true;
    },
    playAgain() {
      this.gameStarted = false;
      this.gameOver = false;
      this.result = '';
      this.betPlaced = false;
      this.currentBet = 0;
      this.playerHand = [];
      this.dealerHand = [];
    }
  }
}
</script>

<style scoped>

.container {
  position: relative;
  height: 100vh;
  padding: 10px;
}

.betBox {
  position: absolute;
  bottom: 0;
  left: 0;
  margin-bottom: 50px;
}

.card {
  width: 185px;
  height: 260px;
}


.cards {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  margin-bottom: 20px;
}

.total {
  margin-top: 10px;
  text-align: center;
}

h1, h2, h3, p {
  color: white;
  text-align: center;
}

.hand {
  display: flex;
  flex-wrap: nowrap;
  justify-content: center;
}

.hand > * {
  margin-right: 10px;
  margin-bottom: 10px;
}

.betBox {
  margin-bottom: 50px;
}

.betButtons {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
}
.btn-play{
  color: white;
  padding: 10px 20px;
  font-size: 18px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 100%;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}
.btn {
  color: white;
  padding: 10px 20px;
  font-size: 18px;
  margin: 10px;
  background-color: #1a713c;
  border: 1px solid black;
  width: 100%;
  max-width: 150px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn:hover {
  background-color: #238741;
  border: 1px solid black;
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

/* Media Queries */
@media (max-width: 767px) {
  .container {
    padding: 5px;
  }

  .btn {
    font-size: 14px;
    padding: 5px 10px;
    max-width: 100px;
  }

  .card {
    width: 75px;
    height: 100px;
  }

  .hand > * {
    margin-right: 5px;
    margin-bottom: 5px;
  }
}

.btn-play {
  padding: 5px 15px;
}
</style>



