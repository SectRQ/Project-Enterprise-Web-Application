import {lobbyAdaptor} from "@/services/lobbyAdaptor";

let LobbyAdaptor
beforeEach(()=>{
    LobbyAdaptor = new lobbyAdaptor("/lobby")}
)
global.fetch = jest.fn(() =>
    Promise.resolve({
        ok: true,
        json: () => Promise.resolve({ success: true }),
    })
);

describe('lobbyService', () => {
    describe('asyncAddMemberToLobby', () => {
        it('should add a member to the lobby successfully', async () => {
            const lobbyId = '123';
            const accountId = '321';
            const response = await LobbyAdaptor.asyncAddMemberToLobby(lobbyId, accountId);

            expect(response).toEqual({ success: true });
            expect(fetch).toHaveBeenCalledTimes(1);
            expect(fetch).toHaveBeenCalledWith(
                '/lobby/123/addMember/321',
                {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                    },
                }
            );
        });

        it('should throw an error if the response is not ok', async () => {
            fetch.mockImplementationOnce(() =>
                Promise.resolve({
                    ok: false,
                    status: 500,
                })
            );

            const lobbyId = '123';
            const accountId = '321';

            await expect(
                LobbyAdaptor.asyncAddMemberToLobby(lobbyId, accountId)
            ).rejects.toThrow('Failed to add member to lobby. Status: 500');
        });

        it('should catch and log errors', async () => {
            const consoleSpy = jest.spyOn(console, 'error').mockImplementation(() => {});
            fetch.mockImplementationOnce(() => Promise.reject(new Error('Network error')));

            const lobbyId = '123';
            const accountId = 'abc';

            await expect(
                LobbyAdaptor.asyncAddMemberToLobby(lobbyId, accountId)
            ).rejects.toThrow('Network error');

            expect(consoleSpy).toHaveBeenCalledWith(
                'Error adding member to lobby with ID 123:',
                new Error('Network error')
            );

            consoleSpy.mockRestore();
        });
    });
});
