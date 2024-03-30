package app.rest;

import app.models.Account;
import app.models.Lobby;
import app.repositories.EntityRepository;
import app.rest.exceptions.BadRequestException;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/lobby")
public class LobbyController {

    @Autowired
    private EntityRepository<Lobby> lobbyRepository;
    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @GetMapping(path = "getOneLobby/{id}", produces = "application/json")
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
        // Retrieve the lobby from the repository
        Lobby existingLobby = lobbyRepository.findById(lobbyId);
        Account account=accountEntityRepository.findById(accountId);

        if (existingLobby != null) {

            // Add the account to the member list of the lobby
            existingLobby.getMembers().add(account);

            // Update the lobby in the repository
            lobbyRepository.save(existingLobby);

            return ResponseEntity.ok(existingLobby);
        } else {
            // Lobby not found
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping(path = "/getLobbies", produces = "application/json")
    public List<Lobby> getLobbies() {
        return lobbyRepository.findAll();
    }

    @PostMapping(path = "makeLobby", produces = "application/json")
    public Lobby addLobby(@RequestBody Lobby lobby) {
        if (lobby != null) {

            return lobbyRepository.save(lobby);


        } else {
            throw new PreConditionFailedException("Request body is null or empty");
        }

    }

    @DeleteMapping(path = "/deleteLobby/{id}")
    public ResponseEntity<?> deleteOffer(@PathVariable long id) {
        // Check if an offer with the given ID exists in the repository
        Lobby existingLobby = lobbyRepository.findById(id);
        if (existingLobby == null) {
            throw new PreConditionNotFoundException("sorry maar offer met id:" + id + "is niet te vinden");
        }
        lobbyRepository.deleteByid(id);
        return ResponseEntity.noContent().build();
    }
}
