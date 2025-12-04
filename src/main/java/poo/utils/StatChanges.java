package poo.utils;
import poo.entity.Character;

import java.util.List;

public class StatChanges {

    public static void levelUp(poo.entity.Character character, int level, List<Integer> stats){
        for (int i = 0; i < 8; i++) {
            int stat = character.getCharacterStats(i);
            int addedStat = stats.get(i);
            character.setCharacterStats(i, stat+addedStat);
        }

        int currentLevel = character.getLevel();
        character.setLevel(currentLevel+level);
    }

    public static void classChange(poo.entity.Character character) {


            for (int i = 0; i < 8; i++) {

                int stat = character.getCharacterStats(i);
                int addedStat = character.getJob().getPromoBonus(i);
                character.setCharacterStats(i, stat + addedStat);
            }

            boolean newPromoted = !character.getPromoted();
            character.setLevel(1);
            character.setCurrentClass(character.getJob().getNamePromoted());
            character.setCurrentCaps(newPromoted);
            character.setPromoted(newPromoted);
            if(character.getName().equalsIgnoreCase("Ike")){
                character.setIconBig("https://cdn.fireemblemwiki.org/c/cd/Portrait_ike_lord_fe09.png");
                character.setIconSmall("https://cdn.fireemblemwiki.org/4/45/Plush_Ike.jpg");
            }

    }

    public static void statBooster(Character character, int index, int addedStat){

            int stat = character.getCharacterStats(index);
            character.setCharacterStats(index, stat+addedStat);
    }
}