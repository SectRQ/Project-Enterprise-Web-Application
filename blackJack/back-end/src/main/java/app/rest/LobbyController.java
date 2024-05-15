package app.rest;

import app.models.Account;
import app.models.Lobby;
import app.repositories.EntityRepository;
import app.rest.exceptions.BadRequestException;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Persistent;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


@RestController
@RequestMapping("/lobby")
public class LobbyController {

    @Autowired
    private EntityRepository<Lobby> lobbyRepository;

    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @GetMapping(path = "/{id}", produces = "application/json")
    public ResponseEntity<Lobby> getOneLobby(@PathVariable() long id) {
        Lobby lobby = this.lobbyRepository.findById(id);

        if (lobby == null) {
            throw new PreConditionNotFoundException("Cannot provide an lobby with id=" + id);
        }

        return ResponseEntity.ok().body(lobby);
    }
    @Transactional
    @PostMapping("/{lobbyId}/addMember/{accountId}")
    public ResponseEntity<Lobby> addMemberToLobby(@PathVariable Long lobbyId, @PathVariable Long accountId) {
        Lobby existingLobby = lobbyRepository.findById(lobbyId);
        Account account=accountEntityRepository.findById(accountId);

        if (existingLobby != null) {

            // Add the account to the member list of the lobby
            existingLobby.getMembers().add(account);
            account.setLobby(existingLobby);
            // Update the lobby in the repository
            lobbyRepository.save(existingLobby);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(existingLobby);
        } else {
            // Lobby not found
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping(path = "", produces = "application/json")
    public List<Lobby> getLobbies() {
        return lobbyRepository.findAll();
    }

    @PostMapping(path = "", produces = "application/json")
    public Lobby addLobby(@RequestBody Lobby lobby) {
        if (lobby != null) {

            return lobbyRepository.save(lobby);


        } else {
            throw new PreConditionFailedException("Request body is null or empty");
        }

    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<?> deleteLobby(@PathVariable long id) {

        // Check if an offer with the given ID exists in the repository
        Lobby existingLobby = lobbyRepository.findById(id);

        if (existingLobby == null) {
            throw new PreConditionNotFoundException("sorry but lobby with id:" + id + "is not found");
        }
        List<Account> lobbyMembers = new ArrayList<Account>();
        lobbyMembers.addAll(existingLobby.getMembers());
        for (int i = 0; i < lobbyMembers.size(); i++) {
            Account member = lobbyMembers.get(i);
            member.setLobby(null);
        }
        lobbyRepository.deleteByid(id);
        return ResponseEntity.noContent().build();
    }

    @Transactional
    @PostMapping("/{lobbyId}/removeMember/{accountId}")
    public ResponseEntity<Lobby> removeMember(@PathVariable Long lobbyId, @PathVariable Long accountId) {
        Lobby existingLobby = lobbyRepository.findById(lobbyId);
        Account account=accountEntityRepository.findById(accountId);

        if (existingLobby != null) {

            // Add the account to the member list of the lobby
            existingLobby.getMembers().remove(account);
            account.setLobby(null);
            // Update the lobby in the repository
            lobbyRepository.save(existingLobby);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(existingLobby);
        } else {
            // Lobby not found
            return ResponseEntity.notFound().build();
        }
    }
}
