import { shallowMount } from '@vue/test-utils'
import ProfileBatuhan from '@/components/profileBatuhan.vue'

describe('profileBatuhan.vue', () => {
    let wrapper;

    beforeEach(() => {
        wrapper = shallowMount(ProfileBatuhan, {
            data() {
                return {
                    displayName: 'Batuhan2003',
                    email: 'batuhan2003@example.com',
                    matchesWon: 10,
                    credits: 100,
                    totalGamesPlayed: 20,
                    selectedCountry: 'TR',
                    profileDeleted: false,
                    showDeleteModal: false,
                }
            },
            mocks: {
                sessionService: {
                    fetchUserProfile: jest.fn(),
                },
                accountAdaptor: {
                    updateName: jest.fn(),
                    updateProfilePicture: jest.fn(),
                    updateCountry: jest.fn(),
                    asyncDeleteById: jest.fn(),
                },
            },
        });
    });

    it('renders profile information', () => {
        expect(wrapper.find('.username').text()).toContain('Batuhan2003');
        expect(wrapper.find('.email').text()).toContain('batuhan2003@example.com');
    });

    it('renders profile stats', () => {
        expect(wrapper.find('.matchesWon').text()).toContain('10');
        expect(wrapper.find('.credits').text()).toContain('100');
        expect(wrapper.find('.totalGamesPlayed').text()).toContain('20');
    });

    it('renders selected country', () => {
        expect(wrapper.find('.selected').element.value).toBe('TR');
    });

    it('renders delete profile button', () => {
        expect(wrapper.find('.delete-profile-btn').exists()).toBe(true);
    });

    it('does not show delete profile modal by default', () => {
        expect(wrapper.find('.popup-overlay').exists()).toBe(false);
    });

});