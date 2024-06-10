import {shallowMount} from '@vue/test-utils'
import shopComponent from "@/components/ShopComponent";
import {accountAdaptor} from "@/services/accountAdaptor";

describe('ShopComponent.vue',() => {
    let wrapper;

    beforeEach(async function () {
        // Provide a mock instance of the accountAdaptor
        const mockAccountAdaptor = new accountAdaptor('mockUrl'); // You can pass any URL or mock data
        wrapper = shallowMount(shopComponent, {
            global: {
                provide: {
                    'accountAdaptor': mockAccountAdaptor
                }
            }
        });
    });

    it('can add two hundred credits', function () {
        // set timer to 0
        wrapper.vm.timerCount = 0;
        wrapper.vm.addTwoHundred();

        // expect the values to change after the function is called
        expect(wrapper.vm.totalCredits, "Total credits after adding should be 200").toBe(200);
        expect(wrapper.vm.chipClicked, "The chip clicked after adding should be truthy").toBe(true);
    });
    it('set proper values for saving credits', async function () {

        // select 200 credits
        wrapper.vm.addTwoHundred();

        // await the next tick
        await wrapper.vm.$nextTick();

        // click on the save btn
        const button = wrapper.find('#saveBtn');
        button.trigger('click');

        // expect
        expect(wrapper.vm.totalCreditsBefore, "The totalCreditsBefore should contain the totalCredits value").toBe(wrapper.vm.totalCredits);
        expect(wrapper.vm.chipClicked, "The chipClicked should be false").toBe(false);
    });
    it('should format the time correctly',  function () {
       // set the timercount in seconds
        wrapper.vm.timerCount = 300

        // call the function that formats the timerCount
        const result = wrapper.vm.formattedTime

        expect(result, "The formatted time should be 05:00").toBe("05:00")

    });

});
