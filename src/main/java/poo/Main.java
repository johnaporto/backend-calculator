package poo;

/*
stat index:

0 = HP
1 = Strength
2 = Magic
3 = Skill
4 = Speed
5 = Luck
6 = Defense
7 = Resistance
*/


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Storage.statNames.add("HP");
        Storage.statNames.add("Strength");
        Storage.statNames.add("Magic");
        Storage.statNames.add("Skill");
        Storage.statNames.add("Speed");
        Storage.statNames.add("Luck");
        Storage.statNames.add("Defense");
        Storage.statNames.add("Resistance");
        Storage.IniciarJob();
        Storage.IniciarCharacter();

        for (int i = 0; i < Storage.characterList.size(); i++) {


            Storage.characterList.get(i).showStats();
        }

        //LevelUp.levelUp(Storage.characterList.getFirst());
        //LevelUp.multiLevel(Storage.characterList.getFirst());
        //Storage.characterList.getFirst().showStats();


    }



}
