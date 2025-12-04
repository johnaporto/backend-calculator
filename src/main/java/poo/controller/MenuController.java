package poo.controller;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import poo.entity.Character;
import poo.dto.LevelUpRequest;
import poo.utils.StatChanges;
import poo.utils.Storage;

import java.util.LinkedList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173", methods = {RequestMethod.PUT, RequestMethod.POST, RequestMethod.GET, RequestMethod.OPTIONS})
@SpringBootApplication
@RestController
public class MenuController {

    @RequestMapping("/home")
    public LinkedList<Character> showStats() {
        return Storage.characterList;
    }

    @GetMapping("/api/characters/{nome}")
    public Character DisplayChar(@PathVariable String nome){
        Storage.FindCharByName(nome).setCharacterProbabities();
        return Storage.FindCharByName(nome);
    }

    @PutMapping("/api/characters/{nome}/levelup")
    public void applyLevelUp(
            @PathVariable("nome") String characterName,
            @RequestBody LevelUpRequest request
    ) {
        int levels = request.getLevelsGained();
        List<Integer> gains = request.getAttributeGains();

        StatChanges.levelUp(Storage.FindCharByName(characterName), levels, gains);
    }

    @GetMapping("/api/characters/{nome}/ClassChange")
    public void ClassChange(@PathVariable String nome){
        StatChanges.classChange(Storage.FindCharByName(nome));
    }
}