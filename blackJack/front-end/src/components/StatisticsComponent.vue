<template>
  <navBar></navBar>
  <div v-if="showingAccount === false">
  <div class="filter">
    <div class="filterInhoud">
      <select v-model="selectedOption" class="select">
        <option value="Wins">Wins</option>
        <option value="Credits">Credits</option>
      </select>
    </div>
  </div>

  <div class="inputContainer">
    <div class="input-group mb-3">
      <input type="text" class="form-control" placeholder="Search for a player" aria-label="Search for a player"
             aria-describedby="button-addon2" v-model="search">
    </div>
  </div>
  <div  class="card-container">
    <!--    <div class="card mb-3" v-for="statistic in statistics" :key="statistic.id">-->
    <div class="card mb-3" v-for="statistic in paginatedData" :key="statistic.id">
      <div @click="showAccount(statistic.id)"  class="row g-0 cardInfo" >
        <div class="col">
          <div class="testAndImage">
            <div class="test">{{ statistic.rank }}</div>
<!--            <img :src="statistic.profilePicture" class="img-fluid profileImg" alt="...">-->
            <img :src="statistic.profilePicturePath" class="img-fluid profileImg" alt="Profile Picture">
          </div>
        </div>
        <div class="col-md-8">
          <div class="bodyAndFlag">
            <div class="card-body">
              <p class="card-text name">Name: {{ statistic.displayName}}</p>
              <hr class="line">
              <div class="stats">
                <p class="card-text wins">Wins: {{ statistic.wins }}</p>
                <p class="card-text credits">Total credits : {{ statistic.totalCredits }}$</p>
              </div>
            </div>
            <div class="flag">
              <p class="nameCountry">Country:</p>
              <img :src="statistic.flag_Image_Path" class="flag" alt="">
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

<!--make a place to insert images  -->

    <input type="file" @change="onFilSelected">
  <button @click="onUpload">Upload</button>
  </div>
  <StatsProfile v-else ></StatsProfile>
</template>

<script>
import {Statistic} from "@/models/statistics";
import axios from 'axios';
import navBar from "@/components/NavBar.vue";
import profileBatuhan from "@/components/profileBatuhan";
import {StatisticsAdaptor} from "@/services/StatisticsAdaptor";
import StatsProfile from "@/components/StatsProfile";

export default {
  name: 'StatisticsOverview',
  inject: ['sessionService'],
  components: {navBar,StatsProfile},
  data() {
    return {
      statistics: [],
      lastId: 1,
      selectedOption: 'Wins',
      selectedStatistic: null,
      currentPage: 1,
      perPage: 4,
      search: '',
      showingAccount: false,
      selectedFile: null


    }
  },
  async created() {
    this.statistics = await this.sessionService.fetchAllUsers();
    console.log(this.statistics)
  },
  computed: {
    selectedText() {
      return this.selectedOption === 'Wins' ? ' Wins' : 'Credits';
    },
    filteredCards() {
      const lowerCaseSearch = this.search.toLowerCase();
      let filteredStatistics;

      if (this.search) {
        filteredStatistics = this.statistics.filter((statistic) => {
          return statistic.name.toLowerCase().includes(lowerCaseSearch);
        });
      } else {
        filteredStatistics = this.statistics;
      }
      if (this.selectedOption === 'Wins') {
        return filteredStatistics.sort((a, b) => b.wins - a.wins);
      } else {
        return filteredStatistics.sort((a, b) => b.totalCredits - a.totalCredits);
      }

    },
    paginatedData() {
      const start = (this.currentPage - 1) * this.perPage;
      const end = start + this.perPage;
      return this.rankedStatistics.slice(start, end);
    },
    rankedStatistics() {
      let ranking = [];
      for (let i = 0; i < this.filteredCards.length; i++) {
        let statisticWithRank = Object.assign({}, this.filteredCards[i]);
        statisticWithRank.rank = i + 1;
        ranking.push(statisticWithRank);
      }
      return ranking;
    }
  },

  methods: {
    async showAccount(id){
      // sessionStorage.setItem("profileId",id)
      // this.showingAccount=true

      this.$router.push(`/statsProfile/${id}`);


    //  Een functie aanroepen die een call maakt naar de back-end
    //    const profile = await ProfileBatuhanAdaptor.asyncFindById(id);
    //
    //   return profile;
    },
    nextPage() {
      if ((this.currentPage * this.perPage) < this.statistics.length) {
        this.currentPage++;
      }
    }
    ,
    prevPage() {
      if (this.currentPage > 1) {
        this.currentPage--;
      }
    },
    onFilSelected(event) {
     this.selectedFile = event.target.files[0];
    },
    async onUpload() {
      if (!this.selectedFile) {
        alert('Please select a file');
        return;
      }

      let formData = new FormData();
      formData.append('file', this.selectedFile);

      try {
        let response = await axios.post('/statistics/upload', formData, {
          headers: {
            'Content-Type': 'multipart/form-data'
          }
        });

        if (response.status === 200) {
          alert('File uploaded successfully');
        } else {
          alert('File upload failed');
        }
      } catch (error) {
        console.error(error);
        alert('File upload failed');
      }
    }
  }
}

</script>
<style scoped>
.inputSend {
  margin-left: 45%;
  margin-top: 5%;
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

@media (max-width: 1520px) {
  .img-fluid {
    margin-top: 10%;
  }
}

@media (max-width: 486px) {
  .img-fluid {
    width: 10%;
    height: 10%;

  }
}


@media (max-width: 768px) {
  .filterInhoud {
    margin-left: 10%;
    margin-right: 10%;
    font-size: 20px;
  }

  .img-fluid {
    margin-right: 150px;
    width: 350px;
    height: 250px;
  }

  .filter {
    margin-left: 5%;
    margin-right: 5%;
    margin-bottom: 10%;
  }

  .select {
    width: 10rem;
    height: 2rem;
  }

  .inputContainer {
    width: 80%;
    margin-left: 15%;
  }

  .card {
    margin-left: 25%;
    width: 70%;
  }

  .input-group {
    width: 60%;
    margin-left: 30%;
  }

  .name, .wins, .credits {
    font-size: 1em;
  }

  .buttonGroep {
    width: 30%;
    margin-left: 35%;
  }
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

