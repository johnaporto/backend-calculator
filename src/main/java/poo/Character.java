package poo;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.LinkedList;
import java.util.List;

public class Character {

    private String name;
    private int level;
    private boolean isPromoted;
    private int jobID;
    private String currentClass;
    private Job job;

    LinkedList<Integer> baseStats = new LinkedList<>();
    LinkedList<Double> growthRates = new LinkedList<>();
    LinkedList<Integer> currentCaps = new LinkedList<>();
    LinkedList<Double> probabilitiesToCap = new LinkedList<>();

    public Character (String name, int jobID, int level, boolean isPromoted){

        this.name = name;
        this.jobID = jobID;
        this.level = level;
        this.isPromoted = isPromoted;
    }

    public String getName() {
        return name;
    }

    public void setCurrentClass(String currentClass) {
        this.currentClass = currentClass;
    }

    public String getCurrentClass() {
        return currentClass;
    }

    public void setJob() {
        for (int i = 0; i < Storage.jobsList.size(); i++) {

            if(jobID == i+1){

                this.job = Storage.jobsList.get(i);
                for (int j = 0; j < 8; j++) {
                    if (!this.isPromoted){
                        currentCaps.add(j, Storage.jobsList.get(i).lowerCaps.get(j));
                        this.currentClass = Storage.jobsList.get(i).getNameBase();
                    } else {
                        currentCaps.add(j, Storage.jobsList.get(i).promotedCaps.get(j));
                        this.currentClass = Storage.jobsList.get(i).getNamePromoted();
                    }
                }
            }
        }
    }

    public Job getJob() {
        return job;
    }

    public void setLevel(int level){
        this.level = level;
    }

    public int getLevel(){
        return this.level;
    }

    public void setPromoted(boolean promoted) {
        isPromoted = promoted;
    }

    public boolean getPromoted(){
        return isPromoted;
    }

    public void setCharacterBases(int index, int baseStat){

        if(baseStats.size() < 8){
            for (int i = baseStats.size(); i < 8; i++) {

                baseStats.add(0);
            }
        }

        baseStats.set(index, baseStat);

    }

    public int getCharacterBases(int index){

        return baseStats.get(index);
    }

    public void setGrowthRates(int index, double growthRate){
        if(growthRates.size() < 8){
            for (int i = growthRates.size(); i < 8; i++) {

                growthRates.add(0.00);
            }
        }

        growthRates.set(index, growthRate);

    }

    public double getGrowthRates(int index){

        return growthRates.get(index);
    }

    public void setCharacterProbabities(){
        if(probabilitiesToCap.size() < 8){
            for (int i = probabilitiesToCap.size(); i < 8; i++) {

                probabilitiesToCap.add(0.00);
            }
        }

        for (int i = 0; i < 8; i++) {

            if (isPromoted){

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20-this.level, this.job.promotedCaps.get(i)-this.baseStats.get(i), this.growthRates.get(i)));
            } else if (level == 20) {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(19, this.job.promotedCaps.get(i)-this.baseStats.get(i), this.growthRates.get(i)));
            }else {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20 - this.level, this.baseStats.get(i),this.growthRates.get(i), this.job.promotionBonuses.get(i), this.job.lowerCaps.get(i), this.job.promotedCaps.get(i)));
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
