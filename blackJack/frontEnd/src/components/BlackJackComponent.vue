<template>
  <navBar></navBar>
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
            <button class="btn btn-primary" @click="dealCards" :disabled="!betPlaced || gameStarted">Deal cards</button>
          </div>
        </div>
      </div>
    </div>

    <!-- Game Controls -->
    <div class="row" v-if="gameStarted && !gameOver">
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
    <!-- Result Display -->
    <div class="row" v-if="gameOver">
      <div class="col-md-12">
        <h3>{{ result }}</h3>
      </div>
    </div>
  </div>
</template>





<script>
import Card from './PlayingCard.vue';
import navBar from "@/components/NavBar.vue";

export default {
  components: {
    navBar,
    Card
  },
  data() {
    return {
      playerHand: [],
      dealerHand: [],
      gameStarted: false,
      gameOver: false,
      result: '',
      betPlaced: false,
      betAmount: 0,
      deck: []
    }
  },
  methods: {
    placeBet(amount) {
      this.betPlaced = true;
      this.betAmount = amount;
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
      this.gameStarted = true;
      this.initializeDeck();
      this.shuffleDeck();
      this.playerHand = [];
      this.dealerHand = [];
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
        } else if (card) {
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
      } else if (dealerValue > 21) {
        this.result = 'Dealer Busts! Player wins.';
      } else if (playerValue === dealerValue) {
        this.result = 'It\'s a tie!';
      } else if (playerValue > dealerValue) {
        this.result = 'Player wins!';
      } else {
        this.result = 'Dealer wins!';
      }

      this.gameOver = true;
    },
  }
}
</script>

<style scoped>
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
  justify-content: flex-start;
}

.betButtons .col-md-6 {
  margin-bottom: 10px;
}
</style>




