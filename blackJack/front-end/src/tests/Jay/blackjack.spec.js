import { shallowMount } from '@vue/test-utils';
import BlackjackComponent from '@/components/game/BlackjackComponent.vue';

describe('BlackjackComponent', () => {
    let wrapper;

    beforeEach(() => {
        wrapper = shallowMount(BlackjackComponent, {
            mocks: {
                sessionService: { fetchUserProfile: jest.fn() },
                accountAdaptor: { updateWins: jest.fn(), updateGamesPlayed: jest.fn(), updateStreak: jest.fn(), updateCredits: jest.fn() },
                lobbyAdaptor: { asyncFindById: jest.fn() }
            }
        });
    });

    it('initializes with correct default data', () => {
        expect(wrapper.vm.gameStarted).toBe(false);
        expect(wrapper.vm.gameOver).toBe(false);
        expect(wrapper.vm.betPlaced).toBe(false);
        expect(wrapper.vm.currentBet).toBe(0);
        expect(wrapper.vm.playerCredits).toBe(0);
    });
});

describe('BlackjackComponent methods', () => {
    let wrapper;

    beforeEach(() => {
        wrapper = shallowMount(BlackjackComponent, {
            mocks: {
                sessionService: { fetchUserProfile: jest.fn() },
                accountAdaptor: { updateWins: jest.fn(), updateGamesPlayed: jest.fn(), updateStreak: jest.fn(), updateCredits: jest.fn() },
                lobbyAdaptor: { asyncFindById: jest.fn() }
            }
        });
    });

    it('places a bet correctly', () => {
        wrapper.setData({ playerCredits: 1000 });
        wrapper.vm.placeBet(500);
        expect(wrapper.vm.currentBet).toBe(500);
        expect(wrapper.vm.playerCredits).toBe(500);
        expect(wrapper.vm.betPlaced).toBe(true);
    });

    it('does not place a bet if insufficient credits', () => {
        wrapper.setData({ playerCredits: 100 });
        wrapper.vm.placeBet(500);
        expect(wrapper.vm.currentBet).toBe(0);
        expect(wrapper.vm.playerCredits).toBe(100);
        expect(wrapper.vm.betPlaced).toBe(false);
    });

    it('deals cards upon bet placed', () => {
        wrapper.setData({ currentBet: 500, playerCredits: 500 });
        wrapper.vm.dealCards();
        expect(wrapper.vm.gameStarted).toBe(true);
        expect(wrapper.vm.playerHand.length).toBe(2);
        expect(wrapper.vm.dealerHand.length).toBe(2);
        expect(wrapper.vm.dealerHand[1]).toEqual({ value: 'Hidden', suit: 'Hidden' });
    });

    it('adds card to player hand when hit is called', () => {
        wrapper.setData({ gameStarted: true });
        wrapper.vm.initializeDeck();
        wrapper.vm.shuffleDeck();
        wrapper.vm.playerHand = [{ value: '5', suit: 'Hearts' }, { value: '6', suit: 'Diamonds' }];
        wrapper.vm.hit();
        expect(wrapper.vm.playerHand.length).toBe(3);
    });


});


