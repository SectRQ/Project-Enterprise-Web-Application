<template>
  <NavBar></NavBar>
  <h2 class="title">Your Friends</h2>
  <div class="inputContainer">

    <div class="input-group mb-3">
      <input type="text" class="form-control" placeholder="Search for a player" aria-label="Search for a player"
             aria-describedby="button-addon2" v-model="search">
    </div>
  </div>
  <div class="card mb-3" v-for="friend in filteredFriends" :key="friend.id">
    <div class="row g-0 cardInfo">
      <div class="col-md-8">
            <p class="card-text name">Display name: {{ friend.displayName }}</p>
            <hr class="line">
          </div>
        </div>
      </div>


  <div class="buttonGroep">
    <button class="previous" @click="prevPage">Previous</button>
    <button class="next" @click="nextPage">Next</button>
  </div>
</template>

<script>
import NavBar from "@/components/NavBar.vue";

export default {
  components: {NavBar},
  inject: ['accountAdaptor'],

  data() {
    return {
      search: '',
      friends: [],
      currentAccount: null,
      currentPage: 1,
      perPage: 10,
    };
  },
  async created() {
    const accountInfoString = sessionStorage.getItem('token_ACC');
    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);
    this.friends = this.currentAccount.friends;

  }, computed: {
    filteredFriends() {
      return this.friends.filter(friend => {
        // Ensure the property exists before calling toLowerCase
        return friend.name && friend.name.toLowerCase().includes(this.search.toLowerCase());
      });
    }

  },
  methods: {
    nextPage() {
      if ((this.currentPage * this.perPage) < this.friends.length) {
        this.currentPage++;
      }
    },
    prevPage() {
      if (this.currentPage > 1) {
        this.currentPage--;
      }
    }
    // ,
    // getFriends() {
    //   this.currentAccount = this.accountAdaptor.asyncFindById(this.currentAccountId)
    //   this.friends = this.currentAccount.friends
    // }
  }
};
</script>
<style scoped>
.name{
 padding-top: 10px;
  padding-bottom: 10px;
  padding-right: 200px;
  width: 22em;
  margin-left: 140px;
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

.inputContainer {
  width: 30%;
  height: 30%;
  margin-left: 37.5%;
  margin-top: 5%;
}

.input-group {
  height: 50px;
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
.card {
  background-image: url('../assets/achtergrond.jpg');
  width: 40%;
  height: 50%;
  margin-top: 5em;
  margin-left: 30%;
  display: flex;
  border-radius: 25px;
  box-shadow: 2px 2px 4px #000000;
  border-style: solid;
  border-color: black;
  border-width: 3px;
  transition: transform 0.8s ease-in-out;
}

.card:hover {
  transform: scale(1.009);
}

.name {
  color: white;
  font-size: 1.5em;
  margin-top: 5%;
  font-weight: bold;
  text-shadow: 2px 2px 4px #000000;
}

.line {
  width: 97%;
  border-top: 2px solid white;
  color: ghostwhite;
  box-shadow: 2px 2px 4px ghostwhite;
}

.card-body {
  margin-left: 2%;
  width: 140%;
}

@media (max-width: 530px) {
  .card {
    width: 75%;
    margin-left: 13%;
  }
  .buttonGroep{
    margin-right: 200px;
  }
  .name {
    font-size: 52px;
    margin-left: 100px;
  }
  .buttonGroep {
    margin-top: 30%;

  }
}
@media (max-width: 390px) {
  .card {
    width: 85%;
    margin-left: 8%;
  }
  .buttonGroep{
    margin-right: 140px;
  }
  .name {
    font-size: 82px;
    margin-left: 140px;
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
  .line {
    width: 97%;
  }

  .name {
    margin-left: 5%;
  }
}

@media (max-width: 1150px) {
  .card-body {
    margin-left: 8%;
    width: 140%;
  }
  .line {
    width: 80%;
    display: flex;
    margin-right: 15em;

  }
}
@media (max-width: 1250px) {
  .name{
    font-size: 20px;
  }
}
@media (max-width: 800px) {
  .name{
    font-size: 15px;
  }
}

@media (max-width: 990px) {
  .card-body {
    margin-left: 8%;
    width: 140%;
  }
  .line {
    width: 50%;
    display: flex;
    margin-right: 15em;

  }
}


</style>
