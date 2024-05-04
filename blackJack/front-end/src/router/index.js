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
import imageStoringFireBase from "@/components/imageStoringFireBase.vue";
import profileBatuhan from "@/components/profileBatuhan.vue";
import rules from "@/components/rules.vue";


const routes = [
    {path: "/", redirect: "/home"},
    {name: 'statistics', path: '/statistics', component: StatisticsComponent},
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
    {name: 'profileBatuhan', path: '/editProfile', component: profileBatuhan},
    {name: 'rules', path: '/rules', component: rules},
];


export const router = createRouter({
    history: createWebHashHistory(),
    routes
})

