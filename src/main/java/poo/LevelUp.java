package poo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LevelUp {

    public static void levelUp(Character character) {

        List<Boolean> stats = new ArrayList<>(8);
        Scanner scanner = new Scanner(System.in);

        System.out.println("choose which stats to level up: ");
        for (int i = 0; i < 8; i++) {
            System.out.println(Storage.statNames.get(i));

            if(scanner.nextBoolean()){

                int stat = character.getCharacterBases(i) + 1;
                character.setCharacterBases(i, stat);
            }
        }

        character.setLevel(character.getLevel()+1);
    }

    public static void multiLevel(Character character){

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many levels?");
        int level = scanner.nextInt();

        for (int i = 0; i < 8; i++) {

            System.out.println("How many stats in " + Storage.statNames.get(i) + "?");
            System.out.println("select a number from 0 to " + level);
            int j = scanner.nextInt();

            if (j < 0 || j > level){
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
}
