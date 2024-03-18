<template xmlns="http://www.w3.org/1999/html">
  <div class="title-container">
    <h1 class="title_black">Black</h1>
    <h1 class="title_jack">jack</h1>
  </div>

  <div class="button-container">
    <router-link to="/sign-up" class="ssss"> <img src="../assets/play_button.png" alt="Play"></router-link>
  </div>
</template>

<script>
export default {
  name: "app-welcome",
}
</script>

<style scoped>
.title-container {
  display: flex;
  justify-content: center;
  align-items: center;
  margin: 130px ;
}

.title_jack, .title_black {
  font-size: 9.5em;
}

.title_jack {
  margin-right: 20px; /* Adjust as needed */
  color: red;
}

.title_black {
  margin-left: 20px; /* Adjust as needed */
  color: black;

}

.button-container {
  display: flex;
  justify-content: center;
  margin: 20px; /* Adjust as needed */
}

.button-container img {
  width: 100px; /* Adjust image size */
  height: 50px; /* Maintain aspect ratio */
  cursor: pointer;
  top: 10%;
  margin: 30px; /* Adjust spacing between buttons */
}
@media (max-width: 866px) {
  .title_black {
    font-size: 6em;

  }
  .title_jack{
    font-size: 6em;
  }

}
@media (max-width: 686px) {
  .title_black {
    font-size: 4em;

  }
  .title_jack{
    font-size: 4em;
  }

}

@media (max-width: 320px) {
 .ssss{
   margin-top: 80%;
 }

}


</style>
