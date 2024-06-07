import { shallowMount } from '@vue/test-utils';
import profileBatuhan from '@/components/profile/profileBatuhan.vue';
import router from '@/router';

jest.mock('@/router', () => ({
    push: jest.fn()
}));

describe('ProfileComponent.vue', () => {
    let wrapper;
    let accountAdaptorMock;

    beforeEach(() => {
        accountAdaptorMock = {
            asyncDeleteById: jest.fn().mockResolvedValue(true),
            asyncHasFriend: jest.fn().mockResolvedValue(true),
            asyncRemoveFriend: jest.fn().mockResolvedValue(true)
        };

        wrapper = shallowMount(profileBatuhan, {
            data() {
                return {
                    showDeleteModal: false,
                    userId: '12345',
                    profilePicture: 'mockBase64String',
                    profileDeleted: false,
                    areFriends: null,
                    accountId: '67890'
                };
            },
            provide: {
                accountAdaptor: accountAdaptorMock
            },
            mocks: {
                $router: router
            }
        });
    });

    it('sets showDeleteModal correctly', () => {
        wrapper.vm.deleteProfile(true);
        expect(wrapper.vm.showDeleteModal).toBe(true);

        wrapper.vm.deleteProfile(false);
        expect(wrapper.vm.showDeleteModal).toBe(false);
    });

    it('handles errors in confirmDelete', async () => {
        accountAdaptorMock.asyncDeleteById.mockRejectedValueOnce(new Error('Delete failed'));
        console.error = jest.fn();

        await wrapper.vm.confirmDelete();
        expect(console.error).toHaveBeenCalledWith('Error bij het verwijderen van profiel:', expect.any(Error));
    });

   
});
