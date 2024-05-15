<template>
  <div class="container">
    <img class="text-border" src="../assets/small_border.png" alt="border">
    <pre class="total-text">Total:        <span class="total-credits">{{ this.totalCreditsBefore }}</span><span v-if="chipClicked" class="total-credits"><i class="bi bi-arrow-right-short"></i>{{ this.totalCredits }}</span></pre>
    <img class="outline" src="../assets/outline_shop.png" alt="shop">
    <div class="btn-chip-container">
      <div class="chips">
        <img @click="addTwoHundred()" class="fifty" src="../assets/200.png" alt="shop">
        <img @click="addThousand()" class="five_hundred" src="../assets/1000_new.png" alt="shop">
        <img @click="addTwoThousand()" class="thousand" src="../assets/2000.png" alt="shop">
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
      chipClicked: false
    }
  },
  created() {
    this.fetchCredits()
  },
  methods: {
    async fetchCredits() {
      const currentAccountInJson = sessionStorage.getItem("token_ACC")
      const currentAccount = JSON.parse(currentAccountInJson)
      this.userId = currentAccount.id
      const fetchedAccount = await this.accountAdaptor.asyncFindById(this.userId)

      this.totalCredits = fetchedAccount.credits
      this.totalCreditsBefore = fetchedAccount.credits
    },
    addTwoHundred() {
      this.totalCredits = this.totalCredits + 200
      this.chipClicked = true
    },
    addThousand() {
      this.totalCredits = this.totalCredits + 1000
      this.chipClicked = true

    },
    addTwoThousand() {
      this.totalCredits = this.totalCredits + 2000
      this.chipClicked = true
    },
    saveCredits() {
      this.totalCreditsBefore = this.totalCredits
      this.chipClicked = false
      this.accountAdaptor.updateCredits(this.userId, this.totalCredits)
    },
    cancelCredits(){
      this.chipClicked = false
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
  top: 35%;
  left: 6%;
  font-size: 1.6em;
  font-family: 'Playfair Display', serif;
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
  margin-top: -6%;
}
.btn-chip-container{
  display: flex;
  flex-direction: column;
  align-items: center;

}
.chips {
  display: flex;
  flex-direction: row;
  position: absolute;
  top: 60%;
  left: 13%;
}
.buttons{
  margin-top: -5%;
  margin-left: 10%;
}
button{
  background: rgba(0,0,0,0.5);
  border: 3px solid darkgreen;
  margin: 5px;
}

.fifty:hover, .five_hundred:hover, .thousand:hover {
  cursor: pointer;
  transform: translateY(-30px);
  transition: transform 0.3s ease-in-out;

}

.fifty {
  padding: 10px 30px;
}

.five_hundred {
  padding: 10px 30px;
}

.thousand {
  padding: 10px 30px;
}

.text-border {
  width: 20%;
  margin-bottom: -50%;
  margin-left: 3%;
}

</style>