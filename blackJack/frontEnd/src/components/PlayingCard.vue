<template>
  <div class="card" :class="{ 'red': isRed() }">
    <span>{{ value }}</span>
    <span>{{ suit }}</span>
  </div>
</template>

<script>
export default {
  props: {
    value: String,
    suit: String
  },
  methods: {
    isRed() {
      return this.suit === 'Hearts' || this.suit === 'Diamonds';
    }
  }
}
</script>

<style scoped>
.card {
  border: 2px solid #000;
  width: 100px;
  height: 150px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  align-items: center;
  padding: 5px;
}

.red {
  color: red;
}
</style>
