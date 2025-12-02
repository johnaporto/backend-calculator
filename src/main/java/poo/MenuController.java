package poo;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MenuController {

    @RequestMapping("/{nome}")
    public Character showStats(@PathVariable String nome) {

        Storage.FindCharByName(nome).setCharacterProbabities();

        return Storage.FindCharByName(nome);
    }

    @GetMapping("/{nome}/LevelUp")
    public void LevelUp(@PathVariable String nome){

        LevelUp.levelUp(Storage.FindCharByName(nome));
    }

    @GetMapping("/{nome}/ClassChange")
    public void ClassChange(@PathVariable String nome){

        LevelUp.classChange(Storage.FindCharByName(nome));
    }
}
