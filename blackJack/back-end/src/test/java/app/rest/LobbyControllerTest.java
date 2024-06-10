package app.rest;

import app.models.Account;
import app.models.Lobby;
import app.notifications.NotificationDistributor;
import app.repositories.EntityRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.test.web.client.TestRestTemplate;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class LobbyControllerTest {

    @MockBean
    private EntityRepository<Lobby> lobbyRepository;

    @MockBean
    private EntityRepository<Account> accountEntityRepository;

    @MockBean
    private NotificationDistributor notificationDistributor;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void canGetOneLobby() {
        // create a lobby
        Lobby mockLobby = new Lobby(1L, "Test Lobby", true, 10);

        // Mock the behavior of repository methods
        when(lobbyRepository.findById(1L)).thenReturn(mockLobby);

        // send a GET request to retrieve the lobby
        ResponseEntity<Lobby> response = restTemplate.getForEntity("/lobby/1", Lobby.class);

        // check if the status code of the response is OK
        assertEquals(response.getStatusCode(), HttpStatus.OK, "Status code should be OK");

        // Verify the response body is not null and has the expected lobby
        assertNotNull(response.getBody(), "Response body should not be null");
        assertEquals(response.getBody().getId(), mockLobby.getId(), "Lobby ID should match");
        assertEquals(response.getBody().getName(), mockLobby.getName(), "Lobby name should match");
    }


    @Test
    public void canRemoveMemberFromLobby() {
        // create a lobby and account
        Lobby mockLobby = new Lobby(1L, "Test Lobby", true, 10);
        Account mockAccount = new Account("test-account@gmail.com", "TestAccount");
        mockAccount.setId(1L);
        Set<Account> members = new HashSet<>();
        members.add(mockAccount);
        mockLobby.setMembers(members);
        mockAccount.setLobby(mockLobby);

        // Mock the behavior of repository methods
        Mockito.when(lobbyRepository.findById(1L)).thenReturn(mockLobby);
        Mockito.when(accountEntityRepository.findById(1L)).thenReturn(mockAccount);
        Mockito.when(lobbyRepository.save(Mockito.any(Lobby.class))).thenReturn(mockLobby);
        Mockito.when(accountEntityRepository.save(Mockito.any(Account.class))).thenReturn(mockAccount);

        // mock a request body
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("accountId", mockAccount.getId());

        // send a POST request to remove a member
        HttpEntity<ObjectNode> request = new HttpEntity<>(requestBody);
        ResponseEntity<Lobby> response = restTemplate.postForEntity("/lobby/1/removeMember/1", request, Lobby.class);

        // check if the status code of the response is OK
        assertEquals(response.getStatusCode(), HttpStatus.OK, "Status code should be OK");

        // Verify the response body is not null and the member is removed
        assertNotNull(response.getBody(), "Response body should not be null");
        assertFalse(response.getBody().getMembers().contains(mockAccount), "Lobby should not contain the removed member");
        assertNull(mockAccount.getLobby(), "Account's lobby should be null");
    }

    @Test
    public void canDeleteLobby() {
        // create a lobby and account
        Lobby mockLobby = new Lobby(1L, "Test Lobby", true, 10);
        Account mockAccount = new Account("test-account@gmail.com", "TestAccount");
        mockAccount.setId(1L);
        Set<Account> members = new HashSet<>();
        members.add(mockAccount);
        mockLobby.setMembers(members);
        mockAccount.setLobby(mockLobby);

        // Mock the behavior of repository methods
        Mockito.when(lobbyRepository.findById(1L)).thenReturn(mockLobby);

        // send a DELETE request to delete the lobby
        ResponseEntity<Void> response = restTemplate.exchange("/lobby/1", HttpMethod.DELETE, null, Void.class);

        // check if the status code of the response is NO_CONTENT
        assertEquals(response.getStatusCode(), HttpStatus.NO_CONTENT, "Status code should be NO_CONTENT");

        // Verify the deleteByid method is called once
        verify(lobbyRepository, times(1)).deleteByid(1L);
    }
}
