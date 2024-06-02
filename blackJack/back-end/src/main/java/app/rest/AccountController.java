package app.rest;

import app.models.Account;
import app.models.Card;
import app.models.Lobby;
import app.models.ProfileBatuhan;
import app.notifications.NotificationDistributor;
import app.repositories.EntityRepository;
import app.rest.exceptions.PreConditionFailedException;
import app.rest.exceptions.PreConditionNotFoundException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.persistence.Lob;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/account")
public class AccountController {
    private static String UPLOADED_FOLDER = "blackJack/frontEnd/public/flags/";

    @Autowired
    private EntityRepository<Account> accountEntityRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EntityRepository<Lobby> lobbyEntityRepository;
    @Autowired
    private NotificationDistributor notificationDistributor;
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);


    @PostMapping(path = "makeAccount", produces = "application/json")
    public Account addAccount(@RequestBody Account account) {

        if (account != null) {

            return accountEntityRepository.save(account);


        } else {
            throw new PreConditionFailedException("Request body is null or empty");
        }

    }

    @PostMapping(path = "/updateGames/{id}")
    public ResponseEntity<Account> updateGames(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {



        Integer totalGamesPlayed = requestBody.get("totalGamesPlayed");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setTotalGamesPlayed(totalGamesPlayed);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }


    @PostMapping("/setPlayerHand/{id}")
    public ResponseEntity<Account> setPlayerHand(@PathVariable long id, @RequestBody List<Card> newPlayerHand) {
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            if (newPlayerHand!= null) {
                try {
                    account.setPlayerHand(newPlayerHand);
                    accountEntityRepository.save(account);
                    return ResponseEntity.ok().build();
                } catch (Exception e) {
                    return ResponseEntity.badRequest().build();
                }
            } else {
                return ResponseEntity.badRequest().build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping(path = "/calculateHandValue/{id}")
    private int calculateHandValue(@PathVariable long id) {
        Account account = accountEntityRepository.findById(id);

        int value = 0;
        int numAces = 0;

        for (Card card : account.getPlayerHand()) {
            if (card != null && card.getValue().equals("A")) {
                numAces++;
            } else if (card != null && (card.getValue().equals("J") || card.getValue().equals("Q") || card.getValue().equals("K"))) {
                value += 10;
            } else if (card != null && !card.getValue().equals("Hidden")) { // Skip the "Hidden" card
                value += Integer.parseInt(card.getValue());
            }
        }

        for (int i = 0; i < numAces; i++) {
            if (value + 11 <= 21) {
                value += 11;
            } else {
                value += 1;
            }
        }

        return value;
    }

    @GetMapping(path = "/", produces = "application/json")
    public List<Account> getAccounts() {
        return accountEntityRepository.findAll();
    }

    @Transactional
    @PostMapping("/{accountId}/addFriend/{friendId}")
    public ResponseEntity<Account> friendRequest(@PathVariable Long accountId, @PathVariable Long friendId) {
        // Retrieve the lobby from the repository
        Account account = accountEntityRepository.findById(accountId);
        Account friend = accountEntityRepository.findById(friendId);

        if (account != null && friend != null) {

            if (account.getFriends().contains(friend)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();

            } else {
                // Add the account to the friend list of the lobby
                account.getFriends().add(friend);
                friend.getFriends().add(account);

                // Save both friend and account in DB
                accountEntityRepository.save(account);
                accountEntityRepository.save(friend);

                return ResponseEntity.ok(account);
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    // rachid added
    @PostMapping("/{accountId}/sendInvitation/{friendId}/{lobbyId}")
    public ResponseEntity<Account> sendInvitation(@PathVariable Long accountId, @PathVariable Long friendId,  @PathVariable Long lobbyId) {
        // Retrieve the lobby, friend and account from the repository
        Account account = accountEntityRepository.findById(accountId);
        Account friend = accountEntityRepository.findById(friendId);
        Lobby lobby = lobbyEntityRepository.findById(lobbyId);

        if (account != null && friend != null && lobby != null) {

            friend.setInvitedTo(lobby);
            accountEntityRepository.save(friend);

            notificationDistributor.notify(friendId.toString(), null);
            return ResponseEntity.ok(account);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(path = "{id}", produces = "application/json")
    public ResponseEntity<Account> getSessionAccount(@PathVariable() long id) {
        Account account = this.accountEntityRepository.findById(id);

        if (account == null) {
            throw new PreConditionNotFoundException("Cannot provide an lobby with id=" + id);
        }

        return ResponseEntity.ok().body(account);
    }

    // Insert profile image
    @PostMapping(path = "/uploadProfileImage/{id}", produces = "application/json")
    public ResponseEntity<Account> insertProfileImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File is empty");
        }

        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            try {
                byte[] bytes = file.getBytes();
                String base64Image = Base64.getEncoder().encodeToString(bytes);
                account.setProfilePicture(base64Image);
                accountEntityRepository.save(account);
                return ResponseEntity.ok(account);
            } catch (IOException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while uploading the file");
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while saving the account");
            }
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }


    @PutMapping(path = "/updateDisplayName/{id}", produces = "application/json")
    public ResponseEntity<Account> updateDisplayName(@PathVariable Long id, @RequestBody ObjectNode requestBody) {

        String newDisplayName = requestBody.get("displayName").asText();

        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            account.setDisplayName(newDisplayName);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    //make for country
    @PutMapping(path = "/updateCountry/{id}", produces = "application/json")
    public ResponseEntity<Account> updateCountry(@PathVariable Long id, @RequestBody ObjectNode requestBody) {

        String newCountry = requestBody.get("country").asText();

        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            account.setCountry(newCountry);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }
    }

    @PostMapping(path = "/updateCredits/{id}")
    public ResponseEntity<Account> updateCredits(@PathVariable Long id, @RequestBody Map<String, Double> requestBody) {

        Double credits = requestBody.get("playerCredits");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setCredits(credits);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }

    @PostMapping(path = "/updateWins/{id}")
    public ResponseEntity<Account> updateWins(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {


        Integer matchesWon = requestBody.get("matchesWon");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setMatchesWon(matchesWon);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }
    @PostMapping(path = "/updateInvitedTo/{id}")
    public ResponseEntity<Account> updateInvitedToLobby(@PathVariable Long id, @RequestBody Map<String, Lobby> requestBody) {

        Lobby invitedTo = requestBody.get("invitedTo");
        Account account = accountEntityRepository.findById(id);

        if (account != null) {
            account.setInvitedTo(invitedTo);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }

    @PostMapping(path = "/updateGamesPlayed/{id}")
    public ResponseEntity<Account> updateGamesPlayed(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {


        Integer totalGamesPlayed = requestBody.get("totalGamesPlayed");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setTotalGamesPlayed(totalGamesPlayed);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }

    @PostMapping(path = "/updateStreak/{id}")
    public ResponseEntity<Account> updateStreak(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {


        Integer streak = requestBody.get("streak");
        Account account = accountEntityRepository.findById(id);


        if (account != null) {
            account.setStreak(streak);
            accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }


    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Account> deleteAccount(@PathVariable Long id) {
        Account account = accountEntityRepository.findById(id);
        if (account != null) {
            accountEntityRepository.deleteByid(id);
            return ResponseEntity.noContent().build();
        }
        throw new PreConditionNotFoundException("sorry but account with id:" + id + "is not found");

    }
    @PostMapping(path = "/updateClaimedChips/{id}")
    public ResponseEntity<Account> updateClaimedChips(@PathVariable Long id, @RequestBody Map<String, Boolean> requestBody) {


        boolean claimedThousand = requestBody.get("claimedThousand");
        boolean claimedTwoThousand = requestBody.get("claimedTwoThousand");

        Account account = this.accountEntityRepository.findById(id);


        if (account != null) {
            account.setClaimedThousand(claimedThousand);
            account.setClaimedTwoThousand(claimedTwoThousand);
            this.accountEntityRepository.save(account);
            return ResponseEntity.ok(account);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id=" + id + " not found");
        }

    }
    @Transactional
    @DeleteMapping("/{accountId}/removeFriend/{friendId}")
    public ResponseEntity<Account> friendDelete(@PathVariable Long accountId, @PathVariable Long friendId) {
        // Retrieve the lobby from the repository
        Account account = accountEntityRepository.findById(accountId);
        Account friend = accountEntityRepository.findById(friendId);

        if (account != null) {

            // Add the account to the friend list of the lobby
            account.getFriends().remove(friend);

            // Update the lobby in the repository
//            accountEntityRepository.deleteByid(account.getId());

            return ResponseEntity.ok(account);
        } else {
            // Lobby not found
            return ResponseEntity.notFound().build();
        }
    }

    @RequestMapping(value = "/{accountId}/hasFriend/{friendId}", method = RequestMethod.GET)
    public ResponseEntity<Boolean> hasFriend(@PathVariable Long accountId, @PathVariable Long friendId) {
        Account account = accountEntityRepository.findById(accountId);
        Account friend = accountEntityRepository.findById(friendId);

        if (account != null && friend != null) {
            boolean isFriend = account.getFriends().contains(friend);
            return ResponseEntity.ok(isFriend);
        } else {
            return ResponseEntity.notFound().build();
        }
    }



}
