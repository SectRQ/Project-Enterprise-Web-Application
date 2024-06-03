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
import {ProfileBatuhanAdaptor} from "@/services/ProfileBatuhanAdaptor";
import {NotificationAdaptor} from "@/services/NotificationAdaptor";

export default {
  name: "App",
  components: {
    NavBar
  },
  computed: {
    showNavBar() {
      const routesWithNavBar = ["statistics", "profile", "editProfile", "lobby", "gamelandingpage", "friendList", "play", "shop", "profileBatuhan", "rules", "StatsProfile"];
      return routesWithNavBar.includes(this.$route.name);
    },
  },
  created() {
    console.log('App.created() called');
    this.$router.beforeEach(this.routerGuard);

  },
  methods: {
    routerGuard(to, from) {
      const routesWithNavBar = ["statistics", "profile", "profileBatuhan", "editProfile", "lobby", "gamelandingpage", "friendList", "play", "shop", "rules", "StatsProfile"];
      if (routesWithNavBar.includes(to.name)) {
        if (!this.theSessionService.isAuthenticated()) {
          console.log("Intercepted route from '" + from.name + "' to '" + to.name + "'");
          return {name: 'login'}

        }
      }
    }
  },
  provide() {
    this.theNotificationService = new NotificationAdaptor(process.env.VUE_APP_API_URL+"/notifications");
    this.theSessionService = shallowReactive(
        new SessionService(process.env.VUE_APP_API_URL + "/authentication", CONFIG.JWT_STORAGE_ITEM));
    this.theFetchInterceptor = new FetchInterceptor(this.theSessionService, this.$router)
    return {
      accountAdaptor: new accountAdaptor(process.env.VUE_APP_API_URL + "/account")
      ,
      profileBatuhan: new ProfileBatuhanAdaptor(process.env.VUE_APP_API_URL + "/profileBatuhan"),
      lobbyAdaptor: new lobbyAdaptor(process.env.VUE_APP_API_URL + "/lobby", accountAdaptor),
      notificationService: this.theNotificationService
        ,
      sessionService: this.theSessionService
      ,
      statisticsService: new StatisticsAdaptor(process.env.VUE_APP_API_URL + "/statistics")
    }
  }, beforeUnmount() {
    this.theNotificationService.disconnect();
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
