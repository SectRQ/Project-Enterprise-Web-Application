<template>
<!--    <app-header></app-header>-->
    <StatisticsComponent></StatisticsComponent>
<!--    <ProfilePage></ProfilePage>-->
<!--  <edit-profile></edit-profile>-->
</template>

<script>
import Header from '@/components/HeaderComponent.vue'
import Welcome from '@/components/WelcomeComponent.vue'
import StatisticsComponent from "@/components/StatisticsComponent.vue";
// import ProfilePage from '@/views/ProfilePage.vue';
// import editProfile from "@/views/editProfile.vue";


export default {
  name: "App",
  components: {
    StatisticsComponent,
    'app-header': Header,
    'app-welcome': Welcome,
    // 'ProfilePage':ProfilePage,
    // 'editProfile': editProfile
  },
}
</script>

<style>
small {
  font-family: "Brush Script Std", cursive;
}
</style>

