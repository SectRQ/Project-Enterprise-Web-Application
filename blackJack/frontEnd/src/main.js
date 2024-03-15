import { createApp } from 'vue'
import {router} from "@/router";
import App from './App1.vue'

import 'bootstrap/dist/css/bootstrap.css'
import 'bootstrap-vue/dist/bootstrap-vue.css'
import 'bootstrap/dist/js/bootstrap.bundle.min.js';
import 'bootstrap-icons/font/bootstrap-icons.css'

import './main.css'

createApp(App).use(router).mount('#app')
