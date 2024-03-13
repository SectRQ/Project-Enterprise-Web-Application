<template>
<!--    <app-header></app-header>-->
    <app-welcome></app-welcome>
</template>

<script>
import Header from '@/components/HeaderComponent.vue'
import Welcome from '@/components/WelcomeComponent.vue'

export default {
  name: "App",
  components: {
    'app-header': Header,
    'app-welcome': Welcome
  },
}
</script>

<style>
small {
  font-family: "Brush Script Std", cursive;
}
</style>

