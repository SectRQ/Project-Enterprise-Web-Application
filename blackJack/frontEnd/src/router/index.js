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
import imageTest from "@/components/image_test.vue";

const routes = [
    {path: "/", redirect: "/home"},
    {path: '/statistics', component: StatisticsComponent,},
    {path: "/play", component: BlackJackComponent},
    {path: '/profile', component: ProfilePage},
    {path: '/editProfile', component: editProfile},
    {path: '/home', component: WelcomeComponent},
    {path: '/logout', component: LoginComponent},
    {path: '/sign-up', component: SignupComponent},
    {path: '/lobby', component: Lobby},
    {path: '/gamelandingpage', component: GameLandingPage},
    {path: '/friendList', component: FriendList},
    {path: '/:notFound(.*)', component: UnkownRoute},
    {path: '/image_test', name: 'ImageTest', component: imageTest}
];

export const router = createRouter({
    history: createWebHashHistory(),
    routes
})