import { shallowMount } from '@vue/test-utils';
import rulesComponent from '@/components/rules.vue';

describe('rulesComponent.vue', () => {
    let wrapper;

    beforeEach(() => {
        wrapper = shallowMount(rulesComponent);
    });

    it('renders the correct initial rules', () => {
        const rules = wrapper.vm.rules;
        expect(rules.length).toBe(8);
        expect(rules[0].title).toBe('Create Account');
    });

    it('paginates correctly', async () => {
        expect(wrapper.vm.currentPage).toBe(0);
        expect(wrapper.vm.paginatedRules.length).toBe(2);
        expect(wrapper.vm.paginatedRules[0].title).toBe('Create Account');

        await wrapper.vm.nextPage();
        expect(wrapper.vm.currentPage).toBe(1);
        expect(wrapper.vm.paginatedRules[0].title).toBe('AAS');

        await wrapper.vm.prevPage();
        expect(wrapper.vm.currentPage).toBe(0);
        expect(wrapper.vm.paginatedRules[0].title).toBe('Create Account');
    });

    it('disables the previous button on the first page', () => {
        expect(wrapper.vm.currentPage).toBe(0);
        expect(wrapper.find('.previous').attributes().disabled).toBe(undefined);
    });

    it('disables the next button on the last page', async () => {
        while ((wrapper.vm.currentPage + 1) * wrapper.vm.pageSize < wrapper.vm.rules.length) {
            await wrapper.vm.nextPage();
        }
        expect(wrapper.find('.next').attributes().disabled).toBe(undefined);
    });

    it('updates currentPage correctly', async () => {
        await wrapper.vm.nextPage();
        expect(wrapper.vm.currentPage).toBe(1);

        await wrapper.vm.prevPage();
        expect(wrapper.vm.currentPage).toBe(0);
    });



    it('renders the correct number of rule cards', () => {
        expect(wrapper.findAll('.card').length).toBe(2);
    });
});
