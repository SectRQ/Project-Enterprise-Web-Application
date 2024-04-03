<template>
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

export default {
  name: "App",
  components: {
    // navBar,
  },
  provide() {
    this.theSessionService = shallowReactive(
        new SessionService(CONFIG.BACKEND_URL + "/authentication", CONFIG.JWT_STORAGE_ITEM));
    this.theFetchInterceptor = new FetchInterceptor(this.theSessionService, this.$router)
    return {
      accountAdaptor: new accountAdaptor(CONFIG.BACKEND_URL + "/account")
      ,
      lobbyAdaptor: new lobbyAdaptor(CONFIG.BACKEND_URL + "/lobby",accountAdaptor)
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
