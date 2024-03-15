import {createRouter, createWebHashHistory} from "vue-router";
import StatisticsComponent from "@/components/StatisticsComponent";
import ProfilePage from "@/components/ProfilePage";
import WelcomeComponent from "@/components/WelcomeComponent";
import LoginComponent from "@/components/LoginComponent";
import SignupComponent from "@/components/SignupComponent";
const routes = [
    {path: '/statistics', component: StatisticsComponent,},
    {path: '/profile', component: ProfilePage},
    {path: '/home', component: WelcomeComponent},
    {path: '/logout', component: LoginComponent},
    {path: '/sign-up', component: SignupComponent}

];

export const router = createRouter({
    history: createWebHashHistory(),
    routes
})