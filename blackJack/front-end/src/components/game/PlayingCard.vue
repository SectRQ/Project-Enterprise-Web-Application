<template>
  <div class="card" v-if="!isHidden">
    <img :src="cardImageUrl" :alt="`${value} of ${suit}`" class="card-image"/>
  </div>
  <div class="card" v-else>
    <img src="../../assets/cards/Hidden_hidden.png" alt="Hidden Card" class="card-image"/>
  </div>
</template>

<script>
export default {
  props: {
    value: String,
    suit: String
  },
  computed: {
    isHidden() {
      return this.value === 'Hidden' && this.suit === 'Hidden';
    },
    cardImageUrl() {
      if (this.isHidden) return '';
      try {


        const suitName = this.suit.toLowerCase();
        let valueName = this.value.toLowerCase();

        if (valueName === 'j') valueName = 'jack';
        else if (valueName === 'q') valueName = 'queen';
        else if (valueName === 'k') valueName = 'king';
        else if (valueName === 'a') valueName = 'ace';
        return require(`@/assets/cards/${suitName}_${valueName}.png`);
      } catch (e) {
        console.log(e)
      }
    }
  }
}
</script>

<style scoped>
.card {
  width: 100px;
  height: 150px;
  position: relative;
}

.card img.card-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
  background-color: transparent;
}
</style>
