package poo.entity;
import java.util.LinkedList;

public class Job {

    private String nameBase;
    private String namePromoted;


    private LinkedList<Integer> lowerCaps = new LinkedList<>();
    private LinkedList<Integer> promotedCaps = new LinkedList<>();
    private LinkedList<Integer> promotionBonuses = new LinkedList<>();

    public Job (String nameBase, String namePromoted){

        this.nameBase = nameBase;
        this.namePromoted = namePromoted;
    }

    public String getNameBase() {
        return nameBase;
    }

    public String getNamePromoted() {
        return namePromoted;
    }

    public int getLowerCaps(int index) {
        return lowerCaps.get(index);
    }

    public void setLowerCaps(int index, int stat){
        if(lowerCaps.size() < 8){
            for (int i = lowerCaps.size(); i < 8; i++) {

                lowerCaps.add(0);
            }
        }

        lowerCaps.set(index, stat);
    }

    public int getPromotedCaps(int index) {
        return promotedCaps.get(index);
    }

    public void setPromotedCaps(int index, int stat) {
        if(promotedCaps.size() < 8){
            for (int i = promotedCaps.size(); i < 8; i++) {

                promotedCaps.add(0);
            }
        }

        promotedCaps.set(index, stat);
    }

    public int getPromoBonus(int index) {
        return promotionBonuses.get(index);
    }

    public void setPromoBonus(int index, int stat){
        if(promotionBonuses.size() < 8){
            for (int i = promotionBonuses.size(); i < 8; i++) {

                promotionBonuses.add(0);
            }
        }

        promotionBonuses.set(index, stat);
    }
}
