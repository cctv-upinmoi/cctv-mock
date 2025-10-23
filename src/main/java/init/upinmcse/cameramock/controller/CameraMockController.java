package init.upinmcse.cameramock.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/camera")
public class CameraMockController {

    @GetMapping(value = "/video", produces = "video/mp4")
    public ResponseEntity<Resource> getVideo() throws IOException {
        Path path = Paths.get("src/main/resources/static/sample.mp4");
        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"sample.mp4\"")
                .contentType(MediaType.parseMediaType("video/mp4"))
                .body(resource);
    }
}
