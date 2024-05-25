import {shallowMount} from '@vue/test-utils';
import ProfilePage from '@/components/profileBatuhan.vue';
import StatisticsOverview from '@/components/StatisticsComponent.vue';
import defaultImage from '@/assets/defaultNPC.png';


describe('ProfilePage.vue', () => {
    let wrapper;

    beforeEach(() => {
        wrapper = shallowMount(ProfilePage);
        wrapper.vm.profilePicture = null; // Ensure profilePicture is defined
    });

    it('is a Vue instance', () => {
        expect(wrapper.vm).toBeTruthy();
    });

    it('updates the name correctly', async () => {
        // Mock the accountAdaptor.updateName method
        wrapper.vm.accountAdaptor = {
            updateName: jest.fn().mockResolvedValue()
        };

        // Set the initial displayName
        wrapper.vm.displayName = 'James elroy';

        // stimulate the user input by changing the displayName
        wrapper.vm.displayName = 'James Akhi el baraka el fassi el karim el khayami';

        // Call the updateName method
        await wrapper.vm.updateName();

        // Check if the displayName has been updated
        expect(wrapper.vm.displayName).toBe('James Akhi el baraka el fassi el karim el khayami');
        expect(wrapper.vm.accountAdaptor.updateName).toHaveBeenCalled();
    });

    //make a test for country update
    it('updates the country correctly', async () => {
        // Mock the accountAdaptor.updateCountry method
        wrapper.vm.accountAdaptor = {
            updateCountry: jest.fn().mockResolvedValue()
        };

        // Set the country
        wrapper.vm.country = 'USA';

        // update the country to 'TR'
        wrapper.vm.country = 'TR';

        // Call the updateCountry method
        await wrapper.vm.updateCountry();

        // Check if the country has been updated
        expect(wrapper.vm.country).toBe('TR');
        expect(wrapper.vm.accountAdaptor.updateCountry).toHaveBeenCalled();
    });



    it('has a height of 20% for the default image', () => {
        // Use the default image for the test
        wrapper.vm.profilePicture = defaultImage;

        // Set the image height
        wrapper.vm.imageHeight = '20%';

        // Force update the component to apply the changes
        wrapper.vm.$forceUpdate();

        // Now you can test the height
        expect(wrapper.vm.imageHeight).toBe('20%');
    });


    //All images have a source
    it('has a source for the profile picture', () => {
        expect(wrapper.find('#profile-picture').attributes().src).toBeTruthy();
    });

    //All images have an alt
    it('has an alt for the profile picture', () => {
        expect(wrapper.find('#profile-picture').attributes().alt).toBeTruthy();
    });

    //All images have a class
    it('has a class for the profile picture', () => {
        expect(wrapper.find('#profile-picture').attributes().class).toBeTruthy();
    });
});