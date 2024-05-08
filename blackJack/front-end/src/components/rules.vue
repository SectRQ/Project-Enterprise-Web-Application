<template>
  <navBar></navBar>
  <div class="container rules-page-style">
    <div class="row justify-content-center">
      <div class="col-12">
        <h2 class="title">Rules of Blackjack</h2>
<!--        <div class="center-input">-->
<!--          <input type="text" class="form-control input-layout" placeholder="Search for a player" v-model="search"/>-->
<!--        </div>-->
        <div class="card-container">
          <!-- Loop through paginated rules and display them -->
          <div v-for="rule in paginatedRules" :key="rule.id" class="card mb-3">
            <div class="row g-0 cardInfo justify-content-center">
              <div class="col-md-10">
                  <div class="test">{{ rule.title }}</div>
                <div class="bodyAndFlag">
                  <div class="card-body">
                    <p class="card-text">{{ rule.text }}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="buttonGroep">
          <button class="previous" @click="prevPage">Previous</button>
          <button class="next" @click="nextPage">Next</button>
        </div>
      </div>
    </div>
  </div>
</template>





<script>
import navBar from "@/components/NavBar.vue";
export default {
  components: { navBar },
  // eslint-disable-next-line vue/multi-word-component-names
  name: "rules",
  data() {
    return {
      rules:[
        { "title": "Create Account", "text": "To play the game, users need to create an account. Then, they can log in with their email and password after adding their details." },
        { "title": "Winning ", "text": "You win when your total points reach 21." },
        { "title": "AAS", "text": "When you receive an AAS, you add 11 points to your total." },
        { "title": "KING", "text": "A KING in your hand means a total of 10 points." },
        { "title": "Queen", "text": "A Queen also gives you 10 points in total." },
        { "title": "Jack", "text": "A Jack also adds 10 points to your score." },
        { "title": "Other cards: Face value.", "text": "All other cards retain their face value; so one of 8 means 8 points." },
        { "title": "Playing with Friends", "text": "You can play the game alone, or you can also play it with your friends. Click on 'Friends' in the navigation bar and then 'Create Group'." }
      ],
      currentPage: 0,
      pageSize: 2
    }
  },
  computed: {
    paginatedRules() {
      const start = this.currentPage * this.pageSize;
      return this.rules.slice(start, start + this.pageSize);
    }
  },
  methods: {
    nextPage() {
      if ((this.currentPage + 1) * this.pageSize < this.rules.length) {
        this.currentPage++;
      }
    },
    prevPage() {
      if (this.currentPage > 0) {
        this.currentPage--;
      }
    }
  }
}
</script>




<style scoped>

/*New style*/
.rules-page-style {
  position: center;
  margin: 30px 0;
  padding: 0 20px;
  max-width: 100%;
}



.title {
  margin-top: 0;
}


@media (max-width: 930px) {
  .test {
    margin: 5%;
  }
}


@media (max-width: 1150px) {
  .card-body {
    margin-left: 8%;
    width: 140%;
  }
}


.bodyAndFlag {
  display: flex;
  gap: 5%;
}

.card {
  background-image: url('../assets/achtergrond.jpg');
  margin-top: 2%;
  margin-left: 20%;
  width: 60%;
  height: 240px;
  border-radius: 25px;
  box-shadow: 2px 2px 4px #000000;
  border-style: solid;
  border-color: black;
  border-width: 3px;
  transition: transform 0.8s ease-in-out;

}

.card:hover {
  transform: scale(3.009);
}


.test {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 33%;
  height: 5%;
  border-radius: 25px;
  background-color: green;
  color: white;
  padding: 5%;
  margin-top: 1%;
  margin-left: 1%;
  font-size: 1.5em;
  font-weight: bold;
}


.card-body {
  margin-left: 2%;
  width: 140%;
}
.card-text {
  color: white;
  font-size: 18px;
}

.buttonGroep {
  display: flex;
  justify-content: center;
  gap: 10%;
  margin-top: 5%;
}


.previous {
  background-color: #f8f9fa;
  border-color: #f8f9fa;
  color: black;
  font-weight: bold;
  border-radius: 100px;
  width: 13rem;
  height: 3rem;
  margin-bottom: 5%;

}

.next {
  background-color: #f8f9fa;
  border-color: #f8f9fa;
  color: black;
  font-weight: bold;
  border-radius: 100px;
  width: 13rem;
  height: 3rem;
}

.previous:hover {
  background-color: green;
  color: white;
}

.next:hover {
  background-color: green;
  color: white;
}



.bodyAndFlag {
  display: flex;
  gap: 5%;
}

.title {
  color: white;
  text-align: center;
  font-size: 2em;
  margin-top: 20px;
}



.card:hover {
  transform: scale(1.009);
}


.card-body {
  margin-left: 2%;
  width: 140%;
}


@media (max-width: 530px) {
  .card {
    margin-left: 28%;
  }
}

@media (max-width: 760px) {
  .previous {
    margin-left: 80%;
  }

  .next {
    margin-right: 10%;
    width: 1000px;
  }
}


@media (max-width: 930px) {

  .test {
    margin-left: 5%;
  }
}


@media (max-width: 1150px) {

  .card-body {
    margin-left: 8%;
    width: 140%;
  }
}

</style>
