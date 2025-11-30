package poo;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Job {

    private String nameBase;
    private String namePromoted;


    LinkedList<Integer> lowerCaps = new LinkedList<>();
    LinkedList<Integer> promotedCaps = new LinkedList<>();
    LinkedList<Integer> promotionBonuses = new LinkedList<>();

    public Job (String nameBase, String namePromoted){

        this.nameBase=nameBase;
        this.namePromoted=namePromoted;
    }

    public void setLowerCaps(int index, int stat){
        if (lowerCaps.size() <= index) {


            lowerCaps.add(stat);
        }
        else {
            lowerCaps.set(index, stat);
        }
    }

    public void setPromotedCaps(int index, int stat) {
        if (promotedCaps.size() <= index) {


            promotedCaps.add(stat);
        }
        else {
            promotedCaps.set(index, stat);
        }
    }

    public void setPromoBonus(int index, int stat){
        if (promotionBonuses.size() <= index) {


            promotionBonuses.add(stat);
        }
        else {
            promotionBonuses.set(index, stat);
        }
    }

    public String getNameBase() {
        return nameBase;
    }

    public String getNamePromoted() {
        return namePromoted;
    }
}
