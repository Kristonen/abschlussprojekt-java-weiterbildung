package de.projectgame.upgrade;

/**
 * Seltenheit eines Upgrades.
 * Jede Seltenheit besitzt eine Farbe und Chance
 */
public enum Rarity {
    COMMON("#A0A0A0", 100), RARE("#00BFFF", 50), EPIC("#FF69B4",25), LEGENDARY("#c77638", 10);
    /** Farbe der Seltenheit*/
    private String color;
    /** Chance, diese Seltenheit zu bekommen*/
    private int chance;

    private boolean exist;
    /** Konstruktor für Seltenheit, wo Farbe und Chance festgelegt werden*/
    Rarity(String color, int chance){
        this.color = color;
        this.chance = chance;
    }
    /** Bekomme Seltenheit nach Wert deiner Zahl
     * <pre>
     *      LEGENDARY = weniger 10 | 10 %
     *      EPIC = weniger 25 | 15 %
     *      RARE = weniger 50 | 25 %
     *      COMMON = weniger 100 | 50 %
     * </pre>
     * */
    public static Rarity getRarityByChance(int chance){
        if(chance < LEGENDARY.chance){
            return LEGENDARY;
        }

        if(chance < EPIC.chance){
            return EPIC;
        }

        if(chance < RARE.chance){
            return RARE;
        }

        return COMMON;
    }
    /** Getter für die Farbe*/
    public String getColor() {
        return color;
    }


}
