<template>
<!--  <navBar></navBar>-->
  <RouterView></RouterView>
</template>

<script>
import navBar from "@/components/NavBar.vue";

export default {
  name: "App",
  components: {
    // navBar,
  },
}
</script>

<style>
small {
  font-family: "Brush Script Std", cursive;
}
</style>
