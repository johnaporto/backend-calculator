package poo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping(value = "/imagem", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> pegarImagem() throws IOException {

        // Lê a imagem da pasta resources/static
        ClassPathResource imgFile = new ClassPathResource("static/ike.png");

        byte[] bytes = imgFile.getInputStream().readAllBytes();

        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(bytes);
    }

}
