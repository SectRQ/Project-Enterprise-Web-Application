<template>
  <div class="container">
    <img class="outline" src="../assets/outline_shop.png" alt="shop">
    <span></span>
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
}
 img{
  width: 100%;
  height: auto;
}
.outline {
  width: 100%;
  margin-left: 3%;
  margin-top: 10%;
}

.chips {
  display: flex;
  flex-direction: row;
  position: absolute;
  top: 62%;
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

</style>