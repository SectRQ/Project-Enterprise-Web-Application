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
      <div class="col">
        <!--        <div class="testAndImage">-->
        <!--          <div class="test">{{ statistic.rank }}</div>-->
        <!--          <img :src="statistic.profilePicture" class="img-fluid profileImg" alt="...">-->
        <!--        </div>-->
      </div>
      <div class="col-md-8">
        <div class="bodyAndFlag">
          <div class="card-body">
            <p class="card-text name">Display name: {{ friend.displayName }}</p>
            <hr class="line">
            <div class="stats">
              <p class="card-text wins">friends {{ 5 }}</p>
              <p class="card-text credits">Role: {{ friend.role }}$</p>
            </div>
          </div>
          <!--          <div class="flag">-->
          <!--            <p class="nameCountry">Country:</p>-->
          <!--            <img :src="statistic.flag" class="flag" alt="">-->
          <!--          </div>-->
        </div>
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
    }
        ;
  },
  async created() {
    const accountInfoString = sessionStorage.getItem('token_ACC');
    // Parse the JSON string into a JavaScript object to use the info
    const accountInfo = JSON.parse(accountInfoString);

    this.currentAccount = await this.accountAdaptor.asyncFindById(accountInfo.id);
    this.friends = this.currentAccount.friends;

  }, computed: {
    filteredFriends() {
      const lowerCaseSearch = this.search.toLowerCase();
      return this.friends.filter((friend) => {
        return friend.displayName.toLowerCase().includes(lowerCaseSearch);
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

.filterInhoud {
  margin-left: 65%;
  margin-top: 30%;
  margin-right: 10%;
  font-size: 35px;
  text-align: center;
}

.filter {
  float: right;
  margin-top: 3%;
  margin-left: 10%;
  margin-right: 10%;
}

.select {
  background-color: #f8f9fa;
  border-color: #f8f9fa;
  color: black;
  font-weight: bold;
  border-radius: 100px;
  width: 13rem;
  height: 3rem;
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

#button {
  color: white;
  background-color: green;
  border-color: blue;
}

.flag {
  width: 70%;
  height: 30%;
  margin-bottom: 2%;
  margin-top: 3%;
  margin-left: 2%;
  border-radius: 15px;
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
  margin-top: 2%;
  margin-left: 20%;
  width: 60%;
  height: 50%;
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

.nameCountry {
  color: white;
  font-size: 1.5em;
  margin-left: 15%;
  font-weight: bold;
  text-shadow: 2px 2px 4px #000000;
}

.test {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 20%;
  height: 10%;
  border-radius: 25px;
  background-color: limegreen;
  color: white;
  padding: 5%;
  margin-top: 5%;
  margin-left: 5%;
  font-size: 1.5em;
  font-weight: bold;
}

.testAndImage {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.profileImg {
  width: 50%;
  margin-left: 1%;
  margin-right: 8%;
  margin-top: 3%;
  border-radius: 25px;
}

.name {
  color: white;
  font-size: 1.5em;
  margin-top: 5%;
  font-weight: bold;
  text-shadow: 2px 2px 4px #000000;
}

.wins {
  color: white;
  font-size: 1.5em;
  margin-top: 1%;
  font-weight: bold;
  text-shadow: 2px 2px 4px #000000;
}

.credits {
  font-size: 1.5em;
  margin-top: 1%;
  font-weight: bold;
  color: white;
  text-shadow: 2px 2px 4px #000000;
}

.line {
  width: 97%;
  border-top: 2px solid white;
  color: ghostwhite;
  box-shadow: 2px 2px 4px ghostwhite;
}

.stats {
  display: flex;
  gap: 10%;
}

.card-body {
  margin-left: 2%;
  width: 140%;
}

.img-fluid {
  width: 48%;
  height: 40%;
  justify-content: center;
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
  .nameCountry {
    margin-right: 100px;
  }


  .test {
    margin-left: 5%;
  }

  .credits {
    margin-left: 5%;
  }

  .line {
    width: 97%;
  }

  .flag {
    width: 50%;
  }

  .nameCountry {
    margin-left: 5%;
  }

  .stats {
    margin-left: 5%;
  }

  .nameCountry {
    font-size: 12px;
    width: 50%;
  }

  .name {
    margin-left: 5%;
  }

  .wins {
    margin-left: 5%;
  }

  .profileImg {
    width: 50%;
    margin-left: 5%;
  }


}

@media (max-width: 848px) {
  .flag {
    width: 40%;
    height: 30%;
    margin-bottom: 2%;
    margin-left: 2%;
    border-radius: 15px;
  }
}

@media (max-width: 1150px) {
  .profileImg {
    margin-top: 50px;
    margin-right: 150px;
    width: 10rem;
    height: 10rem;
  }

  .card-body {
    margin-left: 8%;
    width: 140%;
  }
}

@media (max-width: 1350px) {
  .select {
    margin-right: 100px;
  }
}
</style>
