<script>
export default {
  name: 'StatisticsComponent',
  components: {},
  data() {
    return {
      selectedOption: 'Credits'
    }
  },
  computed: {
    selectedText() {
      return this.selectedOption === 'Credits' ? ' Credits' : 'Wins';
    }
  }
}
</script>

<template>
  <div class="filter">
    <div class="filterInhoud">
    <select v-model="selectedOption" class="select">
      <option value="Credits">Current</option>
      <option value="wins">Wins</option>
    </select>
  </div>
  </div>

  <div class="inputContainer">
    <div class="input-group mb-3">
      <input type="text" class="form-control" placeholder="Search for a player" aria-label="Search for a player"
             aria-describedby="button-addon2">
      <button class="btn btn-outline-secondary" type="button" id="button">Search</button>
    </div>
  </div>

  <div class="card mb-3">
    <div class="row g-0 cardInfo">
      <div class="col-md-4 rightpadding">
        <div class="testAndImage">
          <div class="test"> 1</div>
          <img src="../assets/recep_ivedik.png" class="img-fluid profileImg" alt="...">
        </div>
      </div>
      <div class="col-md-8">
        <div class="bodyAndFlag">
          <div class="card-body">
            <p class="card-text name">Name: CasinoKiller0229</p>
            <hr class="line">
            <div class="stats">
              <p class="card-text wins">Wins:131</p>
              <p class="card-text credits">Total Games Played: 200</p>
            </div>
          </div>
          <div class="flag">
            <p class="nameCountry">Country</p>
            <img src="../assets/turkiye.png" class="flag" alt="">
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.filterInhoud {
  margin-left: 65%;
  margin-top: 30%;
  margin-right: 10%;
  font-size: 35px;
  text-align: center;
}
.filter{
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
  margin-left: 2%;
  border-radius: 15px;
}

.bodyAndFlag {
  display: flex;
  gap: 5%;
}

.card {
  background-image: url('../assets/achtergrond.jpg');
  margin-top: 9%;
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
  width: 75%;
  margin-left: 5%;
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

</style>

