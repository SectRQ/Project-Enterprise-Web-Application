import {shallowMount} from '@vue/test-utils';
import AddNewLobbyForm from '@/components/lobbyComponents/LobbyForm.vue';
import welcomeComponent from "@/components/WelcomeComponent.vue";
import { createRouter, createMemoryHistory } from 'vue-router';
import signupComponent from "@/components/authentication/SignupComponent.vue";
import joinedLobby from "@/components/lobbyComponents/joinedLobby.vue";


const routes = [
    { path: '/play', component:signupComponent  }
];

const router = createRouter({
    history: createMemoryHistory(),
    routes,
});
describe('AddNewLobbyForm.vue', () => {


    it('should have an input value of 2 for lobbySize', async () => {
        const wrapper1 = shallowMount(AddNewLobbyForm, {
            // Provide any necessary props or mocks if needed
        });

        // Find the input field for lobbySize
        const input = wrapper1.find('#lobbySize');

        // Set the input value to 2
        await input.setValue(2);

        // Assert that the input value is 2
        expect(input.element.value, "the value should be 2").toBe('2');

    });
    it('navigates to /login when the router-link is clicked', async () => {
        // Mount the component with the router
        const wrapper = shallowMount(joinedLobby, {
            global: {
                plugins: [router],
            },
        });

        // Find the router-link and trigger a click event
        const routerLink = wrapper.find("#ready");
        expect(routerLink.exists()).toBe(true); // Ensure the router-link exists
        await routerLink.trigger('click');

        // Wait for the router to navigate
        await router.isReady();

        // Assert that the router navigates to the /login path
        expect(router.currentRoute.value.fullPath).toBe('/play');
    });




})





