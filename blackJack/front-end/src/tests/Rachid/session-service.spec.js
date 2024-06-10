import {SessionService} from "@/services/session-service"

describe('sessionService', ()=>{
    let sessionService;
    beforeEach(() => {
        // Initialize the session service before each test
        sessionService = new SessionService('/authentication', 'testToken');

    });

    it('should send reset link successfully', async () => {

        // Mock a successful fetch response
        global.fetch = jest.fn().mockResolvedValue({
            ok: true,
            json: async () => ({ message: 'Reset link sent successfully' })
        });

        // Call the sendResetLink method
        const response = await sessionService.sendResetLink('test@example.com');

        // Expect fetch is called with the correct arguments
        expect(global.fetch).toHaveBeenCalledWith(
            '/authentication/requestPasswordReset',
            expect.objectContaining({
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ email: 'test@example.com' })
            })
        );

        // Expect response is correct
        expect(response).toEqual({ message: 'Reset link sent successfully' });
    });

})