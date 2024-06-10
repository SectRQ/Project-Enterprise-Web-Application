import {accountAdaptor} from '@/services/accountAdaptor.js';


global.fetch = jest.fn();

let accountService;
describe('accountAdaptor.updateWins', () => {
    beforeEach(() => {
        accountService = new accountAdaptor("/account")
        fetch.mockClear();
    });

    it('Should update wins successfully', async () => {

        fetch.mockResolvedValueOnce({
            ok: true,
            json: async () => ({ success: true }),
        });

        const result = await accountService.updateWins('123', 5);

        expect(fetch).toHaveBeenCalledTimes(1);
        expect(fetch).toHaveBeenCalledWith(
            `/account/updateWins/123`,
            {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ matchesWon: 5 }),
            }
        );

        expect(result).toEqual({ success: true });
    });

    it('Handles failure to update wins', async () => {

        fetch.mockResolvedValueOnce({
            ok: false,
            status: 500,
        });

        const result = await accountService.updateWins('123', 5);

        expect(fetch).toHaveBeenCalledTimes(1);
        expect(fetch).toHaveBeenCalledWith(
            `/account/updateWins/123`,
            {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ matchesWon: 5 }),
            }
        );

        expect(result).toBeNull();
    });

    it('Network error handlings', async () => {

        fetch.mockRejectedValueOnce(new Error('Network error'));

        await expect(accountService.updateWins('123', 5)).rejects.toThrow('Network error');

        expect(fetch).toHaveBeenCalledTimes(1);
        expect(fetch).toHaveBeenCalledWith(
            `/account/updateWins/123`,
            {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ matchesWon: 5 }),
            }
        );
    });
});
