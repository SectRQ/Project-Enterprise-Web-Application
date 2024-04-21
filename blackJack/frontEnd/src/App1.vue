<template>
  <nav-bar v-if="showNavBar"></nav-bar>
  <RouterView></RouterView>
</template>

<script>

import navBar from "@/components/NavBar.vue";
import {SessionService} from "@/services/session-service";
import {shallowReactive} from "vue";
import CONFIG from '@/app-config.js'
import {FetchInterceptor} from "@/services/fetch-interceptor";
import {lobbyAdaptor} from "@/services/lobbyAdaptor";
import {accountAdaptor} from "@/services/accountAdaptor";
import {StatisticsAdaptor} from "@/services/StatisticsAdaptor";
import NavBar from "@/components/NavBar";

export default {
  name: "App",
  components: {
    NavBar
  },
  computed: {
    showNavBar() {
      // Define an array of route names where the navigation bar should be shown
      const routesWithNavBar = ["statistics", "profile", "editProfile", "lobby", "gamelandingpage", "friendList", "play"];
      return routesWithNavBar.includes(this.$route.name);
    },
  },
  created() {
    console.log('App.created() called');
    this.$router.beforeEach(this.routerGuard);

  },
  methods: {
    routerGuard(to, from) {
      if (to.name === "gamelandingpage") {
        if (!this.theSessionService.isAuthenticated()) {
          console.log("Intercepted route from '" + from.name + "' to '" + to.name + "'");
          return {name: 'login'}

        }
      }
    }
  },
  provide() {
    this.theSessionService = shallowReactive(
        new SessionService(CONFIG.BACKEND_URL + "/authentication", CONFIG.JWT_STORAGE_ITEM));
    this.theFetchInterceptor = new FetchInterceptor(this.theSessionService, this.$router)
    return {
      accountAdaptor: new accountAdaptor(CONFIG.BACKEND_URL + "/account")
      ,
      lobbyAdaptor: new lobbyAdaptor(CONFIG.BACKEND_URL + "/lobby", accountAdaptor)
      ,
      sessionService: this.theSessionService
      ,
      statisticsService: new StatisticsAdaptor(CONFIG.BACKEND_URL + "/statistics")
    }
  },
  unmounted() {
    console.log("App.mounted() has been called. ")
    this.theFetchInterceptor.unregister();
  }
}
</script>

<style>
small {
  font-family: "Brush Script Std", cursive;
}
</style>
