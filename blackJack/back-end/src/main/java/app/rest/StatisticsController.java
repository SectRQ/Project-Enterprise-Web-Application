package app.rest;

import app.models.Statistic;
import app.repositories.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private EntityRepository<Statistic> statisticRepository;

    @GetMapping
    public List<Statistic> getAllStatistics() {
        return statisticRepository.findAll();
    }
}