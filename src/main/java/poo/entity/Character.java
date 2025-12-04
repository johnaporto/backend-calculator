package poo.entity;

import poo.utils.CalculadoraProbabilidade;
import poo.utils.Storage;

import java.util.LinkedList;

public class Character {

    private String name;
    private int jobID;
    private int level;
    private boolean isPromoted;
    private String iconBig;
    private String iconSmall;

    private Job job;
    private String currentClass;

    private LinkedList<Integer> characterStats = new LinkedList<>();
    private LinkedList<Double> growthRates = new LinkedList<>();
    private LinkedList<Integer> currentCaps  = new LinkedList<>();
    private LinkedList<Double> probabilitiesToCap  = new LinkedList<>();

    public Character (String name, int jobID, int level, boolean isPromoted, String iconBig, String iconSmall){

        this.name = name;
        this.jobID = jobID;
        this.level = level;
        this.isPromoted = isPromoted;
        this.iconBig = iconBig;
        this.iconSmall = iconSmall;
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

    public boolean getPromoted(){
        return isPromoted;
    }

    public void setPromoted(boolean promoted) {
        isPromoted = promoted;
    }

    public String getIconBig() {
        return iconBig;
    }

    public void setIconBig(String iconBig) {
        this.iconBig = iconBig;
    }

    public String getIconSmall() {
        return iconSmall;
    }

    public void setIconSmall(String iconSmall) {
        this.iconSmall = iconSmall;
    }

    public Job getJob() {
        return job;
    }

    public void setJob() {
        for (int i = 0; i < Storage.jobsList.size(); i++) {

            if(jobID == i+1){

                this.job = Storage.jobsList.get(i);
                this.setCurrentCaps(isPromoted);
                if (!isPromoted){
                    this.setCurrentClass(this.job.getNameBase());
                } else{
                    this.setCurrentClass(this.job.getNamePromoted());
                }
            }
        }
    }

    public String getCurrentClass() {
        return currentClass;
    }

    public void setCurrentClass(String currentClass) {
        this.currentClass = currentClass;
    }

    public int getCharacterStats(int index){
        return characterStats.get(index);
    }

    public LinkedList<Integer> getCharacterStatsAll(){
        return characterStats;
    }

    public void setCharacterStats(int index, int stat){

        if(characterStats.size() < 8){
            for (int i = characterStats.size(); i < 8; i++) {

                characterStats.add(0);
            }
        }

        characterStats.set(index, stat);

    }

    public double getGrowthRates(int index){

        return growthRates.get(index);
    }

    public LinkedList<Double> getGrowthRatesAll(){return growthRates;}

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

    public LinkedList<Integer> getCurrentCapsAll(){return currentCaps;}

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

    public LinkedList<Double> getCharacterProbabilitiesAll(){return probabilitiesToCap;}

    public void setCharacterProbabities(){
        if(probabilitiesToCap.size() < 8){
            for (int i = probabilitiesToCap.size(); i < 8; i++) {

                probabilitiesToCap.add(0.00);
            }
        }

        for (int i = 0; i < 8; i++) {

            if (isPromoted){

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20-this.level, this.job.getPromotedCaps(i)-this.characterStats.get(i), this.growthRates.get(i)));
            } else if (level == 20) {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(19, this.job.getPromotedCaps(i)-this.characterStats.get(i), this.growthRates.get(i)));
            }else {

                probabilitiesToCap.set(i, CalculadoraProbabilidade.calculateCapChance(20 - this.level, this.characterStats.get(i),this.growthRates.get(i), this.job.getPromoBonus(i), this.job.getLowerCaps(i), this.job.getPromotedCaps(i)));
            }
        }
    }

}
