const { accountAdaptor } = require('../../services/accountAdaptor');

describe('asyncDeleteById', () => {
    let adaptor;

    beforeEach(() => {
        adaptor = new accountAdaptor('http://localhost:8085');
    });

    it('should delete account successfully', async () => {

        // Mock the fetch method
        global.fetch = jest.fn().mockResolvedValueOnce({
            ok: true,
            text: jest.fn().mockResolvedValueOnce(JSON.stringify({ success: true, message: "Account deleted successfully." }))
        });

        const result = await adaptor.asyncDeleteById(1);
        expect(result).toEqual({ success: true, message: "Account deleted successfully." });
    });


    it('should handle deletion error', async () => {
        // Mock the fetch method
        global.fetch = jest.fn().mockResolvedValueOnce({
            ok: false,
            status: 500,
            statusText: 'Internal Server Error',
            text: jest.fn().mockResolvedValueOnce('')
        });

        const result = await adaptor.asyncDeleteById(1);
        expect(result).toEqual({ success: false, message: 'Failed to delete account. Status: 500' });
    });

    it('should handle fetch error', async () => {
        // Mock the fetch method
        global.fetch = jest.fn().mockRejectedValueOnce(new Error('Network Error'));

        await expect(adaptor.asyncDeleteById(1)).rejects.toThrow('Network Error');
    });
});
