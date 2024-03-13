<template>
<!--    <app-header></app-header>-->
    <app-welcome></app-welcome>
    <ProfilePage></ProfilePage>
  <edit-profile></edit-profile>
    <small>Powered by VUE.JS</small>
</template>

<script>
import Header from '@/components/HeaderComponent.vue'
import Welcome from '@/components/WelcomeComponent.vue'
import ProfilePage from '@/views/ProfilePage.vue';
import editProfile from "@/views/editProfile.vue";


export default {
  name: "App",
  components: {
    'app-header': Header,
    'app-welcome': Welcome,
    'ProfilePage':ProfilePage,
    'editProfile': editProfile
  },
}
</script>

<style>
small {
  font-family: "Brush Script Std", cursive;
}
</style>

