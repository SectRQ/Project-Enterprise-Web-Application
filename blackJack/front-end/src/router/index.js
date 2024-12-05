import {createRouter, createWebHashHistory} from "vue-router";
import StatisticsComponent from "@/components/StatisticsComponent";
import ProfilePage from "@/components/ProfilePage";
import WelcomeComponent from "@/components/WelcomeComponent";
import LoginComponent from "@/components/authentication/LoginComponent.vue";
import SignupComponent from "@/components/authentication/SignupComponent";
import UnkownRoute from "@/components/pathNotFound.vue"
import GameLandingPage from "@/components/gameLandingPage.vue";
import BlackJackComponent from "@/components/game/BlackJackComponent.vue";
import Lobby from "@/components/lobbyComponents/lobby.vue";
import FriendList from "@/components/FriendList.vue";
import imageStoringFireBase from "@/components/imageStoringFireBase.vue";
import profileBatuhan from "@/components/profile/Profile.vue";
import rules from "@/components/rules.vue";
import StatsProfile from "@/components/profile/StatsProfile.vue";
import shopComponent from "@/components/ShopComponent";
import statisticsComponent from "@/components/StatisticsComponent.vue";
import blackJackComponentMultiplayer from "@/components/game/BlackJackComponentMultiplayer.vue";
import passwordResetComponent from "@/components/authentication/PasswordResetComponent";
import ResetLinkComponent from "@/components/authentication/ResetLinkComponent";
import WachtwoordWijzigen from "@/components/WachtwoordWijzigen";


const routes = [
    {path: "/", redirect: "/home"},
    {name: 'statistics', path: '/statistics',component: StatisticsComponent},
    {name: 'play', path: "/play", component: BlackJackComponent},
    {name: 'profile', path: '/', component: ProfilePage},
    {name: 'home', path: '/home', component: WelcomeComponent},
    {name: 'login', path: '/login', component: LoginComponent},
    {name: 'sign-up', path: '/sign-up', component: SignupComponent},
    {name: 'lobby', path: '/lobby', component: Lobby},
    {name: 'gamelandingpage', path: '/gamelandingpage', component: GameLandingPage},
    {name: 'friendList', path: '/friendList', component: FriendList},
    {name: 'notfound', path: '/:notFound(.*)', component: UnkownRoute},
    {name: 'imageStoringFireBase', path: '/imageStoringFireBase', imageStoringFireBase},
    {name: 'profileBatuhan', path: '/profile', component: profileBatuhan},
    {name: 'rules', path: '/rules', component: rules},
    {name: 'StatsProfile', path: '/statsProfile/:id', component: StatsProfile},
    {name: 'shop', path: '/shop', component: shopComponent},
    {name: 'blackJackComponentMultiplayer',path: '/multiplayer',component: blackJackComponentMultiplayer},
    {name: 'password-reset', path: '/passwordReset', component: passwordResetComponent},
    {name: 'password-reset-link', path: '/passwordResetLink', component: ResetLinkComponent},
    {name: 'wachtwoord-wijzigen', path: '/wachtwoordWijzigen', component: WachtwoordWijzigen},



];


export const router = createRouter({
    history: createWebHashHistory(),
    routes
})

