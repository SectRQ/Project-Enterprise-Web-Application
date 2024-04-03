package app.rest;


import app.models.Statistic;
import app.repositories.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Objects;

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