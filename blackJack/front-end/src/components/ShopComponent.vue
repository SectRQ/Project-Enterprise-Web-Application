<template>
  <div class="container">
    <img class="text-border" src="../assets/text-border.png" alt="border">
    <div class="total-text">Total credits: </div>
    <img class="outline" src="../assets/outline_shop.png" alt="shop">
    <div class="chips">
      <img class="fifty" src="../assets/50.png" alt="shop">
      <img class="five_hundred" src="../assets/500.png" alt="shop">
      <img class="thousand" src="../assets/1000.png" alt="shop">
    </div>
  </div>
</template>

<script>
export default {
  name: "ShopComponent"
}
</script>

<style scoped>
.container{
  position: relative;
  text-align: left;
  color: white;
}
.total-text{
  position: absolute;
  top: 36.5%;
  left: 6%;
  font-size: 1.7em;
}
img{
  width: 100%;
  height: auto;
}
.outline {
  margin-left: 3%;
  margin-top: 5%;
}

.chips {
  display: flex;
  flex-direction: row;
  position: absolute;
  top: 60%;
  left: 13%;
}
.fifty:hover, .five_hundred:hover, .thousand:hover {
  cursor:pointer;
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
.text-border{
  width: 25%;
  margin-bottom: -50%;
  margin-left: 3%;
}

</style>