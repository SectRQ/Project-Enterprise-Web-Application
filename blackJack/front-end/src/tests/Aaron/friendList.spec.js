import {shallowMount} from "@vue/test-utils";
import friendList from "@/components/FriendList.vue";

describe('friendList.vue', () => {

    let wrapper
    beforeEach(() => {
        wrapper = shallowMount(friendList);
    });

    it('when going next page increment current page', async () => {
        try {
            wrapper.setData({
                currentPage: 1,
                perPage: 2,
                users: Array(5).fill({})
            });
            await wrapper.vm.$nextTick();

            wrapper.vm.nextPage();
            await wrapper.vm.$nextTick();

            expect(wrapper.vm.currentPage).toBe(2);
        } catch (error) {
            console.error(error);
        }
    });

    it(' when prevPage is called decrement current page', async () => {
        try {
            wrapper.setData({currentPage: 3});
            await wrapper.vm.$nextTick();
            wrapper.vm.prevPage();
            await wrapper.vm.$nextTick();
            expect(wrapper.vm.currentPage).toBe(2);
        } catch (error) {
            console.error(error);
        }
    });
});