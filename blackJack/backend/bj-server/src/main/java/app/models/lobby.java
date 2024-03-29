package app.models;

import jakarta.persistence.*;

import java.util.List;
@NamedQueries({

        @NamedQuery(name = "Offer_find_by_status",
                query = "SELECT o FROM Lobby o WHERE o.id =?1"),
        @NamedQuery(name = "Offer_find_by_title",
                query = " SELECT o FROM Lobby o WHERE LOWER(o.name) LIKE LOWER(:name)"),
        @NamedQuery(name = "Offer_find_by_status_and_minBidValue",
                query = "SELECT o FROM Lobby o WHERE o.openOrClosed = TRUE AND o.id = ?1")
})
@Entity
public class Lobby {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String name;

   private boolean openOrClosed;
//    @OneToMany(mappedBy = "lobby")
//    private List<Account> players;
    private int players;
    public Lobby() {
        // Default constructor required by JPA
    }

    public Lobby(Long id, String name, boolean openOrClosed, int players) {
        this.id = id;
        this.name = name;
        this.openOrClosed=openOrClosed;
        this.players = players;
    }

    public int getPlayers() {
        return players;
    }

    public void setPlayers(int players) {
        this.players = players;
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


//    public List<Account> getPlayers() {
//        return players;
//    }
//
//    public void setPlayers(List<Account> players) {
//        this.players = players;
//    }
}
