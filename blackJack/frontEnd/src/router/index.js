import {createRouter, createWebHashHistory} from "vue-router";
import StatisticsComponent from "@/components/StatisticsComponent";
import ProfilePage from "@/components/ProfilePage";
import editProfile from "@/components/editProfile";
import WelcomeComponent from "@/components/WelcomeComponent";
import LoginComponent from "@/components/LoginComponent";
import SignupComponent from "@/components/SignupComponent";
import UnkownRoute from "@/components/pathNotFound.vue"
import GameLandingPage from "@/components/gameLandingPage.vue";
import BlackJackComponent from "@/components/BlackJackComponent.vue";
import Lobby from "@/components/lobbyComponents/lobby.vue";
import FriendList from "@/components/FriendList.vue";
// import { SessionService } from "@/services/session-service"; // Adjust the path as needed
//
// // import image_test from "@/components/image_test.vue";
// const sessionService = new SessionService();

const routes = [
    { path: "/", redirect: "/home" },
    { path: '/statistics', component: StatisticsComponent},
    { path: "/play", component: BlackJackComponent },
    { path: '/profile', component: ProfilePage},
    { path: '/editProfile', component: editProfile},
    { path: '/home', component: WelcomeComponent },
    { name: 'login', path: '/login', component: LoginComponent },
    { path: '/sign-up', component: SignupComponent },
    { path: '/lobby', component: Lobby},
    { name: 'game', path: '/gamelandingpage', component: GameLandingPage},
    { path: '/friendList', component: FriendList},
    { path: '/:notFound(.*)', component: UnkownRoute },
];


export const router = createRouter({
    history: createWebHashHistory(),
    routes
})
// router.beforeEach(async (to, from) => {
//     let isAuthenticated = sessionService.isAuthenticated();
//
//     if (
//         // make sure the user is authenticated
//         !isAuthenticated &&
//         // ❗️ Avoid an infinite redirect
//         to.name !== 'login'
//     ) {
//         // redirect the user to the login page
//         return { name: 'login' }
//     }
// })

