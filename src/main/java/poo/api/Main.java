package poo.api;
import org.springframework.boot.SpringApplication;
import poo.controller.MenuController;
import poo.utils.Storage;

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

public class Main {

    public static void main(String[] args) {


        Storage.IniciarJob();
        Storage.IniciarCharacter();



        SpringApplication.run(MenuController.class, args);
    }
















}
