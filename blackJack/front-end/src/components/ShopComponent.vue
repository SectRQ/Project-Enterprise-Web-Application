<template>
  <div class="container">
    <img class="text-border" src="../assets/small_border.png" alt="border">
    <pre class="total-text">Total:        <span class="total-credits">{{ this.totalCreditsBefore }}</span><span v-if="chipClicked" class="total-credits"><i class="bi bi-arrow-right-short"></i>{{ this.totalCredits }}</span></pre>
    <img class="outline" src="../assets/outline_shop_2.png" alt="shop">
    <img class="outline_mobile" src="../assets/mobile_outline.png" alt="shop">

    <div class="btn-chip-container">
      <div class="chips">
        <span class="time">{{formattedTime}}</span>
        <img v-if="timerCount === 0" @click="addTwoHundred()" class="two-hundred chip" id="twoHundred" src="../assets/200.png" alt="shop">
        <img v-else class="two-hundred-off chip" id="twoHundred" src="../assets/200.png" alt="shop">

        <img v-if="this.streak >= 3 && !this.claimedThousand" @click="addThousand()" class="thousand chip" src="../assets/1000_new.png" alt="shop">
        <img v-else class="thousand-off chip" src="../assets/1000_new.png" alt="shop">

        <img v-if="this.streak === 5 && !this.claimedTwoThousand" @click="addTwoThousand()" class="two-thousand chip" src="../assets/2000.png" alt="shop">
        <img v-else class="two-thousand-off chip" src="../assets/2000.png" alt="shop">

      </div>
      <div class="buttons">
        <button v-if="chipClicked" @click="saveCredits()" class="btn btn-primary rounded-circle">save</button>
        <button v-else disabled class="btn rounded-circle">save</button>

        <button v-if="chipClicked" @click="cancelCredits()" class="btn btn-primary rounded-circle">cancel</button>
        <button v-else disabled class="btn rounded-circle">cancel</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "ShopComponent",
  inject: ['accountAdaptor'],
  data() {
    return {
      totalCredits: 0,
      totalCreditsBefore: 0,
      userId: 0,
      chipClicked: false,
      timerCount: 300,
      streak: 0,
      claimedThousand: null,
      claimedTwoThousand: null,
    }
  },
  created() {
    this.countDownTimer();
    this.fetchCredits();
    this.timerCount = localStorage.getItem('timerCount') ? parseInt(localStorage.getItem('timerCount')) : 300;

  },
  methods: {
    // fetch the user with its credits and streak
    async fetchCredits() {
      const currentAccountInJson = sessionStorage.getItem("token_ACC");
      const currentAccount = JSON.parse(currentAccountInJson);

      this.userId = currentAccount.id;
      const fetchedAccount = await this.accountAdaptor.asyncFindById(this.userId);

      this.totalCredits = fetchedAccount.credits;
      this.totalCreditsBefore = fetchedAccount.credits;
      this.streak = fetchedAccount.streak;
      this.claimedThousand = fetchedAccount.claimedThousand;
      this.claimedTwoThousand = fetchedAccount.claimedTwoThousand;
    },

    // Claim 200 after timer runs out
    addTwoHundred() {
      this.totalCredits = this.totalCredits + 200
      this.chipClicked = true
    },

    // Claim 1000 after a streak of three
    async addThousand() {
      if (this.streak >= 3 && !this.claimedThousand){
        this.totalCredits = this.totalCredits + 1000
        this.chipClicked = true
        this.claimedThousand = true;
        await this.accountAdaptor.updateClaimed(this.userId, this.claimedThousand, this.claimedTwoThousand)
      }
    },

    // Claim 2000 after a streak of five
    async addTwoThousand() {
     if (this.streak === 5 && !this.claimedTwoThousand){
       this.totalCredits = this.totalCredits + 2000
       this.chipClicked = true
       this.claimedTwoThousand = true
       await this.accountAdaptor.updateClaimed(this.userId, this.claimedThousand, this.claimedTwoThousand)

     }
    },
    // save the credits after claiming
    saveCredits() {
      this.totalCreditsBefore = this.totalCredits
      this.chipClicked = false
      this.accountAdaptor.updateCredits(this.userId, this.totalCredits)
    },
    cancelCredits(){
      this.chipClicked = false
    },

    // Methode telt af van de timerCount variabele en slaat de timerCount op in localStorage
    countDownTimer(){
      if (this.timerCount > 0){
        setTimeout(()=>{
          this.timerCount -= 1
          localStorage.setItem('timerCount', this.timerCount);
          this.countDownTimer()
        }, 1000)
      } else{
        localStorage.removeItem('timerCount');
      }
    },
  },
  // format the seconds to minutes
  computed: {
    formattedTime() {
      const minutes = Math.floor(this.timerCount / 60);
      const remainingSeconds = this.timerCount % 60;
      return `${String(minutes).padStart(2, '0')}:${String(remainingSeconds).padStart(2, '0')}`;
    }
  },

  // Watch the credits for 200 credits being claimed when the timer is at 0, and reset it
  watch: {
    totalCredits(newCredits, oldCredits) {
      if (newCredits - oldCredits === 200 && this.timerCount === 0) {
        this.timerCount = 300
        this.countDownTimer()
        // start timer again
      }
    }
  }
}
</script>

<style scoped>
.container {
  position: relative;
  text-align: left;
  color: white;
}

.total-text {
  position: absolute;
  top: 320px;
  left: 6%;
  font-size: 1.5em;
  font-family: 'Playfair Display', serif;
}
.text-border {
  width: 20%;
  margin-bottom: -50%;
  margin-left: 3%;
}

.total-credits {
  border-bottom: 2px solid darkgreen;
}

img {
  width: 100%;
  height: auto;
}

.outline {
  margin-left: 3%;
}
.btn-chip-container{
  display: flex;
  flex-direction: column;
  align-items: center;

}
.time{
  position: fixed;
}
.chips {
  display: flex;
  flex-direction: row;
  position: absolute;
  top: 60%;
  left: 13%;
}
.buttons{
  margin-top: -6%;
  margin-left: 10%;
}
button{
  background: rgba(0,0,0,0.5);
  border: 3px solid darkgreen;
  margin: 5px;
}

.two-hundred:hover, .thousand:hover, .two-thousand:hover{
  cursor: pointer;
  transform: translateY(-30px);
  transition: transform 0.3s ease-in-out;

}

.two-hundred-off {
  padding: 10px 30px;
  opacity: 0.5;
}
.two-hundred{
  padding: 10px 30px;
}

.thousand-off{
  padding: 10px 30px;
  opacity: 0.5;
}
.thousand{
  padding: 10px 30px;
}

.two-thousand-off{
  padding: 10px 30px;
  opacity: 0.5;

}
.two-thousand{
  padding: 10px 30px;

}
.outline_mobile{
  display: none;
}

@media only screen and (max-width: 768px) {
  .outline{
    display: none;
    /*background-image: url('../assets/mobile_outline.png');*/
  }
  .outline_mobile{
    display: block;
  }
  .text-border{
    display: none;
  }
  .total-text {
    position: absolute;
    top: 100px;
    left: 5%;
    font-size: 1em;
    font-family: 'Playfair Display', serif;
  }
  .chips {
    display: flex;
    flex-direction: column;
    position: absolute;
    top: 45%;
    left: 25%;
  }
  .chip {
    width: 200px;
  }
  .buttons{
    margin-top: -17%;
    margin-right: 10%;
  }
  .time{
    position: fixed;
  }
}

</style>