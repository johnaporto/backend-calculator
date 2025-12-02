package poo;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.LinkedList;
import java.util.List;

public class Character {

    private String name;
    private int level;
    private String currentClass;
    private Job job;

    private int jobID;
    private boolean isPromoted;

    private LinkedList<Integer> baseStats = new LinkedList<>();
    private LinkedList<Double> growthRates = new LinkedList<>();
    private LinkedList<Integer> currentCaps  = new LinkedList<>();
    private LinkedList<Double> probabilitiesToCap  = new LinkedList<>();

    public Character (String name, int jobID, int level, boolean isPromoted){

        this.name = name;
        this.jobID = jobID;
        this.level = level;
        this.isPromoted = isPromoted;
    }

    public String getName() {
        return name;
    }

    public int getLevel(){
        return this.level;
    }

    public void setLevel(int level){
        this.level = level;
    }

    public void setCurrentClass(String currentClass) {
        this.currentClass = currentClass;
    }

    public String getCurrentClass() {
        return currentClass;
    }

    public Job getJob() {
        return job;
    }

    public void setJob() {
        for (int i = 0; i < Storage.jobsList.size(); i++) {

            if(jobID == i+1){

                this.job = Storage.jobsList.get(i);

            }
        }
    }

    public boolean getPromoted(){
        return isPromoted;
    }

    public void setPromoted(boolean promoted) {
        isPromoted = promoted;
    }

    public int getCharacterStats(int index){
        return baseStats.get(index);
    }

    public void setCharacterStats(int index, int stat){

        if(baseStats.size() < 8){
            for (int i = baseStats.size(); i < 8; i++) {

                baseStats.add(0);
            }
        }

        baseStats.set(index, stat);

    }

    public double getGrowthRates(int index){

        return growthRates.get(index);
    }

    public void setGrowthRates(int index, double growthRate){
        if(growthRates.size() < 8){
            for (int i = growthRates.size(); i < 8; i++) {

                growthRates.add(0.00);
            }
        }

        growthRates.set(index, growthRate);
    }

    public int getCurrentCaps(int index) {
        return currentCaps.get(index);
    }

    public void setCurrentCaps(boolean isPromoted) {

        if(currentCaps.size() < 8){
            for (int i = currentCaps.size(); i < 8; i++) {

                currentCaps.add(0);
            }
        }

        if(!isPromoted){
            for (int i = 0; i < 8; i++) {
                currentCaps.set(i, this.job.getLowerCaps(i));
            }
        }else {
            for (int i = 0; i < 8; i++) {
                currentCaps.set(i, this.job.getPromotedCaps(i));
            }
        }
    }

    public void setCharacterProbabities(){
        if(probabilitiesToCap.size() < 8){
            for (int i = probabilitiesToCap.size(); i < 8; i++) {

                probabilitiesToCap.add(0.00);
            }
        }

        for (int i = 0; i < 8; i++) {

            if (isPromoted){

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20-this.level, this.job.getPromotedCaps(i)-this.baseStats.get(i), this.growthRates.get(i)));
            } else if (level == 20) {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(19, this.job.getPromotedCaps(i)-this.baseStats.get(i), this.growthRates.get(i)));
            }else {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20 - this.level, this.baseStats.get(i),this.growthRates.get(i), this.job.getPromoBonus(i), this.job.getLowerCaps(i), this.job.getPromotedCaps(i)));
            }
        }
    }

    public void showStats(){

        System.out.println(name);

        if (!isPromoted){
            System.out.println("class: " + job.getNameBase());
        }else {
            System.out.println("class: " + job.getNamePromoted());
        }
        System.out.println("level: " + level);
        System.out.println("stats: " + baseStats);
        System.out.print("growth rates: ");
        displayPercent(growthRates);
        setCharacterProbabities();
        System.out.print("%to cap: ");
        displayPercent(probabilitiesToCap);
        System.out.println("----------------");
        System.out.println();
    }

    public void displayPercent(LinkedList<Double> list){

        for (int i = 0; i < 8; i++) {
            if(i==0){

                System.out.print("[");
            }
            if((list.get(i)*1000)%1 == 0) {
                System.out.printf("%.0f%%", list.get(i)*100);
            }else{
                System.out.printf("%.2f%%", list.get(i)*100);
            }
            if (i==7){
                System.out.println("]");
            }else {
                System.out.print(", ");
            }
        }
    }
}
