package app.rest;

import app.models.Account;
import app.models.Card;
import app.models.Lobby;
import app.notifications.NotificationDistributor;
import app.repositories.EntityRepository;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Lob;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.*;


@RestController
@RequestMapping("/lobby")
public class LobbyController {

    @Autowired
    private EntityRepository<Lobby> lobbyRepository;

    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @Autowired
    private NotificationDistributor notificationDistributor;


    @GetMapping(path = "/{id}", produces = "application/json")
    public ResponseEntity<Lobby> getOneLobby(@PathVariable() long id) {
        Lobby lobby = this.lobbyRepository.findById(id);

        if (lobby == null) {
            throw new PreConditionNotFoundException("Cannot provide an lobby with id=" + id);
        }

        return ResponseEntity.ok().body(lobby);
    }

    // get the invitedTo lobby id
    @GetMapping(path = "/invitedTo/{accountId}")
    public ResponseEntity<Lobby> getInvitedToLobby(@PathVariable Long accountId) {

        Account account = accountEntityRepository.findById(accountId);
        Lobby invitedToLobby = lobbyRepository.findById(account.getInvitedTo().getId());
        return ResponseEntity.ok().body(invitedToLobby);
    }

    // rachid added
    @GetMapping(path = "/getMembers/{lobbyId}")
    public ResponseEntity<Set<Account>> getMembers(@PathVariable Long lobbyId) {

        Lobby lobby = lobbyRepository.findById(lobbyId);
        Set <Account> members = lobby.getMembers();

        return ResponseEntity.ok().body(members);
    }

    // rachid edited
    @Transactional
    @PostMapping("/{lobbyId}/addMember/{accountId}")
    public ResponseEntity<Lobby> addMemberToLobby(@PathVariable Long lobbyId, @PathVariable Long accountId)  {
        Lobby existingLobby = lobbyRepository.findById(lobbyId);
        Account account=accountEntityRepository.findById(accountId);

        if (existingLobby != null) {

            // Add the account to the member list of the lobby
            Set<Account> members = existingLobby.getMembers();
            members.add(account);
            existingLobby.setMembers(members);
            account.setLobby(existingLobby);

            // Update the lobby in the repository
            lobbyRepository.save(existingLobby);
            accountEntityRepository.save(account);

            // notify all sessions subscribed to addedMembers about a new member added to lobby
            notificationDistributor.notify("addedMembers", null);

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

    // edited rachid
    @PostMapping(path = "/createdLobbyBy/{accountId}", produces = "application/json")
    public Lobby addLobby(@PathVariable Long accountId, @RequestBody Lobby lobby) {
        if (lobby != null) {
            Account lobbyMaker = this.accountEntityRepository.findById(accountId);
            if (lobbyMaker != null){
                lobby.setLobbyMaker(lobbyMaker);
                return lobbyRepository.save(lobby);
            } else {
                throw new PreConditionNotFoundException("Cannot find account with id=" + accountId);
            }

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
        List<Account> lobbyMembers = new ArrayList<>(existingLobby.getMembers());
        for (int i = 0; i < lobbyMembers.size(); i++) {
            Account member = lobbyMembers.get(i);
            member.setLobby(null);
        }
        lobbyRepository.deleteByid(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping(path = "/deck/{id}")
    public ResponseEntity<Lobby> initializeDeck(@PathVariable long id) {
        Lobby lobby = lobbyRepository.findById(id);
        if (lobby == null) {
            return ResponseEntity.notFound().build();
        }

        List<String> suits = List.of("Hearts", "Diamonds", "Clubs", "Spades");
        List<String> values = List.of("2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A");
        List<Card> deck = new ArrayList<>();

        for (String suit : suits) {
            for (String value : values) {
                deck.add(new Card(value, suit));
            }
        }

        lobby.setDeck(deck);
        lobbyRepository.save(lobby);
        return ResponseEntity.ok(lobby);
    }

    @PostMapping(path = "/draw/{id}")
    public ResponseEntity<Card> drawCard(@PathVariable long id) {
        Lobby lobby = lobbyRepository.findById(id);
        if (lobby == null) {
            return ResponseEntity.notFound().build();
        }

        List<Card> deckList = lobby.getDeck();
        if (deckList.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null); // No cards to draw
        }

        Card drawnCard = deckList.remove(deckList.size() - 1);
        lobby.setDeck(deckList);
        lobbyRepository.save(lobby);

        return ResponseEntity.ok(drawnCard);
    }



//    @PostMapping("/calculateHandValue/{id}")
//    private int calculateHandValue(@PathVariable long id) {
//        Lobby lobby = lobbyRepository.findById(id);
//
//        int value = 0;
//        int numAces = 0;
//
//        for (Card card : lobby.getPlayerHand()) {
//            if (card != null && card.getValue().equals("A")) {
//                numAces++;
//            } else if (card != null && (card.getValue().equals("J") || card.getValue().equals("Q") || card.getValue().equals("K"))) {
//                value += 10;
//            } else if (card != null && !card.getValue().equals("Hidden")) { // Skip the "Hidden" card
//                value += Integer.parseInt(card.getValue());
//            }
//        }
//
//        for (int i = 0; i < numAces; i++) {
//            if (value + 11 <= 21) {
//                value += 11;
//            } else {
//                value += 1;
//            }
//        }
//
//        return value;
//    }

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

    @PostMapping("/stand/{id}")
    public ResponseEntity<Lobby> stand(@PathVariable long id) {
        Lobby lobby = lobbyRepository.findById(id);

        lobby.setStand(true);
        Lobby savedLobby= lobbyRepository.save(lobby);
        URI location = ServletUriComponentsBuilder.
                fromCurrentRequest().path("/"+id).
                buildAndExpand(savedLobby.getId()).toUri();

        return ResponseEntity.created(location).body(savedLobby);
    }

}
