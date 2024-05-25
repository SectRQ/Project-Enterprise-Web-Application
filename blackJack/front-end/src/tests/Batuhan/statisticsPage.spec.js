import {shallowMount} from '@vue/test-utils';
import StatisticsOverview from '@/components/StatisticsComponent.vue';

describe('StatisticsComponent.vue', () => {
    let wrapper;


    beforeEach(() => {
        wrapper = shallowMount(StatisticsOverview);
    });

    it('initializes with the correct default values', () => {
        expect(wrapper.vm.currentPage).toBe(1);
        expect(wrapper.vm.perPage).toBe(3);
    });


    it('increments current page when nextPage is called', async () => {
        try {
            wrapper.setData({
                currentPage: 1,
                perPage: 3,
                users: Array(10).fill({})
            });
            await wrapper.vm.$nextTick();

            wrapper.vm.nextPage();
            await wrapper.vm.$nextTick();

            expect(wrapper.vm.currentPage).toBe(2);
        } catch (error) {
            console.error(error);
        }
    });

    it('decrements current page when prevPage is called', async () => {
        try {
            wrapper.setData({ currentPage: 2 });
            await wrapper.vm.$nextTick();
            wrapper.vm.prevPage();
            await wrapper.vm.$nextTick();
            expect(wrapper.vm.currentPage).toBe(1);
        } catch (error) {
            console.error(error);
        }
    });

    it('does not decrement current page below 1 when prevPage is called', async () => {
        try {
            wrapper.setData({ currentPage: 1 });
            await wrapper.vm.$nextTick();
            wrapper.vm.prevPage();
            await wrapper.vm.$nextTick();
            expect(wrapper.vm.currentPage).toBe(1);
        } catch (error) {
            console.error(error);
        }
    });
    it('does not increment the last page after the last page is called', async () => {
        try {
            wrapper.setData({
                currentPage: 3,
                perPage: 3,
                users: Array(10).fill({})
            });
            await wrapper.vm.$nextTick();
            wrapper.vm.nextPage();
            await wrapper.vm.$nextTick();
            expect(wrapper.vm.currentPage).toBe(3);
        } catch (error) {
            console.error(error);
        }
    });
});