package app.repositories;


import app.models.Lobby;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Repository;

import jakarta.persistence.Entity;

import static org.junit.jupiter.api.Assertions.*;

    @DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = {Repository.class, Entity.class}))
    public class LobbyRepositoryTest {

        @Qualifier("LOBBY.JPA")
        @Autowired
        private EntityRepository<Lobby> lobbyEntityRepository;

        @Test
        public void testSaveALobby() {
            Lobby lobby = new Lobby(1L,"testLobby",false,2);

            Lobby savedLobby = lobbyEntityRepository.save(lobby);

            Lobby foundLobby = lobbyEntityRepository.findById(savedLobby.getId());

            assertNotNull(foundLobby, "Lobby should exist");
            assertEquals(lobby.getName(), foundLobby.getName(), "Lobbies should have the same name");
        }

        @Test
        public void testDeleteALobby() {
            Lobby lobby = new Lobby(1L,"testLobby",false,2);

            Lobby savedLobby = lobbyEntityRepository.save(lobby);

            lobbyEntityRepository.deleteByid(savedLobby.getId());

            Lobby foundLobby = lobbyEntityRepository.findById(savedLobby.getId());
            assertNull(foundLobby, "Lobby should not exist");
        }

    }



