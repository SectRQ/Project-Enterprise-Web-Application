package app.rest;


import app.models.Statistic;
import app.repositories.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Base64;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private EntityRepository<Statistic> statisticRepository;

//    @GetMapping
//    public List<Statistic> getAllStatistics() {
//        return statisticRepository.findAll();
//    }

    @GetMapping
    public List<Statistic> getAllStatistics() {
        List<Statistic> statistics = statisticRepository.findAll();
        for (Statistic statistic : statistics) {
            byte[] image = statistic.getImage();
            String name = statistic.getName();
            int wins = statistic.getWins();
            int totalCredits = statistic.getTotalCredits();
            byte[] profilePicture = statistic.getProfilePicture();

        }
        return statistics;
    }
    @GetMapping(value = "/{id}/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Statistic statistic = statisticRepository.findById(id);

        byte[] imageData = statistic.getImage();

        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(imageData);
    }
//@GetMapping(value = "/{id}/image", produces = MediaType.IMAGE_JPEG_VALUE)
//public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
//    Statistic statistic = statisticRepository.findById(id);
//    byte[] imageData = Base64.getDecoder().decode(statistic.getImage());
//    return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(imageData);
//}
}