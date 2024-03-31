package app.models;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;

import java.util.ArrayList;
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
@Entity
public class Lobby {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @JsonView({ViewClasses.Summary.class})
    private Long id;
    @JsonView({ViewClasses.Summary.class})
    private String name;

    private boolean openOrClosed;
    @OneToMany(mappedBy = "lobby" ,cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonView({ViewClasses.Summary.class})
    private Set<Account> members;
    private int players;

    public Lobby() {
    }

    public Lobby(Long id, String name, boolean openOrClosed, Set<Account> members, int players) {
        this.id = id;
        this.name = name;
        this.openOrClosed = openOrClosed;
        this.members = members;
        this.players = players;
    }


    public int getPlayers() {
        return players;
    }

    public void setPlayers(int players) {
        this.players = players;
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


}
