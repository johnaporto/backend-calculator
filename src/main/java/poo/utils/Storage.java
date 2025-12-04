package poo.utils;
import poo.entity.Character;
import poo.entity.Job;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class Storage {
    public static LinkedList<Job> jobsList = new LinkedList<>();
    public static LinkedList<Character> characterList = new LinkedList<>();

    public static void IniciarJob(){
        try{

            FileReader reader = new FileReader("src/main/resources/static/JobIndex.tsv");
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();

            String linha = null;
            int counter = 0;

            while( (linha = bufferedReader.readLine()) != null){

                String[] colunas = linha.split("\t");


                if(counter==0){

                    String baseName = colunas[1];
                    String promotedName = colunas[2];

                    Job job = new Job(baseName, promotedName);
                    jobsList.add(job);
                } else if (counter==1) {
                    for (int j = 0; j < 8; j++) {

                        int current = Integer.parseInt(colunas[j+1]);
                        jobsList.getLast().setLowerCaps(j, current);
                    }
                } else if (counter==2) {
                    for (int j = 0; j < 8; j++) {

                        int current = Integer.parseInt(colunas[j+1]);
                        jobsList.getLast().setPromotedCaps(j, current);
                    }
                }else{
                    for (int j = 0; j < 8; j++) {

                        int current = Integer.parseInt(colunas[j+1]);
                        jobsList.getLast().setPromoBonus(j, current);
                    }

                    counter -= 4;
                }

                counter++;

            }
        } catch (IOException ignored){

        }

    }

    public static void IniciarCharacter(){
        try{

            FileReader reader = new FileReader("src/main/resources/static/CharacterIndex.tsv");
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();

            String linha = null;
            int counter = 0;

            while( (linha = bufferedReader.readLine()) != null){

                String[] colunas = linha.split("\t");


                if(counter==0){

                    String name = colunas[1];
                    int jID = Integer.parseInt(colunas[2]);
                    int level = Integer.parseInt(colunas[3]);
                    boolean isPromoted = Boolean.parseBoolean(colunas[4]);
                    String iconBig = colunas[5];
                    String iconSmall = colunas[6];

                    Character character = new Character(name, jID, level, isPromoted, iconBig, iconSmall);
                    character.setJob();
                    characterList.add(character);

                }  else if (counter==1) {
                    for (int j = 0; j < 8; j++) {

                        int current = Integer.parseInt(colunas[j+1]);
                        characterList.getLast().setCharacterStats(j, current);
                    }
                }else{
                    for (int j = 0; j < 8; j++) {

                        double current = Double.parseDouble(colunas[j+1])*0.01;
                        characterList.getLast().setGrowthRates(j, current);
                    }

                    counter -= 3;
                }

                counter++;
            }
        } catch (IOException ignored){

        }
    }

    public static Character FindCharByName(String name){

        for (Character character : characterList) {
            if (name.equalsIgnoreCase(character.getName())) {

                return character;
            }
        }

        return null;
    }
}
