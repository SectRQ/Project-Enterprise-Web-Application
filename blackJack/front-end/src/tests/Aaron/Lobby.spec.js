import {shallowMount} from '@vue/test-utils';
import AddNewLobbyForm from '@/components/lobbyComponents/LobbyForm.vue';
import { createRouter, createMemoryHistory } from 'vue-router';
import signupComponent from "@/components/authentication/SignupComponent.vue";


const routes = [
    { path: '/play', component:signupComponent  }
];

const router = createRouter({
    history: createMemoryHistory(),
    routes,
});
describe('AddNewLobbyForm.vue', () => {


    it('should have an input value of 2 for lobbySize', async () => {
        const wrapper1 = shallowMount(AddNewLobbyForm);

        const input = wrapper1.find('#lobbySize');

        await input.setValue(2);

        expect(input.element.value, "the value should be 2").toBe('2');

    });



})





