<template>
  <navBar></navBar>
  <div class="container rules-page-style">
    <div class="row justify-content-center">
      <div class="col-12">
        <h2 class="title">Rules of Blackjack</h2>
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
  name: "rules",
  data() {
    return {
      rules: [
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
    };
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
};
</script>

<style scoped>
.rules-page-style {
  position: center;
  margin: 30px 0;
  padding: 0 20px;
  max-width: 100%;
}

.title {
  margin-top: 0;
  color: white;
  text-align: center;
  font-size: 2em;
  margin-top: 20px;
}

.card-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.card {
  background-image: url('../assets/achtergrond.jpg');
  margin-top: 2%;
  width: 60%;
  height: 240px;
  border-radius: 25px;
  box-shadow: 2px 2px 4px #000000;
  border: 3px solid black;
  transition: transform 0.8s ease-in-out;
}

.card:hover {
  transform: scale(1.009);
}

.card-body {
  width: 100%;
  padding: 10px;
}

.card-text {
  color: white;
  font-size: 18px;
}

.test {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: auto;
  border-radius: 25px;
  background-color: green;
  color: white;
  padding: 10px;
  margin-top: 10px;
  font-size: 1.5em;
  font-weight: bold;
}

.buttonGroep {
  display: flex;
  justify-content: center;
  gap: 10%;
  margin-top: 5%;
}

.previous, .next {
  background-color: #f8f9fa;
  border-color: #f8f9fa;
  color: black;
  font-weight: bold;
  border-radius: 100px;
  width: 13rem;
  height: 3rem;
}

.previous:hover, .next:hover {
  background-color: green;
  color: white;
}

@media (max-width: 1150px) {
  .card {
    width: 80%;
  }
}

@media (max-width: 930px) {
  .card {
    width: 100%;
  }

  .card-body {
    width: 100%;
  }

  .test {
    font-size: 1.2em;
    padding: 8px;
  }
}

@media (max-width: 760px) {
  .previous, .next {
    width: 10rem;
  }
}

@media (max-width: 530px) {
  .previous, .next {
    width: 8rem;
    height: 2.5rem;
  }

  .test {
    font-size: 1em;
    padding: 6px;
  }

  .card-text {
    font-size: 14px;
  }
}
</style>
