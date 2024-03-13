<template xmlns="http://www.w3.org/1999/html">
  <div>
    <h1>Blackjack</h1>
    <div class="button-container">
      <img src="../assets/play_button.png" alt="Play" >
      <img src="../assets/settings_button.png" alt="Settings">
    </div>
  </div>
</template>

<script>
export default {
  name: "app-welcome",

}
</script>

<style scoped>
h1 {
  margin-top: 130px;
  text-align: center;
  font-size: 9.5em;
  display: flex;
}

.button-container {
  display: flex;
  justify-content: center;
  margin-top: 20px; /* Adjust as needed */
}

.button-container img {
  width: 100px; /* Adjust image size */
  height: 50px; /* Maintain aspect ratio */
  cursor: pointer;
  margin: 0 10px; /* Adjust spacing between buttons */
}

</style>
