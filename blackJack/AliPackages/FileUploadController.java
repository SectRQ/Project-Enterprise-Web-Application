//package app.rest;
//
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//
//@RestController
//@RequestMapping("/statistics")
//public class FileUploadController {
//
//    @PostMapping("/api/upload")
//    public void uploadFile(@RequestParam("file") MultipartFile file) {
//        try {
//            byte[] bytes = file.getBytes();
//            Path path = Paths.get("blackJack/frontEnd/src/uploads/" + file.getOriginalFilename());
//            Files.write(path, bytes);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}