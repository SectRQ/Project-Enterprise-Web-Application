package app.rest;


import app.models.Statistic;
import app.repositories.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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

        String projectRootPath = System.getProperty("user.dir");
        String uploadsFolderPath = "/blackJack/frontEnd/src/uploads/";

        for (Statistic statistic : statistics) {
            String relativeProfilePicturePath = statistic.getProfilePicturePath();
            if (relativeProfilePicturePath != null) {
                String absoluteProfilePicturePath = projectRootPath + uploadsFolderPath + relativeProfilePicturePath;
                statistic.setProfilePicturePath(absoluteProfilePicturePath);
            }
        }

        return statistics;
    }


}