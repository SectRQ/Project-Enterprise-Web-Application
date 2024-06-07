package app.rest;

import app.models.Statistic;
import app.repositories.EntityRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StatisticsControllerTest {

    @Autowired
    private StatisticsController statisticsController;

    @Autowired
    private EntityRepository<Statistic> statisticRepository;

    @Test
    void contextLoadings() {
        assertThat(statisticsController).isNotNull();
        assertThat(statisticRepository).isNotNull();
    }

    @Test
    void testGetAllStatistics() {
        assertEquals(statisticRepository.findAll(), statisticsController.getAllStatistics());
    }
}