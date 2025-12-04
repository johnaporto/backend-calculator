package poo.dto;// Ou o pacote apropriado

import java.util.List;

public class LevelUpRequest {

    // Deve ser o mesmo nome da chave JSON: "levelsGained"
    private int levelsGained;

    // Deve ser o mesmo nome da chave JSON: "attributeGains"
    // List<Integer> ou int[] funcionam, mas List é mais flexível.
    private List<Integer> attributeGains;

    // Construtores, Getters e Setters devem ser adicionados aqui
    // Se você usa Lombok, pode adicionar as anotações @Getter, @Setter e @NoArgsConstructor.

    public int getLevelsGained() {
        return levelsGained;
    }

    public void setLevelsGained(int levelsGained) {
        this.levelsGained = levelsGained;
    }

    public List<Integer> getAttributeGains() {
        return attributeGains;
    }

    public void setAttributeGains(List<Integer> attributeGains) {
        this.attributeGains = attributeGains;
    }
}
