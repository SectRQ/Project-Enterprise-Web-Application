package app.models;

import app.rest.converter.CardSetConverter;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@NamedQueries({

        @NamedQuery(name = "Offer_find_by_status",
                query = "SELECT o FROM Lobby o WHERE o.id =?1"),
        @NamedQuery(name = "Offer_find_by_title",
                query = " SELECT o FROM Lobby o WHERE LOWER(o.name) LIKE LOWER(:name)"),
        @NamedQuery(name = "Offer_find_by_status_and_minBidValue",
                query = "SELECT o FROM Lobby o WHERE o.openOrClosed = TRUE AND o.id = ?1")
})
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id")
@Entity
public class Lobby {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @JsonView({ViewClasses.Summary.class})
    private Long id;
    @JsonView({ViewClasses.Summary.class})
    private String name;
    private boolean stand;
    private boolean openOrClosed;
    @Column(length = 10000) // Adjust the length as needed
    @Convert(converter = CardSetConverter.class)

    private List<Card> deck;

    @Column(length = 10000) // Adjust the length as needed
    @Convert(converter = CardSetConverter.class)
    private Set<Card> dealerHand;


    @JsonManagedReference
    @OneToMany(mappedBy = "lobby", fetch = FetchType.LAZY)
    @JsonView({ViewClasses.Summary.class})
    private Set<Account> members = new HashSet<>();
    private int capacity;

    // rachid added
    @ManyToOne
    @JoinColumn(name = "lobby_maker_id")
    private Account lobbyMaker;

    public Lobby() {
    }

    public Lobby(Long id, String name, boolean openOrClosed, int capacity) {
        this.id = id;
        this.name = name;
        this.openOrClosed = openOrClosed;
        this.capacity = capacity;
    }

    public List<Card> getDeck() {
        return deck;
    }

    public void setDeck(List<Card> deck) {
        this.deck = deck;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int players) {
        this.capacity = players;
    }

    public Set<Account> getMembers() {
        return members;
    }

    public void setMembers(Set<Account> members) {
        this.members = members;
    }

    public boolean isOpenOrClosed() {
        return openOrClosed;
    }

    public void setOpenOrClosed(boolean openOrClosed) {
        this.openOrClosed = openOrClosed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Set<Card> getDealerHand() {
        return dealerHand;
    }

    public void setDealerHand(Set<Card> dealerHand) {
        this.dealerHand = dealerHand;
    }

    public boolean isStand() {
        return stand;
    }

    public void setStand(boolean stand) {
        this.stand = stand;
    }

    //r racchid added
    public Account getLobbyMaker() {
        return lobbyMaker;
    }

    public void setLobbyMaker(Account lobbyMaker) {
        this.lobbyMaker = lobbyMaker;
    }
}
