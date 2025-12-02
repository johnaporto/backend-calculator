package poo;
import java.util.Scanner;

public class LevelUp {


    public static void levelUp(Character character){

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many levels?");
        int level = scanner.nextInt();

        for (int i = 0; i < 8; i++) {

            int current = Math.min(character.currentCaps.get(i) - character.getCharacterBases(i), level);

            System.out.println("How many stats in " + Storage.statNames.get(i) + "?");
            System.out.println("select a number from 0 to " + current);

            int j = scanner.nextInt();

            if (j < 0 || j > current){
                System.out.println("Invalid, try again");
                i--;
            }else{
                int stat = character.getCharacterBases(i) + j;
                character.setCharacterBases(i, stat);
            }

        }

        int current = character.getLevel() + level;
        character.setLevel(current);
    }

    public static void classChange(Character character) {

        if (character.getPromoted() || character.getLevel() != 20) {

            System.out.print("you can't promote ");

            if(character.getPromoted()){
                System.out.println("(Already promoted).");
            } else{
                System.out.println("(not at the right level).");
            }

        } else {
            for (int i = 0; i < 8; i++) {

                int stat = character.baseStats.get(i) + character.getJob().promotionBonuses.get(i);
                character.baseStats.set(i, stat);
                character.currentCaps.set(i, character.getJob().promotedCaps.get(i));
            }

            character.setLevel(1);
            character.setCurrentClass(character.getJob().getNamePromoted());
            character.setPromoted(!character.getPromoted());
        }
    }
}