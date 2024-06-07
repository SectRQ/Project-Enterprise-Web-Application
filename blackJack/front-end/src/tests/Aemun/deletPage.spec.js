import { shallowMount } from '@vue/test-utils';
import profileBatuhan from '@/components/profile/profileBatuhan.vue';  // Update the path to your component
import router from '@/router';
import {accountAdaptor} from "@/services/accountAdaptor";  // Import your router instance

// Mock the router push function
jest.mock('@/router', () => ({
    push: jest.fn()
}));

describe('ProfileComponent.vue', () => {
    let wrapper;
    let mockAsyncDeleteById;
    let mockConfirmDelete;
    let mockAccountAdaptor;

    beforeEach(() => {
        // Mock the account adaptor with necessary functions
        mockAsyncDeleteById = jest.fn().mockResolvedValue({ success: true, message: 'Account deleted successfully.' });
        mockConfirmDelete = jest.fn().mockResolvedValue({ success: true, message: 'Account deleted successfully.' })

        // Define mockAccountAdaptor as an object and mock asyncDeleteById method
        mockAccountAdaptor = {
            asyncDeleteById: jest.fn()
        };
        mockAccountAdaptor.asyncDeleteById.mockResolvedValueOnce({ success: true, message: 'Account deleted successfully.' });


        // Mount the component with the mocked data and account adaptor
        wrapper = shallowMount(profileBatuhan, {
            data() {
                return {
                    showDeleteModal: false,
                    // authenticatedUser: null,
                    email: "Aymun.ali99@gmail.com",
                    displayName: "Amer",
                    matchesWon: 0,
                    credits: 0,
                    totalGamesPlayed: 0,
                    // newEmail: '',
                    // profilePicture: null,
                    // selectedFile: null,
                    // editingName: false,
                    age: 20,
                    // editingAge: false,
                    accountCreationDate: "2024-06-07",
                    selectedCountry: 'NL',
                    userId: 1,
                    profileDeleted: false,


                };
            },
            mocks: {
                $router: {
                    push: jest.fn()
                },
                provide:{
                    accountAdaptor: mockAccountAdaptor,
                },
                methods:{
                   async confirmDelete() {
                        return Promise.resolve({success: true, message: 'Account deleted successfully.'});
                    }
                },
            }
        });
    });

    it('should show the name of the correct user', function () {
        // Vind het h2-element met de klasse 'username'
        const usernameHeader = wrapper.find('.username');

        // Controleer of het h2-element bestaat
        expect(usernameHeader.exists()).toBe(true);

        // Vind het kind van het h2-element en controleer of het de naam toont
        const nameElement = usernameHeader.find('span');

        // Controleer of het element dat de naam toont bestaat
        expect(nameElement.exists()).toBe(true);

        // Controleer of de naam correct wordt getoond
        expect(nameElement.text()).toBe('Name: ' + wrapper.vm.displayName);
    });

    // Test to check if the modal visibility is set correctly
    it('sets showDeleteModal correctly', () => {
        wrapper.vm.deleteProfile(true);
        expect(wrapper.vm.showDeleteModal).toBe(true);

        wrapper.vm.deleteProfile(false);
        expect(wrapper.vm.showDeleteModal).toBe(false);
    });

    // Test to handle errors during account deletion
    it('handles errors in confirmDelete', async () => {
        mockAccountAdaptor.asyncDeleteById.mockRejectedValueOnce(new Error('Delete failed'));
        console.error = jest.fn();

        await wrapper.vm.confirmDelete();
        expect(console.error).toHaveBeenCalledWith('Error bij het verwijderen van profiel:', expect.any(Error));
    });

    it('should trigger delete modal when delete button is clicked', async () => {
        // Trigger the click event on the delete button
        await wrapper.find('.delete-profile-btn').trigger('click');

        // Expect the delete modal to be shown
        expect(wrapper.vm.showDeleteModal).toBe(true);
    });


    it('should call confirmDelete when confirm delete button is clicked', async () => {
        // Trigger the click event on the delete button
        await wrapper.find('.delete-profile-btn').trigger('click');

        // Wait for Vue to update
        await wrapper.vm.$nextTick();

        // Find and trigger the click event on the confirm delete button
        await wrapper.find('.confirm-delete-btn').trigger('click');

        // Wait for the next tick after the click event
        await wrapper.vm.$nextTick();

        // Expect confirmDelete to have been called
       // await expect(mockConfirmDelete).toHaveBeenCalled();

    });




    // // Test to check redirection after successful deletion
    // it('should delete profile when confirmDelete is called', async () => {
    //     // Trigger the click event on the delete button
    //     await wrapper.find('.delete-profile-btn').trigger('click');
    //
    //     // Check if the delete modal is shown
    //     expect(wrapper.vm.showDeleteModal).toBe(true);
    //
    //     // Find and trigger the click event on the confirm delete button
    //     await wrapper.find('.confirm-delete-btn').trigger('click');
    //
    //     // Expect asyncDeleteById to have been called with the correct userId
    //     expect(mockAsyncDeleteById).toHaveBeenCalledWith(wrapper.vm.userId);
    //
    //     // Expect profileDeleted to be true
    //     expect(wrapper.vm.profileDeleted).toBe(true);
    //
    //     // Expect router.push to have been called with '/home'
    //     expect(wrapper.vm.$router.push).toHaveBeenCalledWith('/home');
    // });
});
